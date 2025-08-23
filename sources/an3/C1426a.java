package an3;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: AesCtrJceCipher.java */
/* renamed from: an3.a */
/* loaded from: classes10.dex */
public final class C1426a implements InterfaceC1441p {

    /* renamed from: d */
    public static final ThreadLocal<Cipher> f7066d = new a();

    /* renamed from: a */
    public final SecretKeySpec f7067a;

    /* renamed from: b */
    public final int f7068b;

    /* renamed from: c */
    public final int f7069c;

    /* compiled from: AesCtrJceCipher.java */
    /* renamed from: an3.a$a */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return C1438m.f7110f.m4560a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    public C1426a(byte[] bArr, int i14) throws GeneralSecurityException {
        C1448w.m4591a(bArr.length);
        this.f7067a = new SecretKeySpec(bArr, "AES");
        int blockSize = f7066d.get().getBlockSize();
        this.f7069c = blockSize;
        if (i14 < 12 || i14 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f7068b = i14;
    }

    /* renamed from: a */
    public final void m4510a(byte[] bArr, int i14, int i15, byte[] bArr2, int i16, byte[] bArr3, boolean z14) throws GeneralSecurityException {
        Cipher cipher = f7066d.get();
        byte[] bArr4 = new byte[this.f7069c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f7068b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z14) {
            cipher.init(1, this.f7067a, ivParameterSpec);
        } else {
            cipher.init(2, this.f7067a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i14, i15, bArr2, i16) != i15) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // an3.InterfaceC1441p
    public byte[] decrypt(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i14 = this.f7068b;
        if (length < i14) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArr, 0, bArr2, 0, i14);
        int length2 = bArr.length;
        int i15 = this.f7068b;
        byte[] bArr3 = new byte[length2 - i15];
        m4510a(bArr, i15, bArr.length - i15, bArr3, 0, bArr2, false);
        return bArr3;
    }

    @Override // an3.InterfaceC1441p
    public byte[] encrypt(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i14 = this.f7068b;
        if (length > Integer.MAX_VALUE - i14) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f7068b));
        }
        byte[] bArr2 = new byte[bArr.length + i14];
        byte[] bArrM4587c = C1446u.m4587c(i14);
        System.arraycopy(bArrM4587c, 0, bArr2, 0, this.f7068b);
        m4510a(bArr, 0, bArr.length, bArr2, this.f7068b, bArrM4587c, true);
        return bArr2;
    }
}
