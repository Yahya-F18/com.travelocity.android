package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;

/* compiled from: AbstractParser.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.b */
/* loaded from: classes10.dex */
public abstract class AbstractC19220b<MessageType extends InterfaceC19266q0> implements InterfaceC19285y0<MessageType> {

    /* renamed from: a */
    public static final C19262p f63443a = C19262p.m52943b();

    /* renamed from: c */
    public final MessageType m52426c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m52427d(messagetype).m52402a().m52401i(messagetype);
    }

    /* renamed from: d */
    public final UninitializedMessageException m52427d(MessageType messagetype) {
        return messagetype instanceof AbstractC19217a ? ((AbstractC19217a) messagetype).m52406e() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo52425a(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (MessageType) m52426c(m52429f(abstractC19241i, c19262p));
    }

    /* renamed from: f */
    public MessageType m52429f(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        AbstractC19244j abstractC19244jMo52694v = abstractC19241i.mo52694v();
        MessageType messagetypeMo53220b = mo53220b(abstractC19244jMo52694v, c19262p);
        try {
            abstractC19244jMo52694v.mo52748a(0);
            return messagetypeMo53220b;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m52401i(messagetypeMo53220b);
        }
    }
}
