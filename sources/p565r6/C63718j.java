package p565r6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import com.expedia.p125lx.common.MapConstants;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;

/* compiled from: XingSeeker.java */
/* renamed from: r6.j */
/* loaded from: classes12.dex */
public final class C63718j implements InterfaceC63715g {

    /* renamed from: a */
    public final long f254187a;

    /* renamed from: b */
    public final int f254188b;

    /* renamed from: c */
    public final long f254189c;

    /* renamed from: d */
    public final long f254190d;

    /* renamed from: e */
    public final long f254191e;

    /* renamed from: f */
    public final long[] f254192f;

    public C63718j(long j14, int i14, long j15) {
        this(j14, i14, j15, -1L, null);
    }

    /* renamed from: a */
    public static C63718j m198316a(long j14, C63717i c63717i, long j15) {
        long j16 = c63717i.f254182b;
        if (j16 == -1 && j16 == 0) {
            return null;
        }
        long jM19244c1 = C4197k0.m19244c1((j16 * r7.f31806g) - 1, c63717i.f254181a.f31803d);
        long j17 = c63717i.f254183c;
        if (j17 == -1 || c63717i.f254186f == null) {
            return new C63718j(j15, c63717i.f254181a.f31802c, jM19244c1);
        }
        if (j14 != -1 && j14 != j15 + j17) {
            C4203p.m19342h("XingSeeker", "XING data size mismatch: " + j14 + ", " + (j15 + c63717i.f254183c));
        }
        return new C63718j(j15, c63717i.f254181a.f31802c, jM19244c1, c63717i.f254183c, c63717i.f254186f);
    }

    /* renamed from: b */
    public final long m198317b(int i14) {
        return (this.f254189c * i14) / 100;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        if (!mo26901f()) {
            return new InterfaceC6078j0.a(new C6080k0(0L, this.f254187a + this.f254188b));
        }
        long jM19284q = C4197k0.m19284q(j14, 0L, this.f254189c);
        double d14 = (jM19284q * 100.0d) / this.f254189c;
        double d15 = MapConstants.DEFAULT_COORDINATE;
        if (d14 > MapConstants.DEFAULT_COORDINATE) {
            if (d14 >= 100.0d) {
                d15 = 256.0d;
            } else {
                int i14 = (int) d14;
                double d16 = ((long[]) C4176a.m19078i(this.f254192f))[i14];
                d15 = d16 + ((d14 - i14) * ((i14 == 99 ? 256.0d : r3[i14 + 1]) - d16));
            }
        }
        return new InterfaceC6078j0.a(new C6080k0(jM19284q, this.f254187a + C4197k0.m19284q(Math.round((d15 / 256.0d) * this.f254190d), this.f254188b, this.f254190d - 1)));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return this.f254192f != null;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: h */
    public long mo198290h() {
        return this.f254191e;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: i */
    public long mo198291i(long j14) {
        long j15 = j14 - this.f254187a;
        if (!mo26901f() || j15 <= this.f254188b) {
            return 0L;
        }
        long[] jArr = (long[]) C4176a.m19078i(this.f254192f);
        double d14 = (j15 * 256.0d) / this.f254190d;
        int iM19257h = C4197k0.m19257h(jArr, (long) d14, true, true);
        long jM198317b = m198317b(iM19257h);
        long j16 = jArr[iM19257h];
        int i14 = iM19257h + 1;
        long jM198317b2 = m198317b(i14);
        return jM198317b + Math.round((j16 == (iM19257h == 99 ? 256L : jArr[i14]) ? MapConstants.DEFAULT_COORDINATE : (d14 - j16) / (r0 - j16)) * (jM198317b2 - jM198317b));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f254189c;
    }

    public C63718j(long j14, int i14, long j15, long j16, long[] jArr) {
        this.f254187a = j14;
        this.f254188b = i14;
        this.f254189c = j15;
        this.f254192f = jArr;
        this.f254190d = j16;
        this.f254191e = j16 != -1 ? j14 + j16 : -1L;
    }
}
