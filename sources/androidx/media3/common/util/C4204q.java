package androidx.media3.common.util;

import java.util.Arrays;

/* compiled from: LongArray.java */
/* renamed from: androidx.media3.common.util.q */
/* loaded from: classes.dex */
public final class C4204q {

    /* renamed from: a */
    public int f23059a;

    /* renamed from: b */
    public long[] f23060b;

    public C4204q() {
        this(32);
    }

    /* renamed from: a */
    public void m19348a(long j14) {
        int i14 = this.f23059a;
        long[] jArr = this.f23060b;
        if (i14 == jArr.length) {
            this.f23060b = Arrays.copyOf(jArr, i14 * 2);
        }
        long[] jArr2 = this.f23060b;
        int i15 = this.f23059a;
        this.f23059a = i15 + 1;
        jArr2[i15] = j14;
    }

    /* renamed from: b */
    public long m19349b(int i14) {
        if (i14 >= 0 && i14 < this.f23059a) {
            return this.f23060b[i14];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i14 + ", size is " + this.f23059a);
    }

    /* renamed from: c */
    public int m19350c() {
        return this.f23059a;
    }

    public C4204q(int i14) {
        this.f23060b = new long[i14];
    }
}
