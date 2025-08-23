package an3;

import java.security.InvalidKeyException;
import java.util.Arrays;

/* compiled from: XChaCha20.java */
/* renamed from: an3.x */
/* loaded from: classes10.dex */
public class C1449x extends AbstractC1434i {
    public C1449x(byte[] bArr, int i14) throws InvalidKeyException {
        super(bArr, i14);
    }

    /* renamed from: l */
    public static int[] m4594l(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        AbstractC1434i.m4547i(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        AbstractC1434i.m4548j(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    @Override // an3.AbstractC1434i
    /* renamed from: b */
    public int[] mo4543b(int[] iArr, int i14) {
        if (iArr.length != mo4544e() / 4) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        AbstractC1434i.m4547i(iArr2, m4594l(this.f7101a, iArr));
        iArr2[12] = i14;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // an3.AbstractC1434i
    /* renamed from: e */
    public int mo4544e() {
        return 24;
    }
}
