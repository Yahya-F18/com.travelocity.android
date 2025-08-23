package hq3;

import java.lang.reflect.Array;

/* compiled from: BarcodeMatrix.java */
/* renamed from: hq3.a */
/* loaded from: classes11.dex */
public final class C32745a {

    /* renamed from: a */
    public final C32746b[] f123217a;

    /* renamed from: b */
    public int f123218b;

    /* renamed from: c */
    public final int f123219c;

    /* renamed from: d */
    public final int f123220d;

    public C32745a(int i14, int i15) {
        C32746b[] c32746bArr = new C32746b[i14];
        this.f123217a = c32746bArr;
        int length = c32746bArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.f123217a[i16] = new C32746b(((i15 + 4) * 17) + 1);
        }
        this.f123220d = i15 * 17;
        this.f123219c = i14;
        this.f123218b = -1;
    }

    /* renamed from: a */
    public C32746b m97134a() {
        return this.f123217a[this.f123218b];
    }

    /* renamed from: b */
    public byte[][] m97135b(int i14, int i15) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f123219c * i15, this.f123220d * i14);
        int i16 = this.f123219c * i15;
        for (int i17 = 0; i17 < i16; i17++) {
            bArr[(i16 - i17) - 1] = this.f123217a[i17 / i15].m97138b(i14);
        }
        return bArr;
    }

    /* renamed from: c */
    public void m97136c() {
        this.f123218b++;
    }
}
