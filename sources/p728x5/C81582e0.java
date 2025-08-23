package p728x5;

import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4374k2;
import p200e5.C24006f0;

/* compiled from: TrackSelectorResult.java */
/* renamed from: x5.e0 */
/* loaded from: classes.dex */
public final class C81582e0 {

    /* renamed from: a */
    public final int f337216a;

    /* renamed from: b */
    public final C4374k2[] f337217b;

    /* renamed from: c */
    public final InterfaceC81602y[] f337218c;

    /* renamed from: d */
    public final C24006f0 f337219d;

    /* renamed from: e */
    public final Object f337220e;

    public C81582e0(C4374k2[] c4374k2Arr, InterfaceC81602y[] interfaceC81602yArr, C24006f0 c24006f0, Object obj) {
        this.f337217b = c4374k2Arr;
        this.f337218c = (InterfaceC81602y[]) interfaceC81602yArr.clone();
        this.f337219d = c24006f0;
        this.f337220e = obj;
        this.f337216a = c4374k2Arr.length;
    }

    /* renamed from: a */
    public boolean m258321a(C81582e0 c81582e0) {
        if (c81582e0 == null || c81582e0.f337218c.length != this.f337218c.length) {
            return false;
        }
        for (int i14 = 0; i14 < this.f337218c.length; i14++) {
            if (!m258322b(c81582e0, i14)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m258322b(C81582e0 c81582e0, int i14) {
        return c81582e0 != null && C4197k0.m19242c(this.f337217b[i14], c81582e0.f337217b[i14]) && C4197k0.m19242c(this.f337218c[i14], c81582e0.f337218c[i14]);
    }

    /* renamed from: c */
    public boolean m258323c(int i14) {
        return this.f337217b[i14] != null;
    }
}
