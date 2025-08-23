package io.ably.lib.transport;

import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import io.ably.lib.BuildConfig;
import io.ably.lib.transport.ITransport;
import io.ably.lib.transport.WebSocketTransport;
import io.ably.lib.types.ClientOptions;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes11.dex */
public class Defaults {
    public static final String ABLY_AGENT_HEADER = "Ably-Agent";
    public static final String ABLY_AGENT_PARAM = "agent";
    public static final String ABLY_VERSION_HEADER = "X-Ably-Version";
    public static final float ABLY_VERSION_NUMBER = 1.0f;
    public static final String ABLY_VERSION_PARAM = "v";
    public static final String HOST_REALTIME = "realtime.ably.io";
    public static final String HOST_REST = "rest.ably.io";
    public static final int HTTP_ASYNC_THREADPOOL_SIZE = 64;
    public static final int HTTP_MAX_RETRY_COUNT = 3;
    public static final int PORT = 80;
    public static final int TLS_PORT = 443;
    public static final String ABLY_VERSION = new DecimalFormat("0.0", new DecimalFormatSymbols(Locale.ENGLISH)).format(1.0d);
    public static final String ABLY_AGENT_VERSION = String.format("%s/%s", "ably-java", BuildConfig.VERSION);
    public static final String[] HOST_FALLBACKS = {"A.ably-realtime.com", "B.ably-realtime.com", "C.ably-realtime.com", "D.ably-realtime.com", "E.ably-realtime.com"};
    public static int TIMEOUT_CONNECT = 15000;
    public static int TIMEOUT_DISCONNECT = 15000;
    public static int TIMEOUT_CHANNEL_RETRY = 15000;
    public static int TIMEOUT_HTTP_OPEN = 4000;
    public static int TIMEOUT_HTTP_REQUEST = 15000;
    public static int httpMaxRetryDuration = 15000;
    public static long realtimeRequestTimeout = ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
    public static long suspendedRetryTimeout = 30000;
    public static long fallbackRetryTimeout = 600000;
    public static long maxIdleInterval = 20000;
    public static long connectionStateTtl = 120000;
    public static final ITransport.Factory TRANSPORT = new WebSocketTransport.Factory();

    public static String[] getEnvironmentFallbackHosts(String str) {
        return new String[]{str + "-a-fallback.ably-realtime.com", str + "-b-fallback.ably-realtime.com", str + "-c-fallback.ably-realtime.com", str + "-d-fallback.ably-realtime.com", str + "-e-fallback.ably-realtime.com"};
    }

    public static int getPort(ClientOptions clientOptions) {
        if (clientOptions.tls) {
            int i14 = clientOptions.tlsPort;
            return i14 != 0 ? i14 : TLS_PORT;
        }
        int i15 = clientOptions.port;
        if (i15 != 0) {
            return i15;
        }
        return 80;
    }
}
