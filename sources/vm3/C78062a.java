package vm3;

import an3.C1429d;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import sm3.AbstractC69392h;
import sm3.C69391g;
import sm3.C69402r;
import sm3.InterfaceC69388d;
import zm3.C88038p;
import zm3.C88039q;
import zm3.C88047y;

/* compiled from: AesSivKeyManager.java */
/* renamed from: vm3.a */
/* loaded from: classes10.dex */
public final class C78062a extends AbstractC69392h<C88038p> {

    /* compiled from: AesSivKeyManager.java */
    /* renamed from: vm3.a$a */
    public class a extends AbstractC69392h.b<InterfaceC69388d, C88038p> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69388d mo216701a(C88038p c88038p) throws GeneralSecurityException {
            return new C1429d(c88038p.m277030F().m52683B());
        }
    }

    /* compiled from: AesSivKeyManager.java */
    /* renamed from: vm3.a$b */
    public class b extends AbstractC69392h.a<C88039q, C88038p> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88038p mo216697a(C88039q c88039q) throws GeneralSecurityException {
            return C88038p.m277026H().m277032o(AbstractC19241i.m52678m(C1446u.m4587c(c88039q.m277039E()))).m277033p(C78062a.this.m245278l()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88039q mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88039q.m277037G(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88039q c88039q) throws GeneralSecurityException {
            if (c88039q.m277039E() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + c88039q.m277039E() + ". Valid keys must have 64 bytes.");
        }
    }

    public C78062a() {
        super(C88038p.class, new a(InterfaceC69388d.class));
    }

    /* renamed from: j */
    public static final C69391g m245275j() {
        return m245276k(64, C69391g.b.TINK);
    }

    /* renamed from: k */
    private static C69391g m245276k(int i14, C69391g.b bVar) {
        return C69391g.m216685a(new C78062a().mo216690c(), C88039q.m277036F().m277040o(i14).build().toByteArray(), bVar);
    }

    /* renamed from: n */
    public static void m245277n(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C78062a(), z14);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88039q, C88038p> mo216692e() {
        return new b(C88039q.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: l */
    public int m245278l() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C88038p mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88038p.m277027I(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88038p c88038p) throws GeneralSecurityException {
        C1448w.m4593c(c88038p.m277031G(), m245278l());
        if (c88038p.m277030F().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + c88038p.m277030F().size() + ". Valid keys must have 64 bytes.");
    }
}
