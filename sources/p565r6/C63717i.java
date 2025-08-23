package p565r6;

import androidx.media3.common.util.C4212y;
import p037b6.C6072g0;

/* compiled from: XingFrame.java */
/* renamed from: r6.i */
/* loaded from: classes12.dex */
public final class C63717i {

    /* renamed from: a */
    public final C6072g0.a f254181a;

    /* renamed from: b */
    public final long f254182b;

    /* renamed from: c */
    public final long f254183c;

    /* renamed from: d */
    public final int f254184d;

    /* renamed from: e */
    public final int f254185e;

    /* renamed from: f */
    public final long[] f254186f;

    public C63717i(C6072g0.a aVar, long j14, long j15, long[] jArr, int i14, int i15) {
        this.f254181a = aVar;
        this.f254182b = j14;
        this.f254183c = j15;
        this.f254186f = jArr;
        this.f254184d = i14;
        this.f254185e = i15;
    }

    /* renamed from: a */
    public static C63717i m198315a(C6072g0.a aVar, C4212y c4212y) {
        long[] jArr;
        int i14;
        int i15;
        int i16 = aVar.f31806g;
        int iM19420q = c4212y.m19420q();
        int iM19392L = (iM19420q & 1) != 0 ? c4212y.m19392L() : -1;
        long jM19390J = (iM19420q & 2) != 0 ? c4212y.m19390J() : -1L;
        if ((iM19420q & 4) == 4) {
            jArr = new long[100];
            for (int i17 = 0; i17 < 100; i17++) {
                jArr[i17] = c4212y.m19388H();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iM19420q & 8) != 0) {
            c4212y.m19402V(4);
        }
        if (c4212y.m19404a() >= 24) {
            c4212y.m19402V(21);
            int iM19391K = c4212y.m19391K();
            i15 = iM19391K & 4095;
            i14 = (16773120 & iM19391K) >> 12;
        } else {
            i14 = -1;
            i15 = -1;
        }
        return new C63717i(aVar, iM19392L, jM19390J, jArr2, i14, i15);
    }
}
