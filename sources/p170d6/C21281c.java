package p170d6;

import androidx.media3.common.util.C4212y;

/* compiled from: AviMainHeaderChunk.java */
/* renamed from: d6.c */
/* loaded from: classes12.dex */
public final class C21281c implements InterfaceC21279a {

    /* renamed from: a */
    public final int f73362a;

    /* renamed from: b */
    public final int f73363b;

    /* renamed from: c */
    public final int f73364c;

    /* renamed from: d */
    public final int f73365d;

    public C21281c(int i14, int i15, int i16, int i17) {
        this.f73362a = i14;
        this.f73363b = i15;
        this.f73364c = i16;
        this.f73365d = i17;
    }

    /* renamed from: b */
    public static C21281c m62492b(C4212y c4212y) {
        int iM19424u = c4212y.m19424u();
        c4212y.m19402V(8);
        int iM19424u2 = c4212y.m19424u();
        int iM19424u3 = c4212y.m19424u();
        c4212y.m19402V(4);
        int iM19424u4 = c4212y.m19424u();
        c4212y.m19402V(12);
        return new C21281c(iM19424u, iM19424u2, iM19424u3, iM19424u4);
    }

    /* renamed from: a */
    public boolean m62493a() {
        return (this.f73363b & 16) == 16;
    }

    @Override // p170d6.InterfaceC21279a
    public int getType() {
        return 1751742049;
    }
}
