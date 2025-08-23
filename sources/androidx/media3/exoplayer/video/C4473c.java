package androidx.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.exoplayer.ExoPlaybackException;
import p800z5.C86852k;

/* compiled from: VideoFrameReleaseControl.java */
/* renamed from: androidx.media3.exoplayer.video.c */
/* loaded from: classes.dex */
public final class C4473c {

    /* renamed from: a */
    public final b f24951a;

    /* renamed from: b */
    public final C86852k f24952b;

    /* renamed from: c */
    public final long f24953c;

    /* renamed from: d */
    public boolean f24954d;

    /* renamed from: g */
    public long f24957g;

    /* renamed from: e */
    public int f24955e = 0;

    /* renamed from: f */
    public long f24956f = -9223372036854775807L;

    /* renamed from: h */
    public long f24958h = -9223372036854775807L;

    /* renamed from: i */
    public long f24959i = -9223372036854775807L;

    /* renamed from: j */
    public float f24960j = 1.0f;

    /* renamed from: k */
    public InterfaceC4182d f24961k = InterfaceC4182d.f22979a;

    /* compiled from: VideoFrameReleaseControl.java */
    /* renamed from: androidx.media3.exoplayer.video.c$a */
    public static class a {

        /* renamed from: a */
        public long f24962a = -9223372036854775807L;

        /* renamed from: b */
        public long f24963b = -9223372036854775807L;

        /* renamed from: f */
        public long m21541f() {
            return this.f24962a;
        }

        /* renamed from: g */
        public long m21542g() {
            return this.f24963b;
        }

        /* renamed from: h */
        public final void m21543h() {
            this.f24962a = -9223372036854775807L;
            this.f24963b = -9223372036854775807L;
        }
    }

    /* compiled from: VideoFrameReleaseControl.java */
    /* renamed from: androidx.media3.exoplayer.video.c$b */
    public interface b {
        /* renamed from: I */
        boolean mo21485I(long j14, long j15, long j16, boolean z14, boolean z15) throws ExoPlaybackException;

        /* renamed from: p */
        boolean mo21502p(long j14, long j15);

        /* renamed from: u */
        boolean mo21508u(long j14, long j15, boolean z14);
    }

    public C4473c(Context context, b bVar, long j14) {
        this.f24951a = bVar;
        this.f24953c = j14;
        this.f24952b = new C86852k(context);
    }

    /* renamed from: a */
    public void m21517a() {
        if (this.f24955e == 0) {
            this.f24955e = 1;
        }
    }

    /* renamed from: b */
    public final long m21518b(long j14, long j15, long j16) {
        long j17 = (long) ((j16 - j14) / this.f24960j);
        return this.f24954d ? j17 - (C4197k0.m19219R0(this.f24961k.elapsedRealtime()) - j15) : j17;
    }

    /* renamed from: c */
    public int m21519c(long j14, long j15, long j16, long j17, boolean z14, a aVar) throws ExoPlaybackException {
        aVar.m21543h();
        if (this.f24956f == -9223372036854775807L) {
            this.f24956f = j15;
        }
        if (this.f24958h != j14) {
            this.f24952b.m272595h(j14);
            this.f24958h = j14;
        }
        aVar.f24962a = m21518b(j15, j16, j14);
        if (m21535s(j15, aVar.f24962a, j17)) {
            return 0;
        }
        if (!this.f24954d || j15 == this.f24956f) {
            return 5;
        }
        long jNanoTime = this.f24961k.nanoTime();
        aVar.f24963b = this.f24952b.m272592b((aVar.f24962a * 1000) + jNanoTime);
        aVar.f24962a = (aVar.f24963b - jNanoTime) / 1000;
        boolean z15 = this.f24959i != -9223372036854775807L;
        if (this.f24951a.mo21485I(aVar.f24962a, j15, j16, z14, z15)) {
            return 4;
        }
        return this.f24951a.mo21508u(aVar.f24962a, j16, z14) ? z15 ? 3 : 2 : aVar.f24962a > 50000 ? 5 : 1;
    }

    /* renamed from: d */
    public boolean m21520d(boolean z14) {
        if (z14 && this.f24955e == 3) {
            this.f24959i = -9223372036854775807L;
            return true;
        }
        if (this.f24959i == -9223372036854775807L) {
            return false;
        }
        if (this.f24961k.elapsedRealtime() < this.f24959i) {
            return true;
        }
        this.f24959i = -9223372036854775807L;
        return false;
    }

    /* renamed from: e */
    public void m21521e() {
        this.f24959i = this.f24953c > 0 ? this.f24961k.elapsedRealtime() + this.f24953c : -9223372036854775807L;
    }

    /* renamed from: f */
    public final void m21522f(int i14) {
        this.f24955e = Math.min(this.f24955e, i14);
    }

    /* renamed from: g */
    public void m21523g() {
        m21522f(0);
    }

    /* renamed from: h */
    public void m21524h(boolean z14) {
        this.f24955e = z14 ? 1 : 0;
    }

    /* renamed from: i */
    public boolean m21525i() {
        boolean z14 = this.f24955e != 3;
        this.f24955e = 3;
        this.f24957g = C4197k0.m19219R0(this.f24961k.elapsedRealtime());
        return z14;
    }

    /* renamed from: j */
    public void m21526j() {
        m21522f(2);
    }

    /* renamed from: k */
    public void m21527k() {
        this.f24954d = true;
        this.f24957g = C4197k0.m19219R0(this.f24961k.elapsedRealtime());
        this.f24952b.m272598k();
    }

    /* renamed from: l */
    public void m21528l() {
        this.f24954d = false;
        this.f24959i = -9223372036854775807L;
        this.f24952b.m272599l();
    }

    /* renamed from: m */
    public void m21529m() {
        this.f24952b.m272597j();
        this.f24958h = -9223372036854775807L;
        this.f24956f = -9223372036854775807L;
        m21522f(1);
        this.f24959i = -9223372036854775807L;
    }

    /* renamed from: n */
    public void m21530n(int i14) {
        this.f24952b.m272602o(i14);
    }

    /* renamed from: o */
    public void m21531o(InterfaceC4182d interfaceC4182d) {
        this.f24961k = interfaceC4182d;
    }

    /* renamed from: p */
    public void m21532p(float f14) {
        this.f24952b.m272594g(f14);
    }

    /* renamed from: q */
    public void m21533q(Surface surface) {
        this.f24952b.m272600m(surface);
        m21522f(1);
    }

    /* renamed from: r */
    public void m21534r(float f14) {
        this.f24960j = f14;
        this.f24952b.m272596i(f14);
    }

    /* renamed from: s */
    public final boolean m21535s(long j14, long j15, long j16) {
        if (this.f24959i != -9223372036854775807L) {
            return false;
        }
        int i14 = this.f24955e;
        if (i14 == 0) {
            return this.f24954d;
        }
        if (i14 == 1) {
            return true;
        }
        if (i14 == 2) {
            return j14 >= j16;
        }
        if (i14 == 3) {
            return this.f24954d && this.f24951a.mo21502p(j15, C4197k0.m19219R0(this.f24961k.elapsedRealtime()) - this.f24957g);
        }
        throw new IllegalStateException();
    }
}
