package io.ably.lib.transport;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.realtime.Presence;
import io.ably.lib.types.AblyException;
import io.ably.lib.types.ClientOptions;
import io.ably.lib.types.ErrorInfo;
import io.ably.lib.types.Param;
import io.ably.lib.types.ProtocolMessage;
import io.ably.lib.util.AgentHeaderCreator;
import io.ably.lib.util.Log;
import io.ably.lib.util.PlatformAgentProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public interface ITransport {
    public static final String TAG = "io.ably.lib.transport.ITransport";

    public interface ConnectListener {
        void onTransportAvailable(ITransport iTransport);

        void onTransportUnavailable(ITransport iTransport, ErrorInfo errorInfo);
    }

    public interface Factory {
        ITransport getTransport(TransportParams transportParams, ConnectionManager connectionManager);
    }

    public enum Mode {
        clean,
        resume,
        recover
    }

    public static class TransportParams {
        protected String connectionKey;
        protected String connectionSerial;
        protected boolean heartbeats = true;
        protected String host;
        protected Mode mode;
        protected ClientOptions options;
        private final PlatformAgentProvider platformAgentProvider;
        protected int port;

        public TransportParams(ClientOptions clientOptions, PlatformAgentProvider platformAgentProvider) {
            this.options = clientOptions;
            this.platformAgentProvider = platformAgentProvider;
        }

        public ClientOptions getClientOptions() {
            return this.options;
        }

        public Param[] getConnectParams(Param[] paramArr) {
            ArrayList arrayList = new ArrayList(Arrays.asList(paramArr));
            arrayList.add(new Param(Defaults.ABLY_VERSION_PARAM, Defaults.ABLY_VERSION));
            arrayList.add(new Param("format", this.options.useBinaryProtocol ? "msgpack" : TypeaheadConstants.RESPONSE_FORMAT));
            if (!this.options.echoMessages) {
                arrayList.add(new Param("echo", "false"));
            }
            String str = this.connectionKey;
            if (str != null) {
                this.mode = Mode.resume;
                arrayList.add(new Param("resume", str));
                String str2 = this.connectionSerial;
                if (str2 != null) {
                    arrayList.add(new Param("connectionSerial", str2));
                }
            } else if (this.options.recover != null) {
                this.mode = Mode.recover;
                Matcher matcher = Pattern.compile("^([\\w\\-\\!]+):(\\-?\\d+)$").matcher(this.options.recover);
                if (matcher.matches()) {
                    arrayList.add(new Param("recover", matcher.group(1)));
                    arrayList.add(new Param("connectionSerial", matcher.group(2)));
                } else {
                    Log.m104746e(ITransport.TAG, "Invalid recover string specified");
                }
            }
            String str3 = this.options.clientId;
            if (str3 != null) {
                arrayList.add(new Param(Presence.GET_CLIENTID, str3));
            }
            if (!this.heartbeats) {
                arrayList.add(new Param("heartbeats", "false"));
            }
            Param[] paramArr2 = this.options.transportParams;
            if (paramArr2 != null) {
                arrayList.addAll(Arrays.asList(paramArr2));
            }
            arrayList.add(new Param(Defaults.ABLY_AGENT_PARAM, AgentHeaderCreator.create(this.options.agents, this.platformAgentProvider)));
            Log.m104744d(ITransport.TAG, "getConnectParams: params = " + arrayList);
            return (Param[]) arrayList.toArray(new Param[arrayList.size()]);
        }

        public String getHost() {
            return this.host;
        }

        public int getPort() {
            return this.port;
        }
    }

    void close();

    void connect(ConnectListener connectListener);

    String getHost();

    String getURL();

    void receive(ProtocolMessage protocolMessage) throws AblyException;

    void send(ProtocolMessage protocolMessage) throws AblyException;
}
