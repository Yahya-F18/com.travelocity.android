package io.ably.lib.types;

import io.ably.lib.util.Serialisation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.msgpack.core.MessagePacker;

/* loaded from: classes11.dex */
public class ProtocolSerializer {
    public static ProtocolMessage fromJSON(String str) throws AblyException {
        return (ProtocolMessage) Serialisation.gson.m53906l(str, ProtocolMessage.class);
    }

    public static ProtocolMessage readMsgpack(byte[] bArr) throws AblyException {
        try {
            return ProtocolMessage.fromMsgpack(Serialisation.msgpackUnpackerConfig.newUnpacker(bArr));
        } catch (IOException e14) {
            throw AblyException.fromThrowable(e14);
        }
    }

    public static byte[] writeJSON(ProtocolMessage protocolMessage) throws AblyException {
        return Serialisation.gson.m53917x(protocolMessage).getBytes(Charset.forName("UTF-8"));
    }

    public static byte[] writeMsgpack(ProtocolMessage protocolMessage) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        MessagePacker messagePackerNewPacker = Serialisation.msgpackPackerConfig.newPacker(byteArrayOutputStream);
        try {
            protocolMessage.writeMsgpack(messagePackerNewPacker);
            messagePackerNewPacker.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }
}
