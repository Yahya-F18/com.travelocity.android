package p202e7;

import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6093r;

/* compiled from: TsDurationReader.java */
/* renamed from: e7.f0 */
/* loaded from: classes12.dex */
public final class C24264f0 {

    /* renamed from: a */
    public final int f85844a;

    /* renamed from: d */
    public boolean f85847d;

    /* renamed from: e */
    public boolean f85848e;

    /* renamed from: f */
    public boolean f85849f;

    /* renamed from: b */
    public final C4185e0 f85845b = new C4185e0(0);

    /* renamed from: g */
    public long f85850g = -9223372036854775807L;

    /* renamed from: h */
    public long f85851h = -9223372036854775807L;

    /* renamed from: i */
    public long f85852i = -9223372036854775807L;

    /* renamed from: c */
    public final C4212y f85846c = new C4212y();

    public C24264f0(int i14) {
        this.f85844a = i14;
    }

    /* renamed from: a */
    public final int m71545a(InterfaceC6093r interfaceC6093r) {
        this.f85846c.m19398R(C4197k0.f23025f);
        this.f85847d = true;
        interfaceC6093r.mo26885j();
        return 0;
    }

    /* renamed from: b */
    public long m71546b() {
        return this.f85852i;
    }

    /* renamed from: c */
    public C4185e0 m71547c() {
        return this.f85845b;
    }

    /* renamed from: d */
    public boolean m71548d() {
        return this.f85847d;
    }

    /* renamed from: e */
    public int m71549e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0, int i14) throws IOException {
        if (i14 <= 0) {
            return m71545a(interfaceC6093r);
        }
        if (!this.f85849f) {
            return m71552h(interfaceC6093r, c6076i0, i14);
        }
        if (this.f85851h == -9223372036854775807L) {
            return m71545a(interfaceC6093r);
        }
        if (!this.f85848e) {
            return m71550f(interfaceC6093r, c6076i0, i14);
        }
        long j14 = this.f85850g;
        if (j14 == -9223372036854775807L) {
            return m71545a(interfaceC6093r);
        }
        this.f85852i = this.f85845b.m19134c(this.f85851h) - this.f85845b.m19133b(j14);
        return m71545a(interfaceC6093r);
    }

    /* renamed from: f */
    public final int m71550f(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0, int i14) throws IOException {
        int iMin = (int) Math.min(this.f85844a, interfaceC6093r.getLength());
        long j14 = 0;
        if (interfaceC6093r.getPosition() != j14) {
            c6076i0.f31821a = j14;
            return 1;
        }
        this.f85846c.m19397Q(iMin);
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26883h(this.f85846c.m19408e(), 0, iMin);
        this.f85850g = m71551g(this.f85846c, i14);
        this.f85848e = true;
        return 0;
    }

    /* renamed from: g */
    public final long m71551g(C4212y c4212y, int i14) {
        int iM19410g = c4212y.m19410g();
        for (int iM19409f = c4212y.m19409f(); iM19409f < iM19410g; iM19409f++) {
            if (c4212y.m19408e()[iM19409f] == 71) {
                long jM71613c = C24272j0.m71613c(c4212y, iM19409f, i14);
                if (jM71613c != -9223372036854775807L) {
                    return jM71613c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: h */
    public final int m71552h(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0, int i14) throws IOException {
        long length = interfaceC6093r.getLength();
        int iMin = (int) Math.min(this.f85844a, length);
        long j14 = length - iMin;
        if (interfaceC6093r.getPosition() != j14) {
            c6076i0.f31821a = j14;
            return 1;
        }
        this.f85846c.m19397Q(iMin);
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26883h(this.f85846c.m19408e(), 0, iMin);
        this.f85851h = m71553i(this.f85846c, i14);
        this.f85849f = true;
        return 0;
    }

    /* renamed from: i */
    public final long m71553i(C4212y c4212y, int i14) {
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        for (int i15 = iM19410g - 188; i15 >= iM19409f; i15--) {
            if (C24272j0.m71612b(c4212y.m19408e(), iM19409f, iM19410g, i15)) {
                long jM71613c = C24272j0.m71613c(c4212y, i15, i14);
                if (jM71613c != -9223372036854775807L) {
                    return jM71613c;
                }
            }
        }
        return -9223372036854775807L;
    }
}
