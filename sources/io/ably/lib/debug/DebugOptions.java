package io.ably.lib.debug;

import io.ably.lib.http.HttpCore;
import io.ably.lib.transport.ITransport;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ProtocolMessage;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class DebugOptions extends ClientOptions {
    public RawHttpListener httpListener;
    public RawProtocolListener protocolListener;
    public ITransport.Factory transportFactory;

    public interface RawHttpListener {
        void onRawHttpException(String str, String str2, Throwable th4);

        HttpCore.Response onRawHttpRequest(String str, HttpURLConnection httpURLConnection, String str2, String str3, Map<String, List<String>> map, HttpCore.RequestBody requestBody);

        void onRawHttpResponse(String str, String str2, HttpCore.Response response);
    }

    public interface RawProtocolListener {
        void onRawConnect(String str);

        void onRawConnectRequested(String str);

        void onRawMessageRecv(ProtocolMessage protocolMessage);

        void onRawMessageSend(ProtocolMessage protocolMessage);
    }

    public DebugOptions() {
        this.pushFullWait = true;
    }

    public DebugOptions(String str) throws AblyException {
        super(str);
        this.pushFullWait = true;
    }
}
