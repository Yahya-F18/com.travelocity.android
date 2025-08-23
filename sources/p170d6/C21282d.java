package p170d6;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;

/* compiled from: AviStreamHeaderChunk.java */
/* renamed from: d6.d */
/* loaded from: classes12.dex */
public final class C21282d implements InterfaceC21279a {

    /* renamed from: a */
    public final int f73366a;

    /* renamed from: b */
    public final int f73367b;

    /* renamed from: c */
    public final int f73368c;

    /* renamed from: d */
    public final int f73369d;

    /* renamed from: e */
    public final int f73370e;

    /* renamed from: f */
    public final int f73371f;

    public C21282d(int i14, int i15, int i16, int i17, int i18, int i19) {
        this.f73366a = i14;
        this.f73367b = i15;
        this.f73368c = i16;
        this.f73369d = i17;
        this.f73370e = i18;
        this.f73371f = i19;
    }

    /* renamed from: c */
    public static C21282d m62494c(C4212y c4212y) {
        int iM19424u = c4212y.m19424u();
        c4212y.m19402V(12);
        int iM19424u2 = c4212y.m19424u();
        int iM19424u3 = c4212y.m19424u();
        int iM19424u4 = c4212y.m19424u();
        c4212y.m19402V(4);
        int iM19424u5 = c4212y.m19424u();
        int iM19424u6 = c4212y.m19424u();
        c4212y.m19402V(8);
        return new C21282d(iM19424u, iM19424u2, iM19424u3, iM19424u4, iM19424u5, iM19424u6);
    }

    /* renamed from: a */
    public long m62495a() {
        return C4197k0.m19247d1(this.f73370e, this.f73368c * 1000000, this.f73369d);
    }

    /* renamed from: b */
    public int m62496b() {
        int i14 = this.f73366a;
        if (i14 == 1935960438) {
            return 2;
        }
        if (i14 == 1935963489) {
            return 1;
        }
        if (i14 == 1937012852) {
            return 3;
        }
        C4203p.m19342h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f73366a));
        return -1;
    }

    @Override // p170d6.InterfaceC21279a
    public int getType() {
        return 1752331379;
    }
}
