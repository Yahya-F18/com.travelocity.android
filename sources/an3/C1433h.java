package an3;

import java.security.InvalidKeyException;

/* compiled from: ChaCha20.java */
/* renamed from: an3.h */
/* loaded from: classes10.dex */
public class C1433h extends AbstractC1434i {
    public C1433h(byte[] bArr, int i14) throws InvalidKeyException {
        super(bArr, i14);
    }

    @Override // an3.AbstractC1434i
    /* renamed from: b */
    public int[] mo4543b(int[] iArr, int i14) {
        if (iArr.length != mo4544e() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        AbstractC1434i.m4547i(iArr2, this.f7101a);
        iArr2[12] = i14;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // an3.AbstractC1434i
    /* renamed from: e */
    public int mo4544e() {
        return 12;
    }
}
