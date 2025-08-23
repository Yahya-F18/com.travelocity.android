package tm3;

import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69398n;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88024g0;
import zm3.C88026h0;
import zm3.C88047y;

/* compiled from: KmsEnvelopeAeadKeyManager.java */
/* renamed from: tm3.k */
/* loaded from: classes10.dex */
public class C73772k extends AbstractC69392h<C88024g0> {

    /* compiled from: KmsEnvelopeAeadKeyManager.java */
    /* renamed from: tm3.k$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88024g0> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88024g0 c88024g0) throws GeneralSecurityException {
            String strM276951F = c88024g0.m276939F().m276951F();
            return new C73771j(c88024g0.m276939F().m276950E(), C69398n.m216729a(strM276951F).mo216728b(strM276951F));
        }
    }

    public C73772k() {
        super(C88024g0.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232573l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73772k(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88026h0, C88024g0> mo216692e() {
        return new b(C88026h0.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.REMOTE;
    }

    /* renamed from: j */
    public int m232574j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88024g0 mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88024g0.m276937I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88024g0 c88024g0) throws GeneralSecurityException {
        C1448w.m4593c(c88024g0.m276940G(), m232574j());
    }

    /* compiled from: KmsEnvelopeAeadKeyManager.java */
    /* renamed from: tm3.k$b */
    public class b extends AbstractC69392h.a<C88026h0, C88024g0> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88024g0 mo216697a(C88026h0 c88026h0) throws GeneralSecurityException {
            return C88024g0.m276936H().m276942o(c88026h0).m276943p(C73772k.this.m232574j()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88026h0 mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88026h0.m276949G(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88026h0 c88026h0) throws GeneralSecurityException {
        }
    }
}
