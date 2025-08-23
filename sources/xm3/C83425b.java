package xm3;

import an3.C1444s;
import an3.C1445t;
import an3.C1446u;
import an3.C1448w;
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;
import sm3.AbstractC69392h;
import sm3.C69402r;
import sm3.InterfaceC69399o;
import zm3.C88044v;
import zm3.C88045w;
import zm3.C88046x;
import zm3.C88047y;
import zm3.EnumC88043u;

/* compiled from: HmacKeyManager.java */
/* renamed from: xm3.b */
/* loaded from: classes10.dex */
public final class C83425b extends AbstractC69392h<C88044v> {

    /* compiled from: HmacKeyManager.java */
    /* renamed from: xm3.b$a */
    public class a extends AbstractC69392h.b<InterfaceC69399o, C88044v> {
        public a(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC69399o mo216701a(C88044v c88044v) throws GeneralSecurityException {
            EnumC88043u enumC88043uM277089E = c88044v.m277076I().m277089E();
            SecretKeySpec secretKeySpec = new SecretKeySpec(c88044v.m277075H().m52683B(), "HMAC");
            int iM277090F = c88044v.m277076I().m277090F();
            int i14 = c.f343954a[enumC88043uM277089E.ordinal()];
            if (i14 == 1) {
                return new C1445t(new C1444s("HMACSHA1", secretKeySpec), iM277090F);
            }
            if (i14 == 2) {
                return new C1445t(new C1444s("HMACSHA256", secretKeySpec), iM277090F);
            }
            if (i14 == 3) {
                return new C1445t(new C1444s("HMACSHA512", secretKeySpec), iM277090F);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* compiled from: HmacKeyManager.java */
    /* renamed from: xm3.b$b */
    public class b extends AbstractC69392h.a<C88045w, C88044v> {
        public b(Class cls) {
            super(cls);
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C88044v mo216697a(C88045w c88045w) throws GeneralSecurityException {
            return C88044v.m277071K().m277081q(C83425b.this.m262969k()).m277080p(c88045w.m277086F()).m277079o(AbstractC19241i.m52678m(C1446u.m4587c(c88045w.m277085E()))).build();
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public C88045w mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
            return C88045w.m277084G(abstractC19241i, C19262p.m52943b());
        }

        @Override // sm3.AbstractC69392h.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo216700d(C88045w c88045w) throws GeneralSecurityException {
            if (c88045w.m277085E() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            C83425b.m262968o(c88045w.m277086F());
        }
    }

    /* compiled from: HmacKeyManager.java */
    /* renamed from: xm3.b$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f343954a;

        static {
            int[] iArr = new int[EnumC88043u.values().length];
            f343954a = iArr;
            try {
                iArr[EnumC88043u.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f343954a[EnumC88043u.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f343954a[EnumC88043u.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C83425b() {
        super(C88044v.class, new a(InterfaceC69399o.class));
    }

    /* renamed from: m */
    public static void m262967m(boolean z14) throws GeneralSecurityException {
        C69402r.m216761q(new C83425b(), z14);
    }

    /* renamed from: o */
    public static void m262968o(C88046x c88046x) throws GeneralSecurityException {
        if (c88046x.m277090F() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i14 = c.f343954a[c88046x.m277089E().ordinal()];
        if (i14 == 1) {
            if (c88046x.m277090F() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i14 == 2) {
            if (c88046x.m277090F() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i14 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c88046x.m277090F() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: c */
    public String mo216690c() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: e */
    public AbstractC69392h.a<C88045w, C88044v> mo216692e() {
        return new b(C88045w.class);
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: f */
    public C88047y.c mo216693f() {
        return C88047y.c.SYMMETRIC;
    }

    /* renamed from: k */
    public int m262969k() {
        return 0;
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C88044v mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException {
        return C88044v.m277072L(abstractC19241i, C19262p.m52943b());
    }

    @Override // sm3.AbstractC69392h
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo216696i(C88044v c88044v) throws GeneralSecurityException {
        C1448w.m4593c(c88044v.m277077J(), m262969k());
        if (c88044v.m277075H().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        m262968o(c88044v.m277076I());
    }
}
