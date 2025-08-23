package io.ably.lib.rest;

import io.ably.lib.http.AsyncHttpPaginatedQuery;
import io.ably.lib.http.AsyncHttpScheduler;
import io.ably.lib.http.AsyncPaginatedQuery;
import io.ably.lib.http.Http;
import io.ably.lib.http.HttpCore;
import io.ably.lib.http.HttpPaginatedQuery;
import io.ably.lib.http.HttpScheduler;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.http.PaginatedQuery;
import io.ably.lib.http.SyncHttpScheduler;
import io.ably.lib.platform.Platform;
import io.ably.lib.push.Push;
import io.ably.lib.rest.Auth;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.AsyncHttpPaginatedResponse;
import io.ably.lib.types.AsyncPaginatedResult;
import io.ably.lib.types.Callback;
import io.ably.lib.types.ChannelOptions;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.HttpPaginatedResponse;
import io.ably.lib.types.Message;
import io.ably.lib.types.MessageSerializer;
import io.ably.lib.types.PaginatedResult;
import io.ably.lib.types.Param;
import io.ably.lib.types.PublishResponse;
import io.ably.lib.types.ReadOnlyMap;
import io.ably.lib.types.Stats;
import io.ably.lib.types.StatsReader;
import io.ably.lib.util.Crypto;
import io.ably.lib.util.InternalMap;
import io.ably.lib.util.Log;
import io.ably.lib.util.PlatformAgentProvider;
import io.ably.lib.util.Serialisation;

/* loaded from: classes11.dex */
public abstract class AblyBase implements AutoCloseable {
    public final Auth auth;
    public final Channels channels;
    public final Http http;
    public final HttpCore httpCore;
    public final ClientOptions options;
    public final Platform platform;
    protected final PlatformAgentProvider platformAgentProvider;
    public final Push push;

    public interface Channels extends ReadOnlyMap<String, Channel> {
        Channel get(String str);

        Channel get(String str, ChannelOptions channelOptions) throws AblyException;

        void release(String str);

        @Override // io.ably.lib.types.ReadOnlyMap
        int size();

        @Override // io.ably.lib.types.ReadOnlyMap
        Iterable<Channel> values();
    }

    public class InternalChannels extends InternalMap<String, Channel> implements Channels {
        private InternalChannels() {
        }

        @Override // io.ably.lib.rest.AblyBase.Channels
        public Channel get(String str) {
            try {
                return get(str, null);
            } catch (AblyException unused) {
                return null;
            }
        }

        @Override // io.ably.lib.rest.AblyBase.Channels
        public void release(String str) {
            this.map.remove(str);
        }

        @Override // io.ably.lib.rest.AblyBase.Channels
        public Channel get(String str, ChannelOptions channelOptions) throws AblyException {
            Channel channel = (Channel) this.map.get(str);
            if (channel != null) {
                if (channelOptions != null) {
                    channel.options = channelOptions;
                }
                return channel;
            }
            Channel channel2 = new Channel(AblyBase.this, str, channelOptions);
            this.map.put(str, channel2);
            return channel2;
        }
    }

    public AblyBase(String str, PlatformAgentProvider platformAgentProvider) throws AblyException {
        this(new ClientOptions(str), platformAgentProvider);
    }

