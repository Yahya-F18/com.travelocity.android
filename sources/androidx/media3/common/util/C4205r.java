package androidx.media3.common.util;

import java.util.NoSuchElementException;

/* compiled from: LongArrayQueue.java */
/* renamed from: androidx.media3.common.util.r */
/* loaded from: classes.dex */
public final class C4205r {

    /* renamed from: a */
    public int f23061a;

    /* renamed from: b */
    public int f23062b;

    /* renamed from: c */
    public int f23063c;

    /* renamed from: d */
    public long[] f23064d;

    /* renamed from: e */
    public int f23065e;

    public C4205r() {
        this(16);
    }

    /* renamed from: a */
    public long m19351a() {
        if (this.f23063c != 0) {
            return this.f23064d[this.f23061a];
        }
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    public boolean m19352b() {
        return this.f23063c == 0;
    }

    /* renamed from: c */
    public long m19353c() {
        int i14 = this.f23063c;
        if (i14 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f23064d;
        int i15 = this.f23061a;
        long j14 = jArr[i15];
        this.f23061a = this.f23065e & (i15 + 1);
        this.f23063c = i14 - 1;
        return j14;
    }

    public C4205r(int i14) {
        C4176a.m19070a(i14 >= 0 && i14 <= 1073741824);
        i14 = i14 == 0 ? 1 : i14;
        i14 = Integer.bitCount(i14) != 1 ? Integer.highestOneBit(i14 - 1) << 1 : i14;
        this.f23061a = 0;
        this.f23062b = -1;
        this.f23063c = 0;
        long[] jArr = new long[i14];
        this.f23064d = jArr;
        this.f23065e = jArr.length - 1;
    }
}
