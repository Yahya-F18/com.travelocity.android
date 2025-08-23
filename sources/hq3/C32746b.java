package hq3;

/* compiled from: BarcodeRow.java */
/* renamed from: hq3.b */
/* loaded from: classes11.dex */
public final class C32746b {

    /* renamed from: a */
    public final byte[] f123221a;

    /* renamed from: b */
    public int f123222b = 0;

    public C32746b(int i14) {
        this.f123221a = new byte[i14];
    }

    /* renamed from: a */
    public void m97137a(boolean z14, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = this.f123222b;
            this.f123222b = i16 + 1;
            m97139c(i16, z14);
        }
    }

    /* renamed from: b */
    public byte[] m97138b(int i14) {
        int length = this.f123221a.length * i14;
        byte[] bArr = new byte[length];
        for (int i15 = 0; i15 < length; i15++) {
            bArr[i15] = this.f123221a[i15 / i14];
        }
        return bArr;
    }

    /* renamed from: c */
    public final void m97139c(int i14, boolean z14) {
        this.f123221a[i14] = z14 ? (byte) 1 : (byte) 0;
    }
}
