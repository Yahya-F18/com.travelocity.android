package sm3;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Iterator;
import zm3.C88012a0;
import zm3.C88016c0;
import zm3.C88047y;
import zm3.EnumC88028i0;
import zm3.EnumC88048z;

/* compiled from: KeysetManager.java */
/* renamed from: sm3.j */
/* loaded from: classes10.dex */
public final class C69394j {

    /* renamed from: a */
    public final C88016c0.b f278122a;

    public C69394j(C88016c0.b bVar) {
        this.f278122a = bVar;
    }

    /* renamed from: g */
    public static int m216714g() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i14 = 0;
        while (i14 == 0) {
            secureRandom.nextBytes(bArr);
            i14 = ((bArr[0] & Byte.MAX_VALUE) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i14;
    }

    /* renamed from: i */
    public static C69394j m216715i() {
        return new C69394j(C88016c0.m276820L());
    }

    /* renamed from: j */
    public static C69394j m216716j(C69393i c69393i) {
        return new C69394j(c69393i.m216709f().toBuilder());
    }

    /* renamed from: a */
    public synchronized C69394j m216717a(C69391g c69391g) throws GeneralSecurityException {
        m216718b(c69391g.m216687b(), false);
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public synchronized int m216718b(C88012a0 c88012a0, boolean z14) throws GeneralSecurityException {
        C88016c0.c cVarM216721e;
        try {
            cVarM216721e = m216721e(c88012a0);
            this.f278122a.m276829o(cVarM216721e);
            if (z14) {
                this.f278122a.m276833t(cVarM216721e.m276842I());
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return cVarM216721e.m276842I();
    }

    /* renamed from: c */
    public synchronized C69393i m216719c() throws GeneralSecurityException {
        return C69393i.m216707e(this.f278122a.build());
    }

    /* renamed from: d */
    public final synchronized boolean m216720d(int i14) {
        Iterator<C88016c0.c> it = this.f278122a.m276832r().iterator();
        while (it.hasNext()) {
            if (it.next().m276842I() == i14) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final synchronized C88016c0.c m216721e(C88012a0 c88012a0) throws GeneralSecurityException {
        C88047y c88047yM216760p;
        int iM216722f;
        EnumC88028i0 enumC88028i0M276802H;
        try {
            c88047yM216760p = C69402r.m216760p(c88012a0);
            iM216722f = m216722f();
            enumC88028i0M276802H = c88012a0.m276802H();
            if (enumC88028i0M276802H == EnumC88028i0.UNKNOWN_PREFIX) {
                enumC88028i0M276802H = EnumC88028i0.TINK;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return C88016c0.c.m276839M().m276849o(c88047yM216760p).m276850p(iM216722f).m276852r(EnumC88048z.ENABLED).m276851q(enumC88028i0M276802H).build();
    }

    /* renamed from: f */
    public final synchronized int m216722f() {
        int iM216714g;
        iM216714g = m216714g();
        while (m216720d(iM216714g)) {
            iM216714g = m216714g();
        }
        return iM216714g;
    }

    /* renamed from: h */
    public synchronized C69394j m216723h(int i14) throws GeneralSecurityException {
        for (int i15 = 0; i15 < this.f278122a.m276831q(); i15++) {
            C88016c0.c cVarM276830p = this.f278122a.m276830p(i15);
            if (cVarM276830p.m276842I() == i14) {
                if (!cVarM276830p.m276844K().equals(EnumC88048z.ENABLED)) {
                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i14);
                }
                this.f278122a.m276833t(i14);
            }
        }
        throw new GeneralSecurityException("key not found: " + i14);
        return this;
    }
}
