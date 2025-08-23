package io.ably.lib.types;

import io.ably.lib.push.Storage;
import io.ably.lib.rest.Auth;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.Log;
import java.util.Map;

/* loaded from: classes11.dex */
public class ClientOptions extends Auth.AuthOptions {
    public boolean addRequestIds;
    public Map<String, String> agents;
    public int asyncHttpThreadpoolSize;
    public boolean autoConnect;
    public int channelRetryTimeout;
    public String clientId;
    public Auth.TokenParams defaultTokenParams;
    public long disconnectedRetryTimeout;
    public boolean echoMessages;
    public String environment;
    public String[] fallbackHosts;

    @Deprecated
    public boolean fallbackHostsUseDefault;
    public long fallbackRetryTimeout;
    public Map<String, String> headers;
    public int httpMaxRetryCount;
    public int httpMaxRetryDuration;
    public int httpOpenTimeout;
    public int httpRequestTimeout;
    public boolean idempotentRestPublishing;
    public Storage localStorage;
    public Log.LogHandler logHandler;
    public int logLevel;
    public int port;
    public ProxyOptions proxy;
    public boolean pushFullWait;
    public boolean queueMessages;
    public String realtimeHost;
    public long realtimeRequestTimeout;
    public String recover;
    public String restHost;
    public long suspendedRetryTimeout;
    public boolean tls;
    public int tlsPort;
    public Param[] transportParams;
    public boolean useBinaryProtocol;

    public ClientOptions() {
        this.tls = true;
        this.autoConnect = true;
        this.useBinaryProtocol = true;
        this.queueMessages = true;
        this.echoMessages = true;
        this.idempotentRestPublishing = true;
        this.httpOpenTimeout = Defaults.TIMEOUT_HTTP_OPEN;
        this.httpRequestTimeout = Defaults.TIMEOUT_HTTP_REQUEST;
        this.httpMaxRetryDuration = Defaults.httpMaxRetryDuration;
        this.httpMaxRetryCount = 3;
        this.realtimeRequestTimeout = Defaults.realtimeRequestTimeout;
        this.disconnectedRetryTimeout = Defaults.TIMEOUT_DISCONNECT;
        this.suspendedRetryTimeout = Defaults.suspendedRetryTimeout;
        this.fallbackRetryTimeout = Defaults.fallbackRetryTimeout;
        this.defaultTokenParams = new Auth.TokenParams();
        this.channelRetryTimeout = Defaults.TIMEOUT_CHANNEL_RETRY;
        this.asyncHttpThreadpoolSize = 64;
        this.pushFullWait = false;
        this.localStorage = null;
        this.addRequestIds = false;
    }

    public ClientOptions(String str) throws AblyException {
        super(str);
        this.tls = true;
        this.autoConnect = true;
        this.useBinaryProtocol = true;
        this.queueMessages = true;
        this.echoMessages = true;
        this.idempotentRestPublishing = true;
        this.httpOpenTimeout = Defaults.TIMEOUT_HTTP_OPEN;
        this.httpRequestTimeout = Defaults.TIMEOUT_HTTP_REQUEST;
        this.httpMaxRetryDuration = Defaults.httpMaxRetryDuration;
        this.httpMaxRetryCount = 3;
        this.realtimeRequestTimeout = Defaults.realtimeRequestTimeout;
        this.disconnectedRetryTimeout = Defaults.TIMEOUT_DISCONNECT;
        this.suspendedRetryTimeout = Defaults.suspendedRetryTimeout;
        this.fallbackRetryTimeout = Defaults.fallbackRetryTimeout;
        this.defaultTokenParams = new Auth.TokenParams();
        this.channelRetryTimeout = Defaults.TIMEOUT_CHANNEL_RETRY;
        this.asyncHttpThreadpoolSize = 64;
        this.pushFullWait = false;
        this.localStorage = null;
        this.addRequestIds = false;
        this.logLevel = 5;
    }
}
