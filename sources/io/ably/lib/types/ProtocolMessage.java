package io.ably.lib.types;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.cars.utils.Navigation;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.util.Log;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class ProtocolMessage {
    private static final String TAG = "io.ably.lib.types.ProtocolMessage";
    public Action action;
    public AuthDetails auth;
    public String channel;
    public String channelSerial;
    public ConnectionDetails connectionDetails;
    public String connectionId;
    public Long connectionSerial;
    public int count;
    public ErrorInfo error;
    public int flags;

    /* renamed from: id */
    public String f133624id;
    public Message[] messages;
    public Long msgSerial;
    public Map<String, String> params;
    public PresenceMessage[] presence;
    public long timestamp;

    public enum Action {
        heartbeat,
        ack,
        nack,
        connect,
        connected,
        disconnect,
        disconnected,
        close,
        closed,
        error,
        attach,
        attached,
        detach,
        detached,
        presence,
        message,
        sync,
        auth;

        public static Action findByValue(int i14) {
            return values()[i14];
        }

        public int getValue() {
            return ordinal();
        }
    }

    public static class ActionSerializer implements InterfaceC19439q<Action>, InterfaceC19432j<Action> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.InterfaceC19432j
        public Action deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
            return Action.findByValue(abstractC19433k.mo53946i());
        }

        @Override // com.google.gson.InterfaceC19439q
        public AbstractC19433k serialize(Action action, Type type, InterfaceC19438p interfaceC19438p) {
            return new C19437o(Integer.valueOf(action.getValue()));
        }
    }

    public static class AuthDetails {
        public String accessToken;

        private AuthDetails() {
        }

        public static AuthDetails fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
            return new AuthDetails().readMsgpack(messageUnpacker);
        }

        public AuthDetails readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
            int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
            for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
                String strIntern = messageUnpacker.unpackString().intern();
                if (messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                    messageUnpacker.unpackNil();
                } else {
                    strIntern.getClass();
                    if (strIntern.equals("accessToken")) {
                        this.accessToken = messageUnpacker.unpackString();
                    } else {
                        Log.m104750v(ProtocolMessage.TAG, "Unexpected field: " + strIntern);
                        messageUnpacker.skipValue();
                    }
                }
            }
            return this;
        }

        public void writeMsgpack(MessagePacker messagePacker) throws IOException {
            messagePacker.packMapHeader(this.accessToken != null ? 1 : 0);
            if (this.accessToken != null) {
                messagePacker.packString("accessToken");
                messagePacker.packString(this.accessToken);
            }
        }

        public AuthDetails(String str) {
            this.accessToken = str;
        }
    }

    public enum Flag {
        has_presence(0),
        has_backlog(1),
        resumed(2),
        attach_resume(5),
        presence(16),
        publish(17),
        subscribe(18),
        presence_subscribe(19);

        private final int mask;

        Flag(int i14) {
            this.mask = 1 << i14;
        }

        public int getMask() {
            return this.mask;
        }
    }

    public ProtocolMessage() {
    }

    public static boolean ackRequired(ProtocolMessage protocolMessage) {
        Action action = protocolMessage.action;
        return action == Action.message || action == Action.presence;
    }

    public static ProtocolMessage fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new ProtocolMessage().readMsgpack(messageUnpacker);
    }

    public boolean hasFlag(Flag flag) {
        return (this.flags & flag.getMask()) == flag.getMask();
    }

    public ProtocolMessage readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            if (!messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                strIntern.getClass();
                switch (strIntern) {
                    case "msgSerial":
                        this.msgSerial = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "action":
                        this.action = Action.findByValue(messageUnpacker.unpackInt());
                        break;
                    case "presence":
                        this.presence = PresenceSerializer.readMsgpackArray(messageUnpacker);
                        break;
                    case "params":
                        this.params = MessageSerializer.readStringMap(messageUnpacker);
                        break;
                    case "connectionKey":
                        messageUnpacker.unpackString();
                        break;
                    case "messages":
                        this.messages = MessageSerializer.readMsgpackArray(messageUnpacker);
                        break;
                    case "id":
                        this.f133624id = messageUnpacker.unpackString();
                        break;
                    case "auth":
                        this.auth = AuthDetails.fromMsgpack(messageUnpacker);
                        break;
                    case "timestamp":
                        this.timestamp = messageUnpacker.unpackLong();
                        break;
                    case "count":
                        this.count = messageUnpacker.unpackInt();
                        break;
                    case "error":
                        this.error = ErrorInfo.fromMsgpack(messageUnpacker);
                        break;
                    case "flags":
                        this.flags = messageUnpacker.unpackInt();
                        break;
                    case "connectionDetails":
                        this.connectionDetails = ConnectionDetails.fromMsgpack(messageUnpacker);
                        break;
                    case "channel":
                        this.channel = messageUnpacker.unpackString();
                        break;
                    case "connectionSerial":
                        this.connectionSerial = Long.valueOf(messageUnpacker.unpackLong());
                        break;
                    case "channelSerial":
                        this.channelSerial = messageUnpacker.unpackString();
                        break;
                    case "connectionId":
                        this.connectionId = messageUnpacker.unpackString();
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

    public void setFlag(Flag flag) {
        this.flags = flag.getMask() | this.flags;
    }

    public void setFlags(int i14) {
        this.flags = i14 | this.flags;
    }

    public void writeMsgpack(MessagePacker messagePacker) throws IOException {
        int i14 = this.channel != null ? 2 : 1;
        if (this.msgSerial != null) {
            i14++;
        }
        if (this.messages != null) {
            i14++;
        }
        if (this.presence != null) {
            i14++;
        }
        if (this.auth != null) {
            i14++;
        }
        if (this.flags != 0) {
            i14++;
        }
        if (this.params != null) {
            i14++;
        }
        if (this.channelSerial != null) {
            i14++;
        }
        messagePacker.packMapHeader(i14);
        messagePacker.packString("action");
        messagePacker.packInt(this.action.getValue());
        if (this.channel != null) {
            messagePacker.packString(AppsFlyerProperties.CHANNEL);
            messagePacker.packString(this.channel);
        }
        if (this.msgSerial != null) {
            messagePacker.packString("msgSerial");
            messagePacker.packLong(this.msgSerial.longValue());
        }
        if (this.messages != null) {
            messagePacker.packString(C20312i.f69494e);
            MessageSerializer.writeMsgpackArray(this.messages, messagePacker);
        }
        if (this.presence != null) {
            messagePacker.packString("presence");
            PresenceSerializer.writeMsgpackArray(this.presence, messagePacker);
        }
        if (this.auth != null) {
            messagePacker.packString("auth");
            this.auth.writeMsgpack(messagePacker);
        }
        if (this.flags != 0) {
            messagePacker.packString("flags");
            messagePacker.packInt(this.flags);
        }
        if (this.params != null) {
            messagePacker.packString(Navigation.CAR_SEARCH_PARAMS);
            MessageSerializer.write(this.params, messagePacker);
        }
        if (this.channelSerial != null) {
            messagePacker.packString("channelSerial");
            messagePacker.packString(this.channelSerial);
        }
    }

    public ProtocolMessage(Action action) {
        this.action = action;
    }

    public ProtocolMessage(Action action, String str) {
        this.action = action;
        this.channel = str;
    }
}
