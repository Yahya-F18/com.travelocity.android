package io.ably.lib.transport;

import fx3.InterfaceC28495b;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.transport.ITransport;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Param;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.types.ProtocolSerializer;
import io.ably.lib.util.AgentHeaderCreator;
import io.ably.lib.util.Log;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Timer;
import java.util.TimerTask;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import jx3.InterfaceC38423f;
import kx3.InterfaceC42361h;
import org.java_websocket.client.AbstractRunnableC58291b;
import org.java_websocket.exceptions.WebsocketNotConnectedException;

/* loaded from: classes11.dex */
public class WebSocketTransport implements ITransport {
    private static final int ABNORMAL_CLOSE = 1006;
    private static final int BUGGYCLOSE = -2;
    private static final int CLOSE_NORMAL = 1000;
    private static final int CLOSE_PROTOCOL_ERROR = 1002;
    private static final int EXTENSION = 1010;
    private static final int GOING_AWAY = 1001;
    private static final int NEVER_CONNECTED = -1;
    private static final int NO_UTF8 = 1007;
    private static final int POLICY_VALIDATION = 1008;
    private static final int REFUSE = 1003;
    private static final String TAG = "io.ably.lib.transport.WebSocketTransport";
    private static final int TLS_ERROR = 1015;
    private static final int TOOBIG = 1009;
    private static final int UNEXPECTED_CONDITION = 1011;
    private final boolean channelBinaryMode;
    private ITransport.ConnectListener connectListener;
    private final ConnectionManager connectionManager;
    private final ITransport.TransportParams params;
    private WsClient wsConnection;
    private String wsUri;

    public static class Factory implements ITransport.Factory {
        @Override // io.ably.lib.transport.ITransport.Factory
        public WebSocketTransport getTransport(ITransport.TransportParams transportParams, ConnectionManager connectionManager) {
            return new WebSocketTransport(transportParams, connectionManager);
        }
    }

    public interface WebSocketReceiver {
        void onMessage(ProtocolMessage protocolMessage) throws AblyException;
    }

    public WebSocketTransport(ITransport.TransportParams transportParams, ConnectionManager connectionManager) {
        this.params = transportParams;
        this.connectionManager = connectionManager;
        this.channelBinaryMode = transportParams.options.useBinaryProtocol;
        transportParams.heartbeats = false;
    }

