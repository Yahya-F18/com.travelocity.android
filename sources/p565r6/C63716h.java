package p565r6;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import p037b6.C6072g0;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;

/* compiled from: VbriSeeker.java */
/* renamed from: r6.h */
/* loaded from: classes12.dex */
public final class C63716h implements InterfaceC63715g {

    /* renamed from: a */
    public final long[] f254177a;

    /* renamed from: b */
    public final long[] f254178b;

    /* renamed from: c */
    public final long f254179c;

    /* renamed from: d */
    public final long f254180d;

    public C63716h(long[] jArr, long[] jArr2, long j14, long j15) {
        this.f254177a = jArr;
        this.f254178b = jArr2;
        this.f254179c = j14;
        this.f254180d = j15;
    }

    /* renamed from: a */
    public static C63716h m198314a(long j14, long j15, C6072g0.a aVar, C4212y c4212y) {
        int iM19388H;
        c4212y.m19402V(10);
        int iM19420q = c4212y.m19420q();
        C63716h c63716h = null;
        if (iM19420q <= 0) {
            return null;
        }
        int i14 = aVar.f31803d;
        long jM19247d1 = C4197k0.m19247d1(iM19420q, (i14 >= 32000 ? 1152 : 576) * 1000000, i14);
        int iM19394N = c4212y.m19394N();
        int iM19394N2 = c4212y.m19394N();
        int iM19394N3 = c4212y.m19394N();
        int i15 = 2;
        c4212y.m19402V(2);
        long j16 = j15 + aVar.f31802c;
        long[] jArr = new long[iM19394N];
        long[] jArr2 = new long[iM19394N];
        int i16 = 0;
        long j17 = j15;
        while (i16 < iM19394N) {
            C63716h c63716h2 = c63716h;
            int i17 = iM19394N2;
            long[] jArr3 = jArr;
            jArr3[i16] = (i16 * jM19247d1) / iM19394N;
            jArr2[i16] = Math.max(j17, j16);
            if (iM19394N3 == 1) {
                iM19388H = c4212y.m19388H();
            } else if (iM19394N3 == i15) {
                iM19388H = c4212y.m19394N();
            } else if (iM19394N3 == 3) {
                iM19388H = c4212y.m19391K();
            } else {
                if (iM19394N3 != 4) {
                    return c63716h2;
                }
                iM19388H = c4212y.m19392L();
            }
            j17 += iM19388H * i17;
            i16++;
            c63716h = c63716h2;
            iM19394N2 = i17;
            jArr = jArr3;
            j16 = j16;
            i15 = 2;
        }
        long[] jArr4 = jArr;
        if (j14 != -1 && j14 != j17) {
            C4203p.m19342h("VbriSeeker", "VBRI data size mismatch: " + j14 + ", " + j17);
        }
        return new C63716h(jArr4, jArr2, jM19247d1, j17);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        int iM19257h = C4197k0.m19257h(this.f254177a, j14, true, true);
        C6080k0 c6080k0 = new C6080k0(this.f254177a[iM19257h], this.f254178b[iM19257h]);
        if (c6080k0.f31827a >= j14 || iM19257h == this.f254177a.length - 1) {
            return new InterfaceC6078j0.a(c6080k0);
        }
        int i14 = iM19257h + 1;
        return new InterfaceC6078j0.a(c6080k0, new C6080k0(this.f254177a[i14], this.f254178b[i14]));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: h */
    public long mo198290h() {
        return this.f254180d;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: i */
    public long mo198291i(long j14) {
        return this.f254177a[C4197k0.m19257h(this.f254178b, j14, true, true)];
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f254179c;
    }
}