    private Http.Request<PublishResponse[]> publishBatchImpl(final Message.Batch[] batchArr, ChannelOptions channelOptions, final Param[] paramArr) throws AblyException {
        boolean z14 = false;
        for (Message.Batch batch : batchArr) {
            for (Message message : batch.messages) {
                z14 |= message.f133623id != null;
                this.auth.checkClientId(message, true, false);
                message.encode(channelOptions);
            }
            if (!z14 && this.options.idempotentRestPublishing) {
                String randomId = Crypto.getRandomId();
                int i14 = 0;
                while (true) {
                    Message[] messageArr = batch.messages;
                    if (i14 < messageArr.length) {
                        messageArr[i14].f133623id = randomId + ':' + i14;
                        i14++;
                    }
                }
            }
        }
        return this.http.request(new Http.Execute<PublishResponse[]>() { // from class: io.ably.lib.rest.AblyBase.2
            @Override // io.ably.lib.http.Http.Execute
            public void execute(HttpScheduler httpScheduler, Callback<PublishResponse[]> callback) throws AblyException {
                httpScheduler.post("/messages", HttpUtils.defaultAcceptHeaders(AblyBase.this.options.useBinaryProtocol), AblyBase.this.options.addRequestIds ? Param.set(paramArr, Crypto.generateRandomRequestId()) : paramArr, AblyBase.this.options.useBinaryProtocol ? MessageSerializer.asMsgpackRequest(batchArr) : MessageSerializer.asJSONRequest(batchArr), new HttpCore.ResponseHandler<PublishResponse[]>() { // from class: io.ably.lib.rest.AblyBase.2.1
                    @Override // io.ably.lib.http.HttpCore.ResponseHandler
                    public PublishResponse[] handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
                        if (errorInfo == null || errorInfo.code == 40020) {
                            return PublishResponse.getBulkPublishResponseHandler(response.statusCode).handleResponseBody(response.contentType, response.body);
                        }
                        throw AblyException.fromErrorInfo(errorInfo);
                    }
                }, true, callback);
            }
        });
    }

    private Http.Request<Long> timeImpl() {
        final Param[] paramArrArray = this.options.addRequestIds ? Param.array(Crypto.generateRandomRequestId()) : null;
        return this.http.request(new Http.Execute<Long>() { // from class: io.ably.lib.rest.AblyBase.1
            @Override // io.ably.lib.http.Http.Execute
            public void execute(HttpScheduler httpScheduler, Callback<Long> callback) throws AblyException {
                httpScheduler.get("/time", HttpUtils.defaultAcceptHeaders(false), paramArrArray, new HttpCore.ResponseHandler<Long>() { // from class: io.ably.lib.rest.AblyBase.1.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // io.ably.lib.http.HttpCore.ResponseHandler
                    public Long handleResponse(HttpCore.Response response, ErrorInfo errorInfo) throws AblyException {
                        if (errorInfo == null) {
                            return ((Long[]) Serialisation.gson.m53906l(new String(response.body), Long[].class))[0];
                        }
                        throw AblyException.fromErrorInfo(errorInfo);
                    }
                }, false, callback);
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        this.http.close();
    }

    public PublishResponse[] publishBatch(Message.Batch[] batchArr, ChannelOptions channelOptions) throws AblyException {
        return publishBatchImpl(batchArr, channelOptions, null).sync();
    }

    public void publishBatchAsync(Message.Batch[] batchArr, ChannelOptions channelOptions, Callback<PublishResponse[]> callback) throws AblyException {
        publishBatchImpl(batchArr, channelOptions, null).async(callback);
    }

    public HttpPaginatedResponse request(String str, String str2, Param[] paramArr, HttpCore.RequestBody requestBody, Param[] paramArr2) throws AblyException {
        return new HttpPaginatedQuery(this.http, str, str2, HttpUtils.mergeHeaders(HttpUtils.defaultAcceptHeaders(false), paramArr2), paramArr, requestBody).exec();
    }

    public void requestAsync(String str, String str2, Param[] paramArr, HttpCore.RequestBody requestBody, Param[] paramArr2, AsyncHttpPaginatedResponse.Callback callback) {
        new AsyncHttpPaginatedQuery(this.http, str, str2, HttpUtils.mergeHeaders(HttpUtils.defaultAcceptHeaders(false), paramArr2), paramArr, requestBody).exec(callback);
    }

    public PaginatedResult<Stats> stats(Param[] paramArr) throws AblyException {
        return new PaginatedQuery(this.http, "/stats", HttpUtils.defaultAcceptHeaders(false), paramArr, StatsReader.statsResponseHandler).get();
    }

    public void statsAsync(Param[] paramArr, Callback<AsyncPaginatedResult<Stats>> callback) {
        new AsyncPaginatedQuery(this.http, "/stats", HttpUtils.defaultAcceptHeaders(false), paramArr, StatsReader.statsResponseHandler).get(callback);
    }

    public long time() throws AblyException {
        return timeImpl().sync().longValue();
    }

    public void timeAsync(Callback<Long> callback) {
        timeImpl().async(callback);
    }

    public AblyBase(ClientOptions clientOptions, PlatformAgentProvider platformAgentProvider) throws AblyException {
        if (clientOptions == null) {
            Log.m104746e(getClass().getName(), "no options provided");
            throw AblyException.fromErrorInfo(new ErrorInfo("no options provided", 400, 40000));
        }
        this.options = clientOptions;
        Log.setLevel(clientOptions.logLevel);
        Log.setHandler(clientOptions.logHandler);
        Log.m104748i(getClass().getName(), "started");
        this.platformAgentProvider = platformAgentProvider;
        Auth auth = new Auth(this, clientOptions);
        this.auth = auth;
        HttpCore httpCore = new HttpCore(clientOptions, auth, platformAgentProvider);
        this.httpCore = httpCore;
        this.http = new Http(new AsyncHttpScheduler(httpCore, clientOptions), new SyncHttpScheduler(httpCore));
        this.channels = new InternalChannels();
        this.platform = new Platform();
        this.push = new Push(this);
    }

    public PublishResponse[] publishBatch(Message.Batch[] batchArr, ChannelOptions channelOptions, Param[] paramArr) throws AblyException {
        return publishBatchImpl(batchArr, channelOptions, paramArr).sync();
    }

    public void publishBatchAsync(Message.Batch[] batchArr, ChannelOptions channelOptions, Param[] paramArr, Callback<PublishResponse[]> callback) throws AblyException {
        publishBatchImpl(batchArr, channelOptions, paramArr).async(callback);
    }

    public void onAuthError(ErrorInfo errorInfo) {
    }

    public void onClientIdSet(String str) {
    }

    public void onAuthUpdated(String str, boolean z14) throws AblyException {
    }

    public void onAuthUpdatedAsync(String str, Auth.AuthUpdateResult authUpdateResult) {
    }
}
