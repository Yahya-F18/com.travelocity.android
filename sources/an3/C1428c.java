package an3;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sm3.InterfaceC69385a;

/* compiled from: AesGcmJce.java */
/* renamed from: an3.c */
/* loaded from: classes10.dex */
public final class C1428c implements InterfaceC69385a {

    /* renamed from: b */
    public static final ThreadLocal<Cipher> f7076b = new a();

    /* renamed from: a */
    public final SecretKey f7077a;

    /* compiled from: AesGcmJce.java */
    /* renamed from: an3.c$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C1438m.f7110f.m4560a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    public C1428c(byte[] bArr) throws GeneralSecurityException {
        C1448w.m4591a(bArr.length);
        this.f7077a = new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: c */
    private static AlgorithmParameterSpec m4520c(byte[] bArr) throws GeneralSecurityException {
        return m4521d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    private static AlgorithmParameterSpec m4521d(byte[] bArr, int i14, int i15) throws GeneralSecurityException {
        return (!C1447v.m4590b() || C1447v.m4589a() > 19) ? new GCMParameterSpec(128, bArr, i14, i15) : new IvParameterSpec(bArr, i14, i15);
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM4587c = C1446u.m4587c(12);
        System.arraycopy(bArrM4587c, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM4520c = m4520c(bArrM4587c);
        ThreadLocal<Cipher> threadLocal = f7076b;
        threadLocal.get().init(1, this.f7077a, algorithmParameterSpecM4520c);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM4521d = m4521d(bArr, 0, 12);
        ThreadLocal<Cipher> threadLocal = f7076b;
        threadLocal.get().init(2, this.f7077a, algorithmParameterSpecM4521d);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        return threadLocal.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
