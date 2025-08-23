package tm3;

import an3.C1446u;
import an3.C1448w;
import an3.C1450y;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88032k0;
import zm3.C88034l0;
import zm3.C88047y;

/* compiled from: XChaCha20Poly1305KeyManager.java */
/* renamed from: tm3.l */
/* loaded from: classes10.dex */
public class C73773l extends AbstractC69392h<C88032k0> {

    /* compiled from: XChaCha20Poly1305KeyManager.java */
    /* renamed from: tm3.l$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88032k0> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88032k0 c88032k0) throws GeneralSecurityException {
            return new C1450y(c88032k0.m276985F().m52683B());
        }
    }

    public C73773l() {
        super(C88032k0.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232581l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73773l(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88034l0, C88032k0> mo216692e() {
        return new b(C88034l0.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: j */
    public int m232582j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88032k0 mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88032k0.m276982I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88032k0 c88032k0) throws GeneralSecurityException {
        C1448w.m4593c(c88032k0.m276986G(), m232582j());
        if (c88032k0.m276985F().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* compiled from: XChaCha20Poly1305KeyManager.java */
    /* renamed from: tm3.l$b */
    public class b extends AbstractC69392h.a<C88034l0, C88032k0> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88032k0 mo216697a(C88034l0 c88034l0) throws GeneralSecurityException {
            return C88032k0.m276981H().m276988p(C73773l.this.m232582j()).m276987o(AbstractC19241i.m52678m(C1446u.m4587c(32))).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88034l0 mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88034l0.m277001D(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88034l0 c88034l0) throws GeneralSecurityException {
        }
    }
}
