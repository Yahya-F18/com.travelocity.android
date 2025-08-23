package an3;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import ym3.InterfaceC85763a;

/* compiled from: PrfAesCmac.java */
/* renamed from: an3.r */
/* loaded from: classes10.dex */
public final class C1443r implements InterfaceC85763a {

    /* renamed from: a */
    public final SecretKey f7120a;

    /* renamed from: b */
    public byte[] f7121b;

    /* renamed from: c */
    public byte[] f7122c;

    public C1443r(byte[] bArr) throws GeneralSecurityException {
        C1448w.m4591a(bArr.length);
        this.f7120a = new SecretKeySpec(bArr, "AES");
        m4579b();
    }

    /* renamed from: c */
    public static Cipher m4577c() throws GeneralSecurityException {
        return C1438m.f7110f.m4560a("AES/ECB/NoPadding");
    }

    @Override // ym3.InterfaceC85763a
    /* renamed from: a */
    public byte[] mo4578a(byte[] bArr, int i14) throws GeneralSecurityException {
        if (i14 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM4577c = m4577c();
        cipherM4577c.init(1, this.f7120a);
        int iMax = Math.max(1, (int) Math.ceil(bArr.length / 16.0d));
        byte[] bArrM4540d = iMax * 16 == bArr.length ? C1432g.m4540d(bArr, (iMax - 1) * 16, this.f7121b, 0, 16) : C1432g.m4541e(C1430e.m4526a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f7122c);
        byte[] bArrDoFinal = new byte[16];
        for (int i15 = 0; i15 < iMax - 1; i15++) {
            bArrDoFinal = cipherM4577c.doFinal(C1432g.m4540d(bArrDoFinal, 0, bArr, i15 * 16, 16));
        }
        return Arrays.copyOf(cipherM4577c.doFinal(C1432g.m4541e(bArrM4540d, bArrDoFinal)), i14);
    }

    /* renamed from: b */
    public final void m4579b() throws GeneralSecurityException {
        Cipher cipherM4577c = m4577c();
        cipherM4577c.init(1, this.f7120a);
        byte[] bArrM4527b = C1430e.m4527b(cipherM4577c.doFinal(new byte[16]));
        this.f7121b = bArrM4527b;
        this.f7122c = C1430e.m4527b(bArrM4527b);
    }
}
