package androidx.media3.common.util;

import java.util.Arrays;

/* compiled from: TimedValueQueue.java */
/* renamed from: androidx.media3.common.util.d0 */
/* loaded from: classes.dex */
public final class C4183d0<V> {

    /* renamed from: a */
    public long[] f22980a;

    /* renamed from: b */
    public V[] f22981b;

    /* renamed from: c */
    public int f22982c;

    /* renamed from: d */
    public int f22983d;

    public C4183d0() {
        this(10);
    }

    /* renamed from: f */
    public static <V> V[] m19111f(int i14) {
        return (V[]) new Object[i14];
    }

    /* renamed from: a */
    public synchronized void m19112a(long j14, V v14) {
        m19115d(j14);
        m19116e();
        m19113b(j14, v14);
    }

    /* renamed from: b */
    public final void m19113b(long j14, V v14) {
        int i14 = this.f22982c;
        int i15 = this.f22983d;
        V[] vArr = this.f22981b;
        int length = (i14 + i15) % vArr.length;
        this.f22980a[length] = j14;
        vArr[length] = v14;
        this.f22983d = i15 + 1;
    }

    /* renamed from: c */
    public synchronized void m19114c() {
        this.f22982c = 0;
        this.f22983d = 0;
        Arrays.fill(this.f22981b, (Object) null);
    }

    /* renamed from: d */
    public final void m19115d(long j14) {
        if (this.f22983d > 0) {
            if (j14 <= this.f22980a[((this.f22982c + r0) - 1) % this.f22981b.length]) {
                m19114c();
            }
        }
    }

    /* renamed from: e */
    public final void m19116e() {
        int length = this.f22981b.length;
        if (this.f22983d < length) {
            return;
        }
        int i14 = length * 2;
        long[] jArr = new long[i14];
        V[] vArr = (V[]) m19111f(i14);
        int i15 = this.f22982c;
        int i16 = length - i15;
        System.arraycopy(this.f22980a, i15, jArr, 0, i16);
        System.arraycopy(this.f22981b, this.f22982c, vArr, 0, i16);
        int i17 = this.f22982c;
        if (i17 > 0) {
            System.arraycopy(this.f22980a, 0, jArr, i16, i17);
            System.arraycopy(this.f22981b, 0, vArr, i16, this.f22982c);
        }
        this.f22980a = jArr;
        this.f22981b = vArr;
        this.f22982c = 0;
    }

    /* renamed from: g */
    public synchronized V m19117g(long j14) {
        return m19118h(j14, false);
    }

    /* renamed from: h */
    public final V m19118h(long j14, boolean z14) {
        V vM19121k = null;
        long j15 = Long.MAX_VALUE;
        while (this.f22983d > 0) {
            long j16 = j14 - this.f22980a[this.f22982c];
            if (j16 < 0 && (z14 || (-j16) >= j15)) {
                break;
            }
            vM19121k = m19121k();
            j15 = j16;
        }
        return vM19121k;
    }

    /* renamed from: i */
    public synchronized V m19119i() {
        return this.f22983d == 0 ? null : m19121k();
    }

    /* renamed from: j */
    public synchronized V m19120j(long j14) {
        return m19118h(j14, true);
    }

    /* renamed from: k */
    public final V m19121k() {
        C4176a.m19076g(this.f22983d > 0);
        V[] vArr = this.f22981b;
        int i14 = this.f22982c;
        V v14 = vArr[i14];
        vArr[i14] = null;
        this.f22982c = (i14 + 1) % vArr.length;
        this.f22983d--;
        return v14;
    }

    /* renamed from: l */
    public synchronized int m19122l() {
        return this.f22983d;
    }

    public C4183d0(int i14) {
        this.f22980a = new long[i14];
        this.f22981b = (V[]) m19111f(i14);
    }
}
