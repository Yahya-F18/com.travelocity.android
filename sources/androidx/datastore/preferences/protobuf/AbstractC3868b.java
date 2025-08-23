package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InterfaceC3911p0;

/* compiled from: AbstractParser.java */
/* renamed from: androidx.datastore.preferences.protobuf.b */
/* loaded from: classes.dex */
public abstract class AbstractC3868b<MessageType extends InterfaceC3911p0> implements InterfaceC3930x0<MessageType> {

    /* renamed from: a */
    public static final C3907o f21488a = C3907o.m17587b();

    /* renamed from: c */
    public final MessageType m17087c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw m17088d(messagetype).m17066a().m17065i(messagetype);
    }

    /* renamed from: d */
    public final UninitializedMessageException m17088d(MessageType messagetype) {
        return messagetype instanceof AbstractC3865a ? ((AbstractC3865a) messagetype).m17071g() : new UninitializedMessageException(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3930x0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType mo17086b(AbstractC3886h abstractC3886h, C3907o c3907o) throws InvalidProtocolBufferException {
        return (MessageType) m17087c(m17090f(abstractC3886h, c3907o));
    }

    /* renamed from: f */
    public MessageType m17090f(AbstractC3886h abstractC3886h, C3907o c3907o) throws InvalidProtocolBufferException {
        AbstractC3889i abstractC3889iMo17311v = abstractC3886h.mo17311v();
        MessageType messagetypeMo17857a = mo17857a(abstractC3889iMo17311v, c3907o);
        try {
            abstractC3889iMo17311v.mo17369a(0);
            return messagetypeMo17857a;
        } catch (InvalidProtocolBufferException e14) {
            throw e14.m17065i(messagetypeMo17857a);
        }
    }
}
