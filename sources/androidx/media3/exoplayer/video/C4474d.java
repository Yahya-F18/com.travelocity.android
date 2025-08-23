package androidx.media3.exoplayer.video;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4183d0;
import androidx.media3.common.util.C4205r;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.C4473c;
import p200e5.C24012i0;

/* compiled from: VideoFrameRenderControl.java */
/* renamed from: androidx.media3.exoplayer.video.d */
/* loaded from: classes.dex */
public final class C4474d {

    /* renamed from: a */
    public final a f24964a;

    /* renamed from: b */
    public final C4473c f24965b;

    /* renamed from: h */
    public long f24971h;

    /* renamed from: c */
    public final C4473c.a f24966c = new C4473c.a();

    /* renamed from: d */
    public final C4183d0<C24012i0> f24967d = new C4183d0<>();

    /* renamed from: e */
    public final C4183d0<Long> f24968e = new C4183d0<>();

    /* renamed from: f */
    public final C4205r f24969f = new C4205r();

    /* renamed from: g */
    public C24012i0 f24970g = C24012i0.f84496e;

    /* renamed from: i */
    public long f24972i = -9223372036854775807L;

    /* compiled from: VideoFrameRenderControl.java */
    /* renamed from: androidx.media3.exoplayer.video.d$a */
    public interface a {
        /* renamed from: e */
        void mo21440e(long j14, long j15, long j16, boolean z14);

        /* renamed from: i */
        void mo21444i();

        void onVideoSizeChanged(C24012i0 c24012i0);
    }

    public C4474d(a aVar, C4473c c4473c) {
        this.f24964a = aVar;
        this.f24965b = c4473c;
    }

    /* renamed from: a */
    public final void m21544a() {
        C4176a.m19078i(Long.valueOf(this.f24969f.m19353c()));
        this.f24964a.mo21444i();
    }

    /* renamed from: b */
    public boolean m21545b(long j14) {
        long j15 = this.f24972i;
        return j15 != -9223372036854775807L && j15 >= j14;
    }

    /* renamed from: c */
    public boolean m21546c() {
        return this.f24965b.m21520d(true);
    }

    /* renamed from: d */
    public final boolean m21547d(long j14) {
        Long lM19120j = this.f24968e.m19120j(j14);
        if (lM19120j == null || lM19120j.longValue() == this.f24971h) {
            return false;
        }
        this.f24971h = lM19120j.longValue();
        return true;
    }

    /* renamed from: e */
    public final boolean m21548e(long j14) {
        C24012i0 c24012i0M19120j = this.f24967d.m19120j(j14);
        if (c24012i0M19120j == null || c24012i0M19120j.equals(C24012i0.f84496e) || c24012i0M19120j.equals(this.f24970g)) {
            return false;
        }
        this.f24970g = c24012i0M19120j;
        return true;
    }

    /* renamed from: f */
    public void m21549f(long j14, long j15) throws ExoPlaybackException {
        while (!this.f24969f.m19352b()) {
            long jM19351a = this.f24969f.m19351a();
            if (m21547d(jM19351a)) {
                this.f24965b.m21526j();
            }
            int iM21519c = this.f24965b.m21519c(jM19351a, j14, j15, this.f24971h, false, this.f24966c);
            if (iM21519c == 0 || iM21519c == 1) {
                this.f24972i = jM19351a;
                m21550g(iM21519c == 0);
            } else if (iM21519c != 2 && iM21519c != 3 && iM21519c != 4) {
                if (iM21519c != 5) {
                    throw new IllegalStateException(String.valueOf(iM21519c));
                }
                return;
            } else {
                this.f24972i = jM19351a;
                m21544a();
            }
        }
    }

    /* renamed from: g */
    public final void m21550g(boolean z14) {
        long jLongValue = ((Long) C4176a.m19078i(Long.valueOf(this.f24969f.m19353c()))).longValue();
        if (m21548e(jLongValue)) {
            this.f24964a.onVideoSizeChanged(this.f24970g);
        }
        this.f24964a.mo21440e(z14 ? -1L : this.f24966c.m21542g(), jLongValue, this.f24971h, this.f24965b.m21525i());
    }

    /* renamed from: h */
    public void m21551h(float f14) {
        C4176a.m19070a(f14 > 0.0f);
        this.f24965b.m21534r(f14);
    }
}
