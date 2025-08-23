package er3;

import java.util.Arrays;

/* compiled from: Settings.java */
/* renamed from: er3.n */
/* loaded from: classes11.dex */
public final class C25568n {

    /* renamed from: a */
    public int f92381a;

    /* renamed from: b */
    public int f92382b;

    /* renamed from: c */
    public int f92383c;

    /* renamed from: d */
    public final int[] f92384d = new int[10];

    /* renamed from: a */
    public void m76022a() {
        this.f92383c = 0;
        this.f92382b = 0;
        this.f92381a = 0;
        Arrays.fill(this.f92384d, 0);
    }

    /* renamed from: b */
    public int m76023b(int i14) {
        int i15 = m76029h(i14) ? 2 : 0;
        return m76032k(i14) ? i15 | 1 : i15;
    }

    /* renamed from: c */
    public int m76024c(int i14) {
        return this.f92384d[i14];
    }

    /* renamed from: d */
    public int m76025d() {
        if ((this.f92381a & 2) != 0) {
            return this.f92384d[1];
        }
        return -1;
    }

    /* renamed from: e */
    public int m76026e(int i14) {
        return (this.f92381a & 128) != 0 ? this.f92384d[7] : i14;
    }

    /* renamed from: f */
    public int m76027f(int i14) {
        return (this.f92381a & 16) != 0 ? this.f92384d[4] : i14;
    }

    /* renamed from: g */
    public int m76028g(int i14) {
        return (this.f92381a & 32) != 0 ? this.f92384d[5] : i14;
    }

    /* renamed from: h */
    public boolean m76029h(int i14) {
        return (this.f92383c & (1 << i14)) != 0;
    }

    /* renamed from: i */
    public boolean m76030i(int i14) {
        return (this.f92381a & (1 << i14)) != 0;
    }

    /* renamed from: j */
    public void m76031j(C25568n c25568n) {
        for (int i14 = 0; i14 < 10; i14++) {
            if (c25568n.m76030i(i14)) {
                m76033l(i14, c25568n.m76023b(i14), c25568n.m76024c(i14));
            }
        }
    }

    /* renamed from: k */
    public boolean m76032k(int i14) {
        return (this.f92382b & (1 << i14)) != 0;
    }

    /* renamed from: l */
    public C25568n m76033l(int i14, int i15, int i16) {
        int[] iArr = this.f92384d;
        if (i14 >= iArr.length) {
            return this;
        }
        int i17 = 1 << i14;
        this.f92381a |= i17;
        if ((i15 & 1) != 0) {
            this.f92382b |= i17;
        } else {
            this.f92382b &= ~i17;
        }
        if ((i15 & 2) != 0) {
            this.f92383c |= i17;
        } else {
            this.f92383c &= ~i17;
        }
        iArr[i14] = i16;
        return this;
    }

    /* renamed from: m */
    public int m76034m() {
        return Integer.bitCount(this.f92381a);
    }
}