    @Override // io.ably.lib.transport.ITransport
    public void close() {
        Log.m104744d(TAG, "close()");
        synchronized (this) {
            try {
                WsClient wsClient = this.wsConnection;
                if (wsClient != null) {
                    wsClient.close();
                    this.wsConnection = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // io.ably.lib.transport.ITransport
    public void connect(ITransport.ConnectListener connectListener) {
        this.connectListener = connectListener;
        try {
            boolean z14 = this.params.options.tls;
            this.wsUri = (z14 ? "wss://" : "ws://") + this.params.host + ':' + this.params.port + AgentHeaderCreator.AGENT_DIVIDER;
            Param[] connectParams = this.params.getConnectParams(this.connectionManager.ably.auth.getAuthParams());
            if (connectParams.length > 0) {
                this.wsUri = HttpUtils.encodeParams(this.wsUri, connectParams);
            }
            Log.m104744d(TAG, "connect(); wsUri = " + this.wsUri);
            synchronized (this) {
                try {
                    this.wsConnection = new WsClient(URI.create(this.wsUri), new WebSocketReceiver() { // from class: io.ably.lib.transport.b
                        @Override // io.ably.lib.transport.WebSocketTransport.WebSocketReceiver
                        public final void onMessage(ProtocolMessage protocolMessage) throws AblyException {
                            this.f133621a.receive(protocolMessage);
                        }
                    });
                    if (z14) {
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, null);
                        this.wsConnection.setSocketFactory(new SafeSSLSocketFactory(sSLContext.getSocketFactory()));
                    }
                } finally {
                }
            }
            this.wsConnection.connect();
        } catch (AblyException e14) {
            Log.m104747e(TAG, "Unexpected exception attempting connection; wsUri = " + this.wsUri, e14);
            connectListener.onTransportUnavailable(this, e14.errorInfo);
        } catch (Throwable th4) {
            Log.m104747e(TAG, "Unexpected exception attempting connection; wsUri = " + this.wsUri, th4);
            connectListener.onTransportUnavailable(this, AblyException.fromThrowable(th4).errorInfo);
        }
    }

    @Override // io.ably.lib.transport.ITransport
    public String getHost() {
        return this.params.host;
    }

    @Override // io.ably.lib.transport.ITransport
    public String getURL() {
        return this.wsUri;
    }

    @Override // io.ably.lib.transport.ITransport
    public void receive(ProtocolMessage protocolMessage) throws AblyException {
        this.connectionManager.onMessage(this, protocolMessage);
    }

    @Override // io.ably.lib.transport.ITransport
    public void send(ProtocolMessage protocolMessage) throws AblyException {
        String str = TAG;
        Log.m104744d(str, "send(); action = " + protocolMessage.action);
        try {
            if (!this.channelBinaryMode) {
                if (Log.level <= 2) {
                    Log.m104750v(str, "send(): " + new String(ProtocolSerializer.writeJSON(protocolMessage)));
                }
                this.wsConnection.send(ProtocolSerializer.writeJSON(protocolMessage));
                return;
            }
            byte[] bArrWriteMsgpack = ProtocolSerializer.writeMsgpack(protocolMessage);
            if (Log.level <= 2) {
                ProtocolMessage msgpack = ProtocolSerializer.readMsgpack(bArrWriteMsgpack);
                Log.m104750v(str, "send(): " + msgpack.action + ": " + new String(ProtocolSerializer.writeJSON(msgpack)));
            }
            this.wsConnection.send(bArrWriteMsgpack);
        } catch (WebsocketNotConnectedException e14) {
            ITransport.ConnectListener connectListener = this.connectListener;
            if (connectListener == null) {
                throw AblyException.fromThrowable(e14);
            }
            connectListener.onTransportUnavailable(this, AblyException.fromThrowable(e14).errorInfo);
        } catch (Exception e15) {
            throw AblyException.fromThrowable(e15);
        }
    }

    public String toString() {
        return WebSocketTransport.class.getName() + " {" + getURL() + "}";
    }

    public class WsClient extends AbstractRunnableC58291b {
        private TimerTask activityTimerTask;
        private long lastActivityTime;
        private final WebSocketReceiver receiver;
        private boolean shouldExplicitlyVerifyHostname;
        private Timer timer;

        public WsClient(URI uri, WebSocketReceiver webSocketReceiver) {
            super(uri);
            this.timer = new Timer();
            this.activityTimerTask = null;
            this.shouldExplicitlyVerifyHostname = true;
            this.receiver = webSocketReceiver;
        }

        private synchronized void checkActivity() {
            long activityTimeout = getActivityTimeout();
            if (activityTimeout == 0) {
                Log.m104750v(WebSocketTransport.TAG, "checkActivity: infinite timeout");
            } else {
                if (this.activityTimerTask != null) {
                    return;
                }
                startActivityTimer(activityTimeout + 100);
            }
        }

        private synchronized void dispose() {
            try {
                this.timer.cancel();
                this.timer = null;
            } catch (IllegalStateException unused) {
            }
        }

        private synchronized void flagActivity() {
            this.lastActivityTime = System.currentTimeMillis();
            WebSocketTransport.this.connectionManager.setLastActivity(this.lastActivityTime);
            if (this.activityTimerTask == null && WebSocketTransport.this.connectionManager.maxIdleInterval != 0) {
                checkActivity();
            }
        }

        private long getActivityTimeout() {
            return WebSocketTransport.this.connectionManager.maxIdleInterval + WebSocketTransport.this.connectionManager.ably.options.realtimeRequestTimeout;
        }

        private boolean isHostnameVerified(String str) {
            SSLSession sSLSession = getSSLSession();
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
                Log.m104750v(WebSocketTransport.TAG, "Successfully verified hostname");
                return true;
            }
            Log.m104746e(WebSocketTransport.TAG, "Hostname verification failed, expected " + str + ", found " + sSLSession.getPeerHost());
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void onActivityTimerExpiry() {
            this.activityTimerTask = null;
            long activityTimeout = getActivityTimeout() - (System.currentTimeMillis() - this.lastActivityTime);
            if (activityTimeout > 0) {
                Log.m104750v(WebSocketTransport.TAG, "onActivityTimerExpiry: ok");
                startActivityTimer(activityTimeout + 100);
                return;
            }
            Log.m104746e(WebSocketTransport.TAG, "No activity for " + getActivityTimeout() + "ms, closing connection");
            closeConnection(WebSocketTransport.ABNORMAL_CLOSE, "timed out");
        }

        private synchronized void schedule(TimerTask timerTask, long j14) {
            Timer timer = this.timer;
            if (timer != null) {
                try {
                    timer.schedule(timerTask, j14);
                } catch (IllegalStateException e14) {
                    Log.m104747e(WebSocketTransport.TAG, "Unexpected exception scheduling activity timer", e14);
                }
            }
        }

        private synchronized void startActivityTimer(long j14) {
            if (this.activityTimerTask == null) {
                TimerTask timerTask = new TimerTask() { // from class: io.ably.lib.transport.WebSocketTransport.WsClient.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            WsClient.this.onActivityTimerExpiry();
                        } catch (Throwable th4) {
                            Log.m104747e(WebSocketTransport.TAG, "Unexpected exception in activity timer handler", th4);
                        }
                    }
                };
                this.activityTimerTask = timerTask;
                schedule(timerTask, j14);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
        @Override // org.java_websocket.client.AbstractRunnableC58291b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onClose(int r4, java.lang.String r5, boolean r6) {
            /*
                r3 = this;
                java.lang.String r0 = io.ably.lib.transport.WebSocketTransport.access$000()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "onClose(): wsCode = "
                r1.append(r2)
                r1.append(r4)
                java.lang.String r2 = "; wsReason = "
                r1.append(r2)
                r1.append(r5)
                java.lang.String r5 = "; remote = "
                r1.append(r5)
                r1.append(r6)
                java.lang.String r5 = r1.toString()
                io.ably.lib.util.Log.m104744d(r0, r5)
                r5 = -2
                if (r4 == r5) goto L4f
                r5 = -1
                if (r4 == r5) goto L4f
                r5 = 1000(0x3e8, float:1.401E-42)
                if (r4 == r5) goto L4f
                r5 = 1001(0x3e9, float:1.403E-42)
                if (r4 == r5) goto L4f
                r5 = 1003(0x3eb, float:1.406E-42)
                if (r4 == r5) goto L4c
                r5 = 1006(0x3ee, float:1.41E-42)
                if (r4 == r5) goto L4f
                r5 = 1008(0x3f0, float:1.413E-42)
                if (r4 == r5) goto L4c
                r5 = 1009(0x3f1, float:1.414E-42)
                if (r4 == r5) goto L49
                io.ably.lib.types.ErrorInfo r4 = io.ably.lib.transport.ConnectionManager.REASON_FAILED
                goto L51
            L49:
                io.ably.lib.types.ErrorInfo r4 = io.ably.lib.transport.ConnectionManager.REASON_TOO_BIG
                goto L51
            L4c:
                io.ably.lib.types.ErrorInfo r4 = io.ably.lib.transport.ConnectionManager.REASON_REFUSED
                goto L51
            L4f:
                io.ably.lib.types.ErrorInfo r4 = io.ably.lib.transport.ConnectionManager.REASON_DISCONNECTED
            L51:
                io.ably.lib.transport.WebSocketTransport r5 = io.ably.lib.transport.WebSocketTransport.this
                io.ably.lib.transport.ITransport$ConnectListener r5 = io.ably.lib.transport.WebSocketTransport.access$200(r5)
                io.ably.lib.transport.WebSocketTransport r6 = io.ably.lib.transport.WebSocketTransport.this
                r5.onTransportUnavailable(r6, r4)
                r3.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.transport.WebSocketTransport.WsClient.onClose(int, java.lang.String, boolean):void");
        }

        @Override // org.java_websocket.client.AbstractRunnableC58291b
        public void onError(Exception exc) {
            Log.m104747e(WebSocketTransport.TAG, "Connection error ", exc);
            WebSocketTransport.this.connectListener.onTransportUnavailable(WebSocketTransport.this, new ErrorInfo(exc.getMessage(), 503, 80000));
        }

        @Override // org.java_websocket.client.AbstractRunnableC58291b
        public void onMessage(ByteBuffer byteBuffer) {
            try {
                ProtocolMessage msgpack = ProtocolSerializer.readMsgpack(byteBuffer.array());
                Log.m104744d(WebSocketTransport.TAG, "onMessage(): msg (binary) = " + msgpack);
                WebSocketTransport.this.preProcessReceivedMessage(msgpack);
                this.receiver.onMessage(msgpack);
            } catch (AblyException e14) {
                Log.m104747e(WebSocketTransport.TAG, "Unexpected exception processing received binary message", e14);
            }
            flagActivity();
        }

        @Override // org.java_websocket.client.AbstractRunnableC58291b
        public void onOpen(InterfaceC42361h interfaceC42361h) {
            Log.m104744d(WebSocketTransport.TAG, "onOpen()");
            if (WebSocketTransport.this.params.options.tls && this.shouldExplicitlyVerifyHostname && !isHostnameVerified(WebSocketTransport.this.params.host)) {
                close();
            } else {
                WebSocketTransport.this.connectListener.onTransportAvailable(WebSocketTransport.this);
                flagActivity();
            }
        }

        @Override // org.java_websocket.client.AbstractRunnableC58291b
        public void onSetSSLParameters(SSLParameters sSLParameters) {
            try {
                super.onSetSSLParameters(sSLParameters);
                this.shouldExplicitlyVerifyHostname = false;
            } catch (NoSuchMethodError e14) {
                Log.m104753w(WebSocketTransport.TAG, "Error when trying to set SSL parameters, most likely due to an old Java API version", e14);
                this.shouldExplicitlyVerifyHostname = true;
            }
        }

        @Override // fx3.AbstractC28496c, fx3.InterfaceC28498e
        public void onWebsocketPing(InterfaceC28495b interfaceC28495b, InterfaceC38423f interfaceC38423f) {
            Log.m104744d(WebSocketTransport.TAG, "onWebsocketPing()");
            super.onWebsocketPing(interfaceC28495b, interfaceC38423f);
            flagActivity();
        }

        @Override // org.java_websocket.client.AbstractRunnableC58291b
        public void onMessage(String str) {
            try {
                ProtocolMessage protocolMessageFromJSON = ProtocolSerializer.fromJSON(str);
                Log.m104744d(WebSocketTransport.TAG, "onMessage(): msg (text) = " + protocolMessageFromJSON);
                WebSocketTransport.this.preProcessReceivedMessage(protocolMessageFromJSON);
                this.receiver.onMessage(protocolMessageFromJSON);
            } catch (AblyException e14) {
                Log.m104747e(WebSocketTransport.TAG, "Unexpected exception processing received text message", e14);
            }
            flagActivity();
        }
    }

    public void preProcessReceivedMessage(ProtocolMessage protocolMessage) {
    }
}
