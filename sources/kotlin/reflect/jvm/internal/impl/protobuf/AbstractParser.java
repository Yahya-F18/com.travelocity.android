package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* loaded from: classes11.dex */
public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {

    /* renamed from: a */
    public static final ExtensionRegistryLite f162985a = ExtensionRegistryLite.m128102c();

    /* renamed from: e */
    public final MessageType m127942e(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m127943f(messagetype).m128198a().m128181i(messagetype);
    }

    /* renamed from: f */
    public final UninitializedMessageException m127943f(MessageType messagetype) {
        return messagetype instanceof AbstractMessageLite ? ((AbstractMessageLite) messagetype).m127936b() : new UninitializedMessageException(messagetype);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType mo127939a(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m127942e(m127947j(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType mo127940b(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m127942e(m127948k(inputStream, extensionRegistryLite));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType mo127941c(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MessageType) m127942e(m127949l(byteString, extensionRegistryLite));
    }

    /* renamed from: j */
    public MessageType m127947j(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        try {
            int i14 = inputStream.read();
            if (i14 == -1) {
                return null;
            }
            return (MessageType) m127948k(new AbstractMessageLite.Builder.C41254a(inputStream, CodedInputStream.m127978B(i14, inputStream)), extensionRegistryLite);
        } catch (IOException e14) {
            throw new InvalidProtocolBufferException(e14.getMessage());
        }
    }

    /* renamed from: k */
    public MessageType m127948k(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamM127981g = CodedInputStream.m127981g(inputStream);
        MessageType messagetypeMo126603d = mo126603d(codedInputStreamM127981g, extensionRegistryLite);
        try {
            codedInputStreamM127981g.m128002a(0);
            return messagetypeMo126603d;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m128181i(messagetypeMo126603d);
        }
    }

    /* renamed from: l */
    public MessageType m127949l(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo127969u = byteString.mo127969u();
        MessageType messagetypeMo126603d = mo126603d(codedInputStreamMo127969u, extensionRegistryLite);
        try {
            codedInputStreamMo127969u.m128002a(0);
            return messagetypeMo126603d;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m128181i(messagetypeMo126603d);
        }
    }
}
