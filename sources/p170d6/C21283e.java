package p170d6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.io.IOException;
import java.util.Arrays;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6093r;

/* compiled from: ChunkReader.java */
/* renamed from: d6.e */
/* loaded from: classes12.dex */
public final class C21283e {

    /* renamed from: a */
    public final InterfaceC6086n0 f73372a;

    /* renamed from: b */
    public final int f73373b;

    /* renamed from: c */
    public final int f73374c;

    /* renamed from: d */
    public final long f73375d;

    /* renamed from: e */
    public final int f73376e;

    /* renamed from: f */
    public int f73377f;

    /* renamed from: g */
    public int f73378g;

    /* renamed from: h */
    public int f73379h;

    /* renamed from: i */
    public int f73380i;

    /* renamed from: j */
    public int f73381j;

    /* renamed from: k */
    public long[] f73382k;

    /* renamed from: l */
    public int[] f73383l;

    public C21283e(int i14, int i15, long j14, int i16, InterfaceC6086n0 interfaceC6086n0) {
        boolean z14 = true;
        if (i15 != 1 && i15 != 2) {
            z14 = false;
        }
        C4176a.m19070a(z14);
        this.f73375d = j14;
        this.f73376e = i16;
        this.f73372a = interfaceC6086n0;
        this.f73373b = m62497d(i14, i15 == 2 ? 1667497984 : 1651965952);
        this.f73374c = i15 == 2 ? m62497d(i14, 1650720768) : -1;
        this.f73382k = new long[512];
        this.f73383l = new int[512];
    }

    /* renamed from: d */
    public static int m62497d(int i14, int i15) {
        return (((i14 % 10) + 48) << 8) | ((i14 / 10) + 48) | i15;
    }

    /* renamed from: a */
    public void m62498a() {
        this.f73379h++;
    }

    /* renamed from: b */
    public void m62499b(long j14) {
        if (this.f73381j == this.f73383l.length) {
            long[] jArr = this.f73382k;
            this.f73382k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f73383l;
            this.f73383l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f73382k;
        int i14 = this.f73381j;
        jArr2[i14] = j14;
        this.f73383l[i14] = this.f73380i;
        this.f73381j = i14 + 1;
    }

    /* renamed from: c */
    public void m62500c() {
        this.f73382k = Arrays.copyOf(this.f73382k, this.f73381j);
        this.f73383l = Arrays.copyOf(this.f73383l, this.f73381j);
    }

    /* renamed from: e */
    public final long m62501e(int i14) {
        return (this.f73375d * i14) / this.f73376e;
    }

    /* renamed from: f */
    public long m62502f() {
        return m62501e(this.f73379h);
    }

    /* renamed from: g */
    public long m62503g() {
        return m62501e(1);
    }

    /* renamed from: h */
    public final C6080k0 m62504h(int i14) {
        return new C6080k0(this.f73383l[i14] * m62503g(), this.f73382k[i14]);
    }

    /* renamed from: i */
    public InterfaceC6078j0.a m62505i(long j14) {
        int iM62503g = (int) (j14 / m62503g());
        int iM19254g = C4197k0.m19254g(this.f73383l, iM62503g, true, true);
        if (this.f73383l[iM19254g] == iM62503g) {
            return new InterfaceC6078j0.a(m62504h(iM19254g));
        }
        C6080k0 c6080k0M62504h = m62504h(iM19254g);
        int i14 = iM19254g + 1;
        return i14 < this.f73382k.length ? new InterfaceC6078j0.a(c6080k0M62504h, m62504h(i14)) : new InterfaceC6078j0.a(c6080k0M62504h);
    }

    /* renamed from: j */
    public boolean m62506j(int i14) {
        return this.f73373b == i14 || this.f73374c == i14;
    }

    /* renamed from: k */
    public void m62507k() {
        this.f73380i++;
    }

    /* renamed from: l */
    public boolean m62508l() {
        return Arrays.binarySearch(this.f73383l, this.f73379h) >= 0;
    }

    /* renamed from: m */
    public boolean m62509m(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14 = this.f73378g;
        int iM27026d = i14 - this.f73372a.m27026d(interfaceC6093r, i14, false);
        this.f73378g = iM27026d;
        boolean z14 = iM27026d == 0;
        if (z14) {
            if (this.f73377f > 0) {
                this.f73372a.mo21329e(m62502f(), m62508l() ? 1 : 0, this.f73377f, 0, null);
            }
            m62498a();
        }
        return z14;
    }

    /* renamed from: n */
    public void m62510n(int i14) {
        this.f73377f = i14;
        this.f73378g = i14;
    }

    /* renamed from: o */
    public void m62511o(long j14) {
        if (this.f73381j == 0) {
            this.f73379h = 0;
        } else {
            this.f73379h = this.f73383l[C4197k0.m19257h(this.f73382k, j14, true, true)];
        }
    }
}
