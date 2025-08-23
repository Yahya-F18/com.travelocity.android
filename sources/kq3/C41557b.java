package kq3;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: ByteMatrix.java */
/* renamed from: kq3.b */
/* loaded from: classes11.dex */
public final class C41557b {

    /* renamed from: a */
    public final byte[][] f165149a;

    /* renamed from: b */
    public final int f165150b;

    /* renamed from: c */
    public final int f165151c;

    public C41557b(int i14, int i15) {
        this.f165149a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i15, i14);
        this.f165150b = i14;
        this.f165151c = i15;
    }

    /* renamed from: a */
    public void m130964a(byte b14) {
        for (byte[] bArr : this.f165149a) {
            Arrays.fill(bArr, b14);
        }
    }

    /* renamed from: b */
    public byte m130965b(int i14, int i15) {
        return this.f165149a[i15][i14];
    }

    /* renamed from: c */
    public byte[][] m130966c() {
        return this.f165149a;
    }

    /* renamed from: d */
    public int m130967d() {
        return this.f165151c;
    }

    /* renamed from: e */
    public int m130968e() {
        return this.f165150b;
    }

    /* renamed from: f */
    public void m130969f(int i14, int i15, int i16) {
        this.f165149a[i15][i14] = (byte) i16;
    }

    /* renamed from: g */
    public void m130970g(int i14, int i15, boolean z14) {
        this.f165149a[i15][i14] = z14 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder((this.f165150b * 2 * this.f165151c) + 2);
        for (int i14 = 0; i14 < this.f165151c; i14++) {
            byte[] bArr = this.f165149a[i14];
            for (int i15 = 0; i15 < this.f165150b; i15++) {
                byte b14 = bArr[i15];
                if (b14 == 0) {
                    sb4.append(" 0");
                } else if (b14 != 1) {
                    sb4.append("  ");
                } else {
                    sb4.append(" 1");
                }
            }
            sb4.append('\n');
        }
        return sb4.toString();
    }
}
