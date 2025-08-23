package com.google.protobuf;

import com.google.protobuf.InterfaceC19513s0;
import java.io.InputStream;

/* compiled from: AbstractParser.java */
/* renamed from: com.google.protobuf.b */
/* loaded from: classes11.dex */
public abstract class AbstractC19461b<MessageType extends InterfaceC19513s0> implements InterfaceC19463b1<MessageType> {

    /* renamed from: a */
    public static final C19500o f64347a = C19500o.m54684b();

    /* renamed from: e */
    public final MessageType m54164e(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m54165f(messagetype).m54147a().m54146l(messagetype);
    }

    /* renamed from: f */
    public final UninitializedMessageException m54165f(MessageType messagetype) {
        return messagetype instanceof AbstractC19458a ? ((AbstractC19458a) messagetype).newUninitializedMessageException() : new UninitializedMessageException(messagetype);
    }

    @Override // com.google.protobuf.InterfaceC19463b1
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType mo54161a(AbstractC19479h abstractC19479h, C19500o c19500o) throws InvalidProtocolBufferException {
        return (MessageType) m54164e(m54169j(abstractC19479h, c19500o));
    }

    @Override // com.google.protobuf.InterfaceC19463b1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType mo54162b(InputStream inputStream) throws InvalidProtocolBufferException {
        return (MessageType) mo54163c(inputStream, f64347a);
    }

    @Override // com.google.protobuf.InterfaceC19463b1
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType mo54163c(InputStream inputStream, C19500o c19500o) throws InvalidProtocolBufferException {
        return (MessageType) m54164e(m54170k(inputStream, c19500o));
    }

    /* renamed from: j */
    public MessageType m54169j(AbstractC19479h abstractC19479h, C19500o c19500o) throws InvalidProtocolBufferException {
        AbstractC19482i abstractC19482iMo54150G = abstractC19479h.mo54150G();
        MessageType messagetypeMo54173d = mo54173d(abstractC19482iMo54150G, c19500o);
        try {
            abstractC19482iMo54150G.mo54367a(0);
            return messagetypeMo54173d;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m54146l(messagetypeMo54173d);
        }
    }

    /* renamed from: k */
    public MessageType m54170k(InputStream inputStream, C19500o c19500o) throws InvalidProtocolBufferException {
        AbstractC19482i abstractC19482iM54347g = AbstractC19482i.m54347g(inputStream);
        MessageType messagetypeMo54173d = mo54173d(abstractC19482iM54347g, c19500o);
        try {
            abstractC19482iM54347g.mo54367a(0);
            return messagetypeMo54173d;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m54146l(messagetypeMo54173d);
        }
    }
}
