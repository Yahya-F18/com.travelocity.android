package sm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import zm3.C88047y;

/* compiled from: KeyManagerImpl.java */
/* renamed from: sm3.f */
/* loaded from: classes10.dex */
public class C69390f<PrimitiveT, KeyProtoT extends InterfaceC19266q0> implements InterfaceC69389e<PrimitiveT> {

    /* renamed from: a */
    public final AbstractC69392h<KeyProtoT> f278105a;

    /* renamed from: b */
    public final Class<PrimitiveT> f278106b;

    /* compiled from: KeyManagerImpl.java */
    /* renamed from: sm3.f$a */
    public static class a<KeyFormatProtoT extends InterfaceC19266q0, KeyProtoT extends InterfaceC19266q0> {

        /* renamed from: a */
        public final AbstractC69392h.a<KeyFormatProtoT, KeyProtoT> f278107a;

        public a(AbstractC69392h.a<KeyFormatProtoT, KeyProtoT> aVar) {
            this.f278107a = aVar;
        }

        /* renamed from: a */
        public KeyProtoT m216683a(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException, GeneralSecurityException {
            return (KeyProtoT) m216684b(this.f278107a.mo216699c(abstractC19241i));
        }

        /* renamed from: b */
        public final KeyProtoT m216684b(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException {
            this.f278107a.mo216700d(keyformatprotot);
            return this.f278107a.mo216697a(keyformatprotot);
        }
    }

    public C69390f(AbstractC69392h<KeyProtoT> abstractC69392h, Class<PrimitiveT> cls) {
        if (!abstractC69392h.m216695h().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", abstractC69392h.toString(), cls.getName()));
        }
        this.f278105a = abstractC69392h;
        this.f278106b = cls;
    }

    @Override // sm3.InterfaceC69389e
    /* renamed from: a */
    public final boolean mo216676a(String str) {
        return str.equals(m216680e());
    }

    @Override // sm3.InterfaceC69389e
    /* renamed from: b */
    public final C88047y mo216677b(AbstractC19241i abstractC19241i) throws GeneralSecurityException {
        try {
            return C88047y.m277096K().m277104p(m216680e()).m277105q(m216681f().m216683a(abstractC19241i).toByteString()).m277103o(this.f278105a.mo216693f()).build();
        } catch (InvalidProtocolBufferException e14) {
            throw new GeneralSecurityException("Unexpected proto", e14);
        }
    }

    @Override // sm3.InterfaceC69389e
    /* renamed from: c */
    public final PrimitiveT mo216678c(AbstractC19241i abstractC19241i) throws GeneralSecurityException {
        try {
            return m216682g(this.f278105a.mo216694g(abstractC19241i));
        } catch (InvalidProtocolBufferException e14) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f278105a.m216689b().getName(), e14);
        }
    }

    @Override // sm3.InterfaceC69389e
    /* renamed from: d */
    public final InterfaceC19266q0 mo216679d(AbstractC19241i abstractC19241i) throws GeneralSecurityException {
        try {
            return m216681f().m216683a(abstractC19241i);
        } catch (InvalidProtocolBufferException e14) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.f278105a.mo216692e().m216698b().getName(), e14);
        }
    }

    /* renamed from: e */
    public final String m216680e() {
        return this.f278105a.mo216690c();
    }

    /* renamed from: f */
    public final a<?, KeyProtoT> m216681f() {
        return new a<>(this.f278105a.mo216692e());
    }

    /* renamed from: g */
    public final PrimitiveT m216682g(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f278106b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f278105a.mo216696i(keyprotot);
        return (PrimitiveT) this.f278105a.m216691d(keyprotot, this.f278106b);
    }
}
