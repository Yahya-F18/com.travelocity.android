package an3;

import java.security.SecureRandom;

/* compiled from: Random.java */
/* renamed from: an3.u */
/* loaded from: classes10.dex */
public final class C1446u {

    /* renamed from: a */
    public static final ThreadLocal<SecureRandom> f7130a = new a();

    /* compiled from: Random.java */
    /* renamed from: an3.u$a */
    public class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return C1446u.m4586b();
        }
    }

    /* renamed from: b */
    public static SecureRandom m4586b() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    /* renamed from: c */
    public static byte[] m4587c(int i14) {
        byte[] bArr = new byte[i14];
        f7130a.get().nextBytes(bArr);
        return bArr;
    }
}
