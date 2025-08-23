package tm3;

import an3.C1435j;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69385a;
import zm3.C88040r;
import zm3.C88041s;
import zm3.C88047y;

/* compiled from: ChaCha20Poly1305KeyManager.java */
/* renamed from: tm3.h */
/* loaded from: classes10.dex */
public class C73769h extends AbstractC69392h<C88040r> {

    /* compiled from: ChaCha20Poly1305KeyManager.java */
    /* renamed from: tm3.h$a */
    public class a extends AbstractC69392h.b<InterfaceC69385a, C88040r> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69385a mo216701a(C88040r c88040r) throws GeneralSecurityException {
            return new C1435j(c88040r.m277048F().m52683B());
        }
    }

    public C73769h() {
        super(C88040r.class, new a(InterfaceC69385a.class));
    }

    /* renamed from: l */
    public static void m232556l(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C73769h(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88041s, C88040r> mo216692e() {
        return new b(C88041s.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: j */
    public int m232557j() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C88040r mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88040r.m277045I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88040r c88040r) throws GeneralSecurityException {
        C1448w.m4593c(c88040r.m277049G(), m232557j());
        if (c88040r.m277048F().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    /* compiled from: ChaCha20Poly1305KeyManager.java */
    /* renamed from: tm3.h$b */
    public class b extends AbstractC69392h.a<C88041s, C88040r> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88040r mo216697a(C88041s c88041s) throws GeneralSecurityException {
            return C88040r.m277044H().m277051p(C73769h.this.m232557j()).m277050o(AbstractC19241i.m52678m(C1446u.m4587c(32))).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88041s mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88041s.m277053D(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88041s c88041s) throws GeneralSecurityException {
        }
    }
}
