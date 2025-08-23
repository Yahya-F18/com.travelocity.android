package sm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import zm3.C88016c0;
import zm3.C88018d0;
import zm3.C88042t;

/* compiled from: KeysetHandle.java */
/* renamed from: sm3.i */
/* loaded from: classes10.dex */
public final class C69393i {

    /* renamed from: a */
    public final C88016c0 f278121a;

    public C69393i(C88016c0 c88016c0) {
        this.f278121a = c88016c0;
    }

    /* renamed from: a */
    public static void m216703a(C88042t c88042t) throws GeneralSecurityException {
        if (c88042t == null || c88042t.m277059F().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* renamed from: b */
    public static void m216704b(C88016c0 c88016c0) throws GeneralSecurityException {
        if (c88016c0 == null || c88016c0.m276825I() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* renamed from: c */
    public static C88016c0 m216705c(C88042t c88042t, InterfaceC69385a interfaceC69385a) throws GeneralSecurityException {
        try {
            C88016c0 c88016c0M276821M = C88016c0.m276821M(interfaceC69385a.mo4515b(c88042t.m277059F().m52683B(), new byte[0]), C19262p.m52943b());
            m216704b(c88016c0M276821M);
            return c88016c0M276821M;
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* renamed from: d */
    public static C88042t m216706d(C88016c0 c88016c0, InterfaceC69385a interfaceC69385a) throws GeneralSecurityException {
        byte[] bArrMo4514a = interfaceC69385a.mo4514a(c88016c0.toByteArray(), new byte[0]);
        try {
            if (C88016c0.m276821M(interfaceC69385a.mo4515b(bArrMo4514a, new byte[0]), C19262p.m52943b()).equals(c88016c0)) {
                return C88042t.m277057G().m277062o(AbstractC19241i.m52678m(bArrMo4514a)).m277063p(C69403s.m216770b(c88016c0)).build();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* renamed from: e */
    public static final C69393i m216707e(C88016c0 c88016c0) throws GeneralSecurityException {
        m216704b(c88016c0);
        return new C69393i(c88016c0);
    }

    /* renamed from: j */
    public static final C69393i m216708j(InterfaceC69395k interfaceC69395k, InterfaceC69385a interfaceC69385a) throws GeneralSecurityException, IOException {
        C88042t c88042tMo216724a = interfaceC69395k.mo216724a();
        m216703a(c88042tMo216724a);
        return new C69393i(m216705c(c88042tMo216724a, interfaceC69385a));
    }

    /* renamed from: f */
    public C88016c0 m216709f() {
        return this.f278121a;
    }

    /* renamed from: g */
    public C88018d0 m216710g() {
        return C69403s.m216770b(this.f278121a);
    }

    /* renamed from: h */
    public <P> P m216711h(Class<P> cls) throws GeneralSecurityException {
        Class<?> clsM216749e = C69402r.m216749e(cls);
        if (clsM216749e != null) {
            return (P) m216712i(cls, clsM216749e);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    /* renamed from: i */
    public final <B, P> P m216712i(Class<P> cls, Class<B> cls2) throws GeneralSecurityException {
        return (P) C69402r.m216764t(C69402r.m216755k(this, cls2), cls);
    }

    /* renamed from: k */
    public void m216713k(InterfaceC69396l interfaceC69396l, InterfaceC69385a interfaceC69385a) throws GeneralSecurityException, IOException {
        interfaceC69396l.mo216726b(m216706d(this.f278121a, interfaceC69385a));
    }

    public String toString() {
        return m216710g().toString();
    }
}
