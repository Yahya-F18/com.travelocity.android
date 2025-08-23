package p597s6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: TrackSampleTable.java */
/* renamed from: s6.s */
/* loaded from: classes12.dex */
public final class C67949s {

    /* renamed from: a */
    public final C67946p f271739a;

    /* renamed from: b */
    public final int f271740b;

    /* renamed from: c */
    public final long[] f271741c;

    /* renamed from: d */
    public final int[] f271742d;

    /* renamed from: e */
    public final int f271743e;

    /* renamed from: f */
    public final long[] f271744f;

    /* renamed from: g */
    public final int[] f271745g;

    /* renamed from: h */
    public final long f271746h;

    public C67949s(C67946p c67946p, long[] jArr, int[] iArr, int i14, long[] jArr2, int[] iArr2, long j14) {
        C4176a.m19070a(iArr.length == jArr2.length);
        C4176a.m19070a(jArr.length == jArr2.length);
        C4176a.m19070a(iArr2.length == jArr2.length);
        this.f271739a = c67946p;
        this.f271741c = jArr;
        this.f271742d = iArr;
        this.f271743e = i14;
        this.f271744f = jArr2;
        this.f271745g = iArr2;
        this.f271746h = j14;
        this.f271740b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: a */
    public int m213373a(long j14) {
        for (int iM19257h = C4197k0.m19257h(this.f271744f, j14, true, false); iM19257h >= 0; iM19257h--) {
            if ((this.f271745g[iM19257h] & 1) != 0) {
                return iM19257h;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public int m213374b(long j14) {
        for (int iM19245d = C4197k0.m19245d(this.f271744f, j14, true, false); iM19245d < this.f271744f.length; iM19245d++) {
            if ((this.f271745g[iM19245d] & 1) != 0) {
                return iM19245d;
            }
        }
        return -1;
    }
}
