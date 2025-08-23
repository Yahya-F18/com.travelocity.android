package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p632u5.C74788i0;
import p728x5.InterfaceC81602y;
import p765y5.C84846g;
import p765y5.InterfaceC84841b;

/* compiled from: DefaultLoadControl.java */
/* renamed from: androidx.media3.exoplayer.h */
/* loaded from: classes.dex */
public class C4348h implements InterfaceC4369j1 {

    /* renamed from: b */
    public final C84846g f23905b;

    /* renamed from: c */
    public final long f23906c;

    /* renamed from: d */
    public final long f23907d;

    /* renamed from: e */
    public final long f23908e;

    /* renamed from: f */
    public final long f23909f;

    /* renamed from: g */
    public final int f23910g;

    /* renamed from: h */
    public final boolean f23911h;

    /* renamed from: i */
    public final long f23912i;

    /* renamed from: j */
    public final boolean f23913j;

    /* renamed from: k */
    public int f23914k;

    /* renamed from: l */
    public boolean f23915l;

    /* compiled from: DefaultLoadControl.java */
    /* renamed from: androidx.media3.exoplayer.h$a */
    public static final class a {

        /* renamed from: a */
        public C84846g f23916a;

        /* renamed from: b */
        public int f23917b = 50000;

        /* renamed from: c */
        public int f23918c = 50000;

        /* renamed from: d */
        public int f23919d = 2500;

        /* renamed from: e */
        public int f23920e = 5000;

        /* renamed from: f */
        public int f23921f = -1;

        /* renamed from: g */
        public boolean f23922g = false;

        /* renamed from: h */
        public int f23923h = 0;

        /* renamed from: i */
        public boolean f23924i = false;

        /* renamed from: j */
        public boolean f23925j;

        /* renamed from: a */
        public C4348h m20386a() {
            C4176a.m19076g(!this.f23925j);
            this.f23925j = true;
            if (this.f23916a == null) {
                this.f23916a = new C84846g(true, 65536);
            }
            return new C4348h(this.f23916a, this.f23917b, this.f23918c, this.f23919d, this.f23920e, this.f23921f, this.f23922g, this.f23923h, this.f23924i);
        }

        /* renamed from: b */
        public a m20387b(int i14, int i15, int i16, int i17) {
            C4176a.m19076g(!this.f23925j);
            C4348h.m20373m(i16, 0, "bufferForPlaybackMs", "0");
            C4348h.m20373m(i17, 0, "bufferForPlaybackAfterRebufferMs", "0");
            C4348h.m20373m(i14, i16, "minBufferMs", "bufferForPlaybackMs");
            C4348h.m20373m(i14, i17, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            C4348h.m20373m(i15, i14, "maxBufferMs", "minBufferMs");
            this.f23917b = i14;
            this.f23918c = i15;
            this.f23919d = i16;
            this.f23920e = i17;
            return this;
        }
    }

    public C4348h() {
        this(new C84846g(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    /* renamed from: m */
    public static void m20373m(int i14, int i15, String str, String str2) {
        C4176a.m19071b(i14 >= i15, str + " cannot be less than " + str2);
    }

    /* renamed from: o */
    public static int m20374o(int i14) {
        switch (i14) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: a */
    public void mo20375a() {
        m20385p(false);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: b */
    public void mo20376b() {
        m20385p(true);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: c */
    public boolean mo20377c() {
        return this.f23913j;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: e */
    public void mo20378e() {
        m20385p(true);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: f */
    public boolean mo20379f(long j14, long j15, float f14) {
        boolean z14 = true;
        boolean z15 = this.f23905b.m267029f() >= this.f23914k;
        long jMin = this.f23906c;
        if (f14 > 1.0f) {
            jMin = Math.min(C4197k0.m19258h0(jMin, f14), this.f23907d);
        }
        if (j15 < Math.max(jMin, 500000L)) {
            if (!this.f23911h && z15) {
                z14 = false;
            }
            this.f23915l = z14;
            if (!z14 && j15 < 500000) {
                C4203p.m19342h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j15 >= this.f23907d || z15) {
            this.f23915l = false;
        }
        return this.f23915l;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: g */
    public long mo20380g() {
        return this.f23912i;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: h */
    public boolean mo20381h(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, long j14, float f14, boolean z14, long j15) {
        long jM19273m0 = C4197k0.m19273m0(j14, f14);
        long jMin = z14 ? this.f23909f : this.f23908e;
        if (j15 != -9223372036854775807L) {
            jMin = Math.min(j15 / 2, jMin);
        }
        if (jMin <= 0 || jM19273m0 >= jMin) {
            return true;
        }
        return !this.f23911h && this.f23905b.m267029f() >= this.f23914k;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: j */
    public InterfaceC84841b mo20382j() {
        return this.f23905b;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4369j1
    /* renamed from: k */
    public void mo20383k(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, InterfaceC4366i2[] interfaceC4366i2Arr, C74788i0 c74788i0, InterfaceC81602y[] interfaceC81602yArr) {
        int iM20384n = this.f23910g;
        if (iM20384n == -1) {
            iM20384n = m20384n(interfaceC4366i2Arr, interfaceC81602yArr);
        }
        this.f23914k = iM20384n;
        this.f23905b.m267031h(iM20384n);
    }

    /* renamed from: n */
    public int m20384n(InterfaceC4366i2[] interfaceC4366i2Arr, InterfaceC81602y[] interfaceC81602yArr) {
        int iM20374o = 0;
        for (int i14 = 0; i14 < interfaceC4366i2Arr.length; i14++) {
            if (interfaceC81602yArr[i14] != null) {
                iM20374o += m20374o(interfaceC4366i2Arr[i14].mo19964i());
            }
        }
        return Math.max(13107200, iM20374o);
    }

    /* renamed from: p */
    public final void m20385p(boolean z14) {
        int i14 = this.f23910g;
        if (i14 == -1) {
            i14 = 13107200;
        }
        this.f23914k = i14;
        this.f23915l = false;
        if (z14) {
            this.f23905b.m267030g();
        }
    }

    public C4348h(C84846g c84846g, int i14, int i15, int i16, int i17, int i18, boolean z14, int i19, boolean z15) {
        m20373m(i16, 0, "bufferForPlaybackMs", "0");
        m20373m(i17, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m20373m(i14, i16, "minBufferMs", "bufferForPlaybackMs");
        m20373m(i14, i17, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m20373m(i15, i14, "maxBufferMs", "minBufferMs");
        m20373m(i19, 0, "backBufferDurationMs", "0");
        this.f23905b = c84846g;
        this.f23906c = C4197k0.m19219R0(i14);
        this.f23907d = C4197k0.m19219R0(i15);
        this.f23908e = C4197k0.m19219R0(i16);
        this.f23909f = C4197k0.m19219R0(i17);
        this.f23910g = i18;
        this.f23914k = i18 == -1 ? 13107200 : i18;
        this.f23911h = z14;
        this.f23912i = C4197k0.m19219R0(i19);
        this.f23913j = z15;
    }
}
