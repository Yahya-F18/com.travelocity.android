package um3;

import an3.C1438m;
import an3.C1446u;
import an3.C1447v;
import an3.C1448w;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sm3.InterfaceC69385a;

/* compiled from: AesGcmSiv.java */
/* renamed from: um3.a */
/* loaded from: classes10.dex */
public final class C76079a implements InterfaceC69385a {

    /* renamed from: b */
    public static final ThreadLocal<Cipher> f308452b = new a();

    /* renamed from: a */
    public final SecretKey f308453a;

    /* compiled from: AesGcmSiv.java */
    /* renamed from: um3.a$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C1438m.f7110f.m4560a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    public C76079a(byte[] bArr) throws GeneralSecurityException {
        C1448w.m4591a(bArr.length);
        this.f308453a = new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: c */
    public static AlgorithmParameterSpec m238190c(byte[] bArr) throws GeneralSecurityException {
        return m238191d(bArr, 0, bArr.length);
    }

    /* renamed from: d */
    public static AlgorithmParameterSpec m238191d(byte[] bArr, int i14, int i15) throws GeneralSecurityException, ClassNotFoundException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, i14, i15);
        } catch (ClassNotFoundException unused) {
            if (C1447v.m4590b()) {
                return new IvParameterSpec(bArr, i14, i15);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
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
        AlgorithmParameterSpec algorithmParameterSpecM238190c = m238190c(bArrM4587c);
        ThreadLocal<Cipher> threadLocal = f308452b;
        threadLocal.get().init(1, this.f308453a, algorithmParameterSpecM238190c);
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
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException, ClassNotFoundException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM238191d = m238191d(bArr, 0, 12);
        ThreadLocal<Cipher> threadLocal = f308452b;
        threadLocal.get().init(2, this.f308453a, algorithmParameterSpecM238191d);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        return threadLocal.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
