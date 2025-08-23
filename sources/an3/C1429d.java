package an3;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import sm3.InterfaceC69388d;

/* compiled from: AesSiv.java */
/* renamed from: an3.d */
/* loaded from: classes10.dex */
public final class C1429d implements InterfaceC69388d {

    /* renamed from: c */
    public static final Collection<Integer> f7078c = Arrays.asList(64);

    /* renamed from: d */
    public static final byte[] f7079d = new byte[16];

    /* renamed from: e */
    public static final byte[] f7080e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a */
    public final C1443r f7081a;

    /* renamed from: b */
    public final byte[] f7082b;

    public C1429d(byte[] bArr) throws GeneralSecurityException {
        if (f7078c.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f7082b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f7081a = new C1443r(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // sm3.InterfaceC69388d
    /* renamed from: a */
    public byte[] mo4523a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipherM4560a = C1438m.f7110f.m4560a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipherM4560a.init(2, new SecretKeySpec(this.f7082b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipherM4560a.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && C1447v.m4590b()) {
            bArrDoFinal = new byte[0];
        }
        if (C1432g.m4538b(bArrCopyOfRange, m4525c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    @Override // sm3.InterfaceC69388d
    /* renamed from: b */
    public byte[] mo4524b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherM4560a = C1438m.f7110f.m4560a("AES/CTR/NoPadding");
        byte[] bArrM4525c = m4525c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM4525c.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipherM4560a.init(1, new SecretKeySpec(this.f7082b, "AES"), new IvParameterSpec(bArr3));
        return C1432g.m4537a(bArrM4525c, cipherM4560a.doFinal(bArr));
    }

    /* renamed from: c */
    public final byte[] m4525c(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.f7081a.mo4578a(f7080e, 16);
        }
        byte[] bArrMo4578a = this.f7081a.mo4578a(f7079d, 16);
        for (int i14 = 0; i14 < bArr.length - 1; i14++) {
            byte[] bArr2 = bArr[i14];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo4578a = C1432g.m4541e(C1430e.m4527b(bArrMo4578a), this.f7081a.mo4578a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f7081a.mo4578a(bArr3.length >= 16 ? C1432g.m4542f(bArr3, bArrMo4578a) : C1432g.m4541e(C1430e.m4526a(bArr3), C1430e.m4527b(bArrMo4578a)), 16);
    }
}
