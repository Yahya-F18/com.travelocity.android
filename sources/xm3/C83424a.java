package xm3;

import an3.C1443r;
import an3.C1445t;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69399o;
import zm3.C88011a;
import zm3.C88013b;
import zm3.C88015c;
import zm3.C88047y;

/* compiled from: AesCmacKeyManager.java */
/* renamed from: xm3.a */
/* loaded from: classes10.dex */
public final class C83424a extends AbstractC69392h<C88011a> {

    /* compiled from: AesCmacKeyManager.java */
    /* renamed from: xm3.a$a */
    public class a extends AbstractC69392h.b<InterfaceC69399o, C88011a> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69399o mo216701a(C88011a c88011a) throws GeneralSecurityException {
            return new C1445t(new C1443r(c88011a.m276785G().m52683B()), c88011a.m276786H().m276816E());
        }
    }

    /* compiled from: AesCmacKeyManager.java */
    /* renamed from: xm3.a$b */
    public class b extends AbstractC69392h.a<C88013b, C88011a> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88011a mo216697a(C88013b c88013b) throws GeneralSecurityException {
            return C88011a.m276783J().m276793q(0).m276791o(AbstractC19241i.m52678m(C1446u.m4587c(c88013b.m276811D()))).m276792p(c88013b.m276812E()).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88013b mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88013b.m276810F(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88013b c88013b) throws GeneralSecurityException {
            C83424a.m262957p(c88013b.m276812E());
            C83424a.m262958q(c88013b.m276811D());
        }
    }

    public C83424a() {
        super(C88011a.class, new a(InterfaceC69399o.class));
    }

    /* renamed from: n */
    public static void m262956n(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C83424a(), z14);
    }

    /* renamed from: p */
    public static void m262957p(C88015c c88015c) throws GeneralSecurityException {
        if (c88015c.m276816E() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c88015c.m276816E() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* renamed from: q */
    public static void m262958q(int i14) throws GeneralSecurityException {
        if (i14 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88013b, C88011a> mo216692e() {
        return new b(C88013b.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: l */
    public int m262959l() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public C88011a mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88011a.m276784K(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88011a c88011a) throws GeneralSecurityException {
        C1448w.m4593c(c88011a.m276787I(), m262959l());
        m262958q(c88011a.m276785G().size());
        m262957p(c88011a.m276786H());
    }
}
