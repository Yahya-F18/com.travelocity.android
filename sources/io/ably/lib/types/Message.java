package io.ably.lib.types;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.google.gson.JsonParseException;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class Message extends BaseMessage {
    private static final String CONNECTION_KEY = "connectionKey";
    private static final String EXTRAS = "extras";
    private static final String NAME = "name";
    private static final String TAG = "io.ably.lib.types.Message";
    public String connectionKey;
    public MessageExtras extras;
    public String name;

    public static class Serializer implements InterfaceC19439q<Message>, InterfaceC19432j<Message> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.InterfaceC19432j
        public Message deserialize(AbstractC19433k abstractC19433k, Type type, InterfaceC19431i interfaceC19431i) throws JsonParseException {
            if (!(abstractC19433k instanceof C19435m)) {
                throw new JsonParseException("Expected an object but got \"" + abstractC19433k.getClass() + "\".");
            }
            Message message = new Message();
            try {
                message.read((C19435m) abstractC19433k);
                return message;
            } catch (MessageDecodeException e14) {
                e14.printStackTrace();
                throw new JsonParseException("Failed to deserialize Message from JSON.", e14);
            }
        }

        @Override // com.google.gson.InterfaceC19439q
        public AbstractC19433k serialize(Message message, Type type, InterfaceC19438p interfaceC19438p) {
            C19435m jsonObject = BaseMessage.toJsonObject(message);
            String str = message.name;
            if (str != null) {
                jsonObject.m53962A("name", str);
            }
            MessageExtras messageExtras = message.extras;
            if (messageExtras != null) {
                jsonObject.m53972u(Message.EXTRAS, Serialisation.gson.m53897D(messageExtras));
            }
            String str2 = message.connectionKey;
            if (str2 != null) {
                jsonObject.m53962A(Message.CONNECTION_KEY, str2);
            }
            return jsonObject;
        }
    }

    public Message() {
    }

    public static Message fromEncoded(C19435m c19435m, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            Message message = (Message) Serialisation.gson.m53901g(c19435m, Message.class);
            message.decode(channelOptions);
            return message;
        } catch (Exception e14) {
            Log.m104747e(Message.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static Message[] fromEncodedArray(C19430h c19430h, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            Message[] messageArr = new Message[c19430h.size()];
            for (int i14 = 0; i14 < c19430h.size(); i14++) {
                AbstractC19433k abstractC19433kM53953y = c19430h.m53953y(i14);
                if (!abstractC19433kM53953y.m53960s()) {
                    throw new JsonParseException("Not all JSON elements are of type JSON Object.");
                }
                messageArr[i14] = fromEncoded(abstractC19433kM53953y.m53956k(), channelOptions);
            }
            return messageArr;
        } catch (Exception e14) {
            e14.printStackTrace();
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static Message fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new Message().readMsgpack(messageUnpacker);
    }

    @Override // io.ably.lib.types.BaseMessage
    public void read(C19435m c19435m) throws MessageDecodeException {
        super.read(c19435m);
        this.name = readString(c19435m, "name");
        AbstractC19433k abstractC19433kM53965D = c19435m.m53965D(EXTRAS);
        if (abstractC19433kM53965D != null) {
            if (abstractC19433kM53965D instanceof C19435m) {
                this.extras = MessageExtras.read((C19435m) abstractC19433kM53965D);
                return;
            }
            throw MessageDecodeException.fromDescription("Message extras is of type \"" + abstractC19433kM53965D.getClass() + "\" when expected a JSON object.");
        }
    }

    public Message readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            MessageFormat nextFormat = messageUnpacker.getNextFormat();
            if (nextFormat.equals(MessageFormat.NIL)) {
                messageUnpacker.unpackNil();
            } else if (!super.readField(messageUnpacker, strIntern, nextFormat)) {
                if (strIntern.equals("name")) {
                    this.name = messageUnpacker.unpackString();
                } else if (strIntern.equals(EXTRAS)) {
                    this.extras = MessageExtras.read(messageUnpacker);
                } else {
                    Log.m104750v(TAG, "Unexpected field: " + strIntern);
                    messageUnpacker.skipValue();
                }
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("{Message");
        super.getDetails(sb4);
        if (this.name != null) {
            sb4.append(" name=");
            sb4.append(this.name);
        }
        sb4.append('}');
        return sb4.toString();
    }

    public void writeMsgpack(MessagePacker messagePacker) throws IOException {
        int iCountFields = super.countFields();
        if (this.name != null) {
            iCountFields++;
        }
        if (this.extras != null) {
            iCountFields++;
        }
        messagePacker.packMapHeader(iCountFields);
        super.writeFields(messagePacker);
        if (this.name != null) {
            messagePacker.packString("name");
            messagePacker.packString(this.name);
        }
        if (this.extras != null) {
            messagePacker.packString(EXTRAS);
            this.extras.write(messagePacker);
        }
    }

    public Message(String str, Object obj) {
        this(str, obj, null, null);
    }

    public Message(String str, Object obj, String str2) {
        this(str, obj, str2, null);
    }

    public Message(String str, Object obj, MessageExtras messageExtras) {
        this(str, obj, null, messageExtras);
    }

    public Message(String str, Object obj, String str2, MessageExtras messageExtras) {
        this.name = str;
        this.clientId = str2;
        this.data = obj;
        this.extras = messageExtras;
    }

    public static Message fromEncoded(String str, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            return fromEncoded(((C19435m) Serialisation.gson.m53906l(str, C19435m.class)).m53956k(), channelOptions);
        } catch (Exception e14) {
            Log.m104747e(Message.class.getName(), e14.getMessage(), e14);
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }

    public static class Batch {
        public String[] channels;
        public Message[] messages;

        public Batch(String str, Message[] messageArr) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("A Batch spec cannot have an empty set of channels");
            }
            if (messageArr == null || messageArr.length == 0) {
                throw new IllegalArgumentException("A Batch spec cannot have an empty set of messages");
            }
            this.channels = new String[]{str};
            this.messages = messageArr;
        }

        public void writeMsgpack(MessagePacker messagePacker) throws IOException {
            messagePacker.packMapHeader(2);
            messagePacker.packString("channels");
            messagePacker.packArrayHeader(this.channels.length);
            for (String str : this.channels) {
                messagePacker.packString(str);
            }
            messagePacker.packString(C20312i.f69494e);
            MessageSerializer.writeMsgpackArray(this.messages, messagePacker);
        }

        public Batch(String[] strArr, Message[] messageArr) {
            if (strArr != null && strArr.length != 0) {
                if (messageArr != null && messageArr.length != 0) {
                    this.channels = strArr;
                    this.messages = messageArr;
                    return;
                }
                throw new IllegalArgumentException("A Batch spec cannot have an empty set of messages");
            }
            throw new IllegalArgumentException("A Batch spec cannot have an empty set of channels");
        }

        public Batch(Collection<String> collection, Collection<Message> collection2) {
            this((String[]) collection.toArray(new String[0]), (Message[]) collection2.toArray(new Message[0]));
        }
    }

    public static Message[] fromEncodedArray(String str, ChannelOptions channelOptions) throws MessageDecodeException {
        try {
            return fromEncodedArray((C19430h) Serialisation.gson.m53906l(str, C19430h.class), channelOptions);
        } catch (Exception e14) {
            e14.printStackTrace();
            throw MessageDecodeException.fromDescription(e14.getMessage());
        }
    }
}
