package io.ably.lib.types;

import io.ably.lib.transport.Defaults;
import io.ably.lib.util.Log;
import java.io.IOException;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class ConnectionDetails {
    private static final String TAG = "io.ably.lib.types.ConnectionDetails";
    public String clientId;
    public String connectionKey;
    public Long maxFrameSize;
    public Long maxInboundRate;
    public Long maxMessageSize;
    public Long maxOutboundRate;
    public String serverId;
    public Long maxIdleInterval = Long.valueOf(Defaults.maxIdleInterval);
    public Long connectionStateTtl = Long.valueOf(Defaults.connectionStateTtl);

    public static ConnectionDetails fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new ConnectionDetails().readMsgpack(messageUnpacker);
    }

    public ConnectionDetails readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            if (!messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                strIntern.getClass();
                switch (strIntern) {
                    case "maxIdleInterval":
                        this.maxIdleInterval = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "maxFrameSize":
                        this.maxFrameSize = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "connectionKey":
                        this.connectionKey = messageUnpacker.unpackString();
                        break;
                    case "clientId":
                        this.clientId = messageUnpacker.unpackString();
                        break;
                    case "maxInboundRate":
                        this.maxInboundRate = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "serverId":
                        this.serverId = messageUnpacker.unpackString();
                        break;
                    case "maxMessageSize":
                        this.maxMessageSize = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "connectionStateTtl":
                        this.connectionStateTtl = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "maxOutboundRate":
                        this.maxOutboundRate = Long.valueOf(messageUnpacker.unpackLong());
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
}
