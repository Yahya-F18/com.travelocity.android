package io.ably.lib.types;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.IOException;
import java.lang.reflect.Type;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class PresenceMessage extends BaseMessage implements Cloneable {
    private static final String TAG = "io.ably.lib.types.PresenceMessage";
    public Action action;

    public enum Action {
        absent,
        present,
        enter,
        leave,
        update;

        public static Action findByValue(int i14) {
            return values()[i14];
        }

        public int getValue() {
            return ordinal();
        }
    }

    public static class ActionSerializer implements InterfaceC19432j<Action> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.InterfaceC19432j
        public Action deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
            return Action.findByValue(abstractC19433k.mo53946i());
        }
    }

    public static class Serializer implements InterfaceC19439q<PresenceMessage> {
        @Override // com.google.gson.InterfaceC19439q
        public AbstractC19433k serialize(PresenceMessage presenceMessage, Type type, InterfaceC19438p interfaceC19438p) {
            C19435m jsonObject = BaseMessage.toJsonObject(presenceMessage);
            Action action = presenceMessage.action;
            if (action != null) {
                jsonObject.m53975y("action", Integer.valueOf(action.getValue()));
            }
            return jsonObject;
        }
    }

    public PresenceMessage() {
    }

    public static PresenceMessage fromEncoded(C19435m c19435m, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            PresenceMessage presenceMessage = (PresenceMessage) Serialisation.gson.m53901g(c19435m, PresenceMessage.class);
            presenceMessage.decode(channelOptions);
            if (presenceMessage.action != null) {
                return presenceMessage;
            }
            throw MessageDecodeException.fromDescription("Action cannot be null/empty");
        } catch (Exception e14) {
            Log.m104747e(PresenceMessage.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static PresenceMessage[] fromEncodedArray(C19430h c19430h, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            PresenceMessage[] presenceMessageArr = new PresenceMessage[c19430h.size()];
            for (int i14 = 0; i14 < c19430h.size(); i14++) {
                AbstractC19433k abstractC19433kM53953y = c19430h.m53953y(i14);
                if (!abstractC19433kM53953y.m53960s()) {
                    throw new JsonParseException("Not all JSON elements are of type JSON Object.");
                }
                presenceMessageArr[i14] = fromEncoded(abstractC19433kM53953y.m53956k(), channelOptions);
            }
            return presenceMessageArr;
        } catch (Exception e14) {
            Log.m104747e(PresenceMessage.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static PresenceMessage fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new PresenceMessage().readMsgpack(messageUnpacker);
    }

    public Object clone() {
        PresenceMessage presenceMessage = new PresenceMessage();
        presenceMessage.f133623id = this.f133623id;
        presenceMessage.timestamp = this.timestamp;
        presenceMessage.clientId = this.clientId;
        presenceMessage.connectionId = this.connectionId;
        presenceMessage.encoding = this.encoding;
        presenceMessage.data = this.data;
        presenceMessage.action = this.action;
        return presenceMessage;
    }

    public String memberKey() {
        return this.connectionId + ':' + this.clientId;
    }

    public PresenceMessage readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            MessageFormat nextFormat = messageUnpacker.getNextFormat();
            if (nextFormat.equals(MessageFormat.NIL)) {
                messageUnpacker.unpackNil();
            } else if (!super.readField(messageUnpacker, strIntern, nextFormat)) {
                if (strIntern.equals("action")) {
                    this.action = Action.findByValue(messageUnpacker.unpackInt());
                } else {
                    Log.m104750v(TAG, "Unexpected field: " + strIntern);
                    messageUnpacker.skipValue();
                }
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("{PresenceMessage");
        super.getDetails(sb4);
        sb4.append(" action=");
        sb4.append(this.action.name());
        sb4.append('}');
        return sb4.toString();
    }

    public void writeMsgpack(MessagePacker messagePacker) throws IOException {
        messagePacker.packMapHeader(super.countFields() + 1);
        super.writeFields(messagePacker);
        messagePacker.packString("action");
        messagePacker.packInt(this.action.getValue());
    }

    public PresenceMessage(Action action, String str) {
        this(action, str, null);
    }

    public PresenceMessage(Action action, String str, Object obj) {
        this.action = action;
        this.clientId = str;
        this.data = obj;
    }

    public static PresenceMessage fromEncoded(String str, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            return fromEncoded((C19435m) Serialisation.gson.m53906l(str, C19435m.class), channelOptions);
        } catch (Exception e14) {
            Log.m104747e(PresenceMessage.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static PresenceMessage[] fromEncodedArray(String str, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            return fromEncodedArray((C19430h) Serialisation.gson.m53906l(str, C19430h.class), channelOptions);
        } catch (Exception e14) {
            Log.m104747e(PresenceMessage.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }
}
