package io.ably.lib.types;

import io.ably.lib.http.HttpConstants;
import io.ably.lib.http.HttpCore;
import io.ably.lib.http.HttpUtils;
import io.ably.lib.types.Message;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class MessageSerializer {
    private static HttpCore.BodyHandler<Message> messageResponseHandler = new MessageBodyHandler(null);
    private static final String TAG = MessageSerializer.class.getName();

    public static class MessageBodyHandler implements HttpCore.BodyHandler<Message> {
        private ChannelOptions opts;

        public MessageBodyHandler(ChannelOptions channelOptions) {
            this.opts = channelOptions;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ably.lib.http.HttpCore.BodyHandler
        public Message[] handleResponseBody(String str, byte[] bArr) throws AblyException {
            try {
                Message[] messagesFromJson = HttpConstants.ContentTypes.JSON.equals(str) ? MessageSerializer.readMessagesFromJson(bArr) : "application/x-msgpack".equals(str) ? MessageSerializer.readMsgpack(bArr) : null;
                if (messagesFromJson != null) {
                    for (Message message : messagesFromJson) {
                        try {
                            message.decode(this.opts);
                        } catch (MessageDecodeException e14) {
                            Log.m104746e(MessageSerializer.TAG, e14.errorInfo.message);
                        }
                    }
                }
                return messagesFromJson;
            } catch (MessageDecodeException e15) {
                throw AblyException.fromThrowable(e15);
            }
        }
    }

    public static HttpCore.RequestBody asJSONRequest(Message.Batch[] batchArr) {
        return new HttpUtils.JsonRequestBody(Serialisation.gson.m53917x(batchArr));
    }

    public static HttpCore.RequestBody asJsonRequest(Message message) throws AblyException {
        return asJsonRequest(new Message[]{message});
    }

    public static HttpCore.RequestBody asMsgpackRequest(Message message) throws AblyException {
        return asMsgpackRequest(new Message[]{message});
    }

    public static HttpCore.BodyHandler<Message> getMessageResponseHandler(ChannelOptions channelOptions) {
        return channelOptions == null ? messageResponseHandler : new MessageBodyHandler(channelOptions);
    }

    public static Message[] readMessagesFromJson(byte[] bArr) throws MessageDecodeException {
        return (Message[]) Serialisation.gson.m53906l(new String(bArr), Message[].class);
    }

    public static Message[] readMsgpack(byte[] bArr) throws AblyException {
        try {
            return readMsgpackArray(Serialisation.msgpackUnpackerConfig.newUnpacker(bArr));
        } catch (IOException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public static Message[] readMsgpackArray(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackArrayHeader = messageUnpacker.unpackArrayHeader();
        Message[] messageArr = new Message[iUnpackArrayHeader];
        for (int i14 = 0; i14 < iUnpackArrayHeader; i14++) {
            messageArr[i14] = Message.fromMsgpack(messageUnpacker);
        }
        return messageArr;
    }

    public static Map<String, String> readStringMap(MessageUnpacker messageUnpacker) throws IOException {
        HashMap map = new HashMap();
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strUnpackString = messageUnpacker.unpackString();
            if (messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                messageUnpacker.unpackNil();
            } else {
                map.put(strUnpackString, messageUnpacker.unpackString());
            }
        }
        return map;
    }

    public static void write(Map<String, String> map, MessagePacker messagePacker) throws IOException {
        messagePacker.packMapHeader(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            messagePacker.packString(entry.getKey());
            messagePacker.packString(entry.getValue());
        }
    }

    public static byte[] writeMsgpackArray(Message[] messageArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            MessagePacker messagePackerNewPacker = Serialisation.msgpackPackerConfig.newPacker(byteArrayOutputStream);
            writeMsgpackArray(messageArr, messagePackerNewPacker);
            messagePackerNewPacker.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    public static HttpCore.RequestBody asJsonRequest(Message[] messageArr) {
        return new HttpUtils.JsonRequestBody(Serialisation.gson.m53917x(messageArr));
    }

    public static HttpCore.RequestBody asMsgpackRequest(Message[] messageArr) {
        return new HttpUtils.ByteArrayRequestBody(writeMsgpackArray(messageArr), "application/x-msgpack");
    }

    public static HttpCore.RequestBody asMsgpackRequest(Message.Batch[] batchArr) {
        return new HttpUtils.ByteArrayRequestBody(writeMsgpackArray(batchArr), "application/x-msgpack");
    }

    public static void writeMsgpackArray(Message[] messageArr, MessagePacker messagePacker) {
        try {
            messagePacker.packArrayHeader(messageArr.length);
            for (Message message : messageArr) {
                message.writeMsgpack(messagePacker);
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] writeMsgpackArray(Message.Batch[] batchArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            MessagePacker messagePackerNewPacker = Serialisation.msgpackPackerConfig.newPacker(byteArrayOutputStream);
            writeMsgpackArray(batchArr, messagePackerNewPacker);
            messagePackerNewPacker.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    public static void writeMsgpackArray(Message.Batch[] batchArr, MessagePacker messagePacker) throws IOException {
        try {
            messagePacker.packArrayHeader(batchArr.length);
            for (Message.Batch batch : batchArr) {
                batch.writeMsgpack(messagePacker);
            }
        } catch (IOException unused) {
        }
    }
}
