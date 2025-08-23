package io.ably.lib.types;

import com.appsflyer.AppsFlyerProperties;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.IOException;
import np3.InterfaceC55851c;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class PublishResponse {
    private static final String TAG = MessageSerializer.class.getName();
    private static HttpCore.BodyHandler<PublishResponse> batchErrorBodyHandler;
    private static HttpCore.BodyHandler<PublishResponse> bulkResponseBodyHandler;

    @InterfaceC55851c(AppsFlyerProperties.CHANNEL)
    public String channelId;
    public ErrorInfo error;
    public String messageId;

    public static class BatchErrorBodyHandler implements HttpCore.BodyHandler<PublishResponse> {
        private BatchErrorBodyHandler() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public PublishResponse[] handleResponseBody(String str, byte[] bArr) throws AblyException {
            try {
                BatchErrorResponse json = HttpConstants.ContentTypes.JSON.equals(str) ? BatchErrorResponse.readJSON(bArr) : "application/x-msgpack".equals(str) ? BatchErrorResponse.readMsgpack(bArr) : null;
                if (json == null) {
                    return null;
                }
                ErrorInfo errorInfo = json.error;
                if (errorInfo != null && errorInfo.code != 40020) {
                    throw AblyException.fromErrorInfo(errorInfo);
                }
                return json.batchResponse;
            } catch (IOException e14) {
                throw AblyException.fromThrowable(e14);
            }
        }
    }

    public static class BulkResponseBodyHandler implements HttpCore.BodyHandler<PublishResponse> {
        private BulkResponseBodyHandler() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public PublishResponse[] handleResponseBody(String str, byte[] bArr) throws AblyException {
            try {
                if (HttpConstants.ContentTypes.JSON.equals(str)) {
                    return PublishResponse.fromJSONArray(bArr);
                }
                if ("application/x-msgpack".equals(str)) {
                    return PublishResponse.fromMsgpackArray(bArr);
                }
                return null;
            } catch (IOException e14) {
                throw AblyException.fromThrowable(e14);
            }
        }
    }

    static {
        batchErrorBodyHandler = new BatchErrorBodyHandler();
        bulkResponseBodyHandler = new BulkResponseBodyHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PublishResponse[] fromJSONArray(byte[] bArr) {
        return (PublishResponse[]) Serialisation.gson.m53906l(new String(bArr), PublishResponse[].class);
    }

    private static PublishResponse fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new PublishResponse().readMsgpack(messageUnpacker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PublishResponse[] fromMsgpackArray(byte[] bArr) throws IOException {
        return fromMsgpackArray(Serialisation.msgpackUnpackerConfig.newUnpacker(bArr));
    }

    public static HttpCore.BodyHandler<PublishResponse> getBulkPublishResponseHandler(int i14) {
        return i14 < 300 ? bulkResponseBodyHandler : batchErrorBodyHandler;
    }

    private PublishResponse readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            if (!messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                strIntern.getClass();
                switch (strIntern) {
                    case "messageId":
                        this.messageId = messageUnpacker.unpackString();
                        break;
                    case "error":
                        this.error = ErrorInfo.fromMsgpack(messageUnpacker);
                        break;
                    case "channel":
                    case "channelId":
                        this.channelId = messageUnpacker.unpackString();
                        break;
                    default:
                        Log.m104750v(TAG, "Unexpected field: " + strIntern);
                        messageUnpacker.skipValue();
                        break;
                }
            } else {
                messageUnpacker.unpackNil();
            }
        }
        return this;
    }

    public static class BatchErrorResponse {
        public PublishResponse[] batchResponse;
        public ErrorInfo error;

        private BatchErrorResponse() {
        }

        public static BatchErrorResponse readJSON(byte[] bArr) {
            return (BatchErrorResponse) Serialisation.gson.m53906l(new String(bArr), BatchErrorResponse.class);
        }

        public static BatchErrorResponse readMsgpack(byte[] bArr) throws IOException {
            return new BatchErrorResponse().readMsgpack(Serialisation.msgpackUnpackerConfig.newUnpacker(bArr));
        }

        public BatchErrorResponse readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
            int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
            for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
                String strIntern = messageUnpacker.unpackString().intern();
                if (messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                    messageUnpacker.unpackNil();
                } else {
                    strIntern.getClass();
                    if (strIntern.equals("error")) {
                        this.error = ErrorInfo.fromMsgpack(messageUnpacker);
                    } else if (!strIntern.equals("batchResponse")) {
                        Log.m104750v(PublishResponse.TAG, "Unexpected field: " + strIntern);
                        messageUnpacker.skipValue();
                    } else {
                        this.batchResponse = PublishResponse.fromMsgpackArray(messageUnpacker);
                    }
                }
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PublishResponse[] fromMsgpackArray(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackArrayHeader = messageUnpacker.unpackArrayHeader();
        PublishResponse[] publishResponseArr = new PublishResponse[iUnpackArrayHeader];
        for (int i14 = 0; i14 < iUnpackArrayHeader; i14++) {
            publishResponseArr[i14] = fromMsgpack(messageUnpacker);
        }
        return publishResponseArr;
    }
}
