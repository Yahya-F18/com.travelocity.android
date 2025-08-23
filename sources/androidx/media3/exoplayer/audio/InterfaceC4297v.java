package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.InterfaceC4297v;

/* compiled from: AudioRendererEventListener.java */
/* renamed from: androidx.media3.exoplayer.audio.v */
/* loaded from: classes.dex */
public interface InterfaceC4297v {

    /* compiled from: AudioRendererEventListener.java */
    /* renamed from: androidx.media3.exoplayer.audio.v$a */
    public static final class a {

        /* renamed from: a */
        public final Handler f23518a;

        /* renamed from: b */
        public final InterfaceC4297v f23519b;

        public a(Handler handler, InterfaceC4297v interfaceC4297v) {
            this.f23518a = interfaceC4297v != null ? (Handler) C4176a.m19074e(handler) : null;
            this.f23519b = interfaceC4297v;
        }

        /* renamed from: d */
        public static /* synthetic */ void m19863d(a aVar, C4336e c4336e) {
            aVar.getClass();
            c4336e.m20136c();
            ((InterfaceC4297v) C4197k0.m19260i(aVar.f23519b)).mo19855m(c4336e);
        }

        /* renamed from: h */
        public static /* synthetic */ void m19867h(a aVar, C4165a c4165a, C4340f c4340f) {
            ((InterfaceC4297v) C4197k0.m19260i(aVar.f23519b)).m19859x(c4165a);
            ((InterfaceC4297v) C4197k0.m19260i(aVar.f23519b)).mo19854l(c4165a, c4340f);
        }

        /* renamed from: m */
        public void m19872m(final Exception exc) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23494d.f23519b)).mo19856o(exc);
                    }
                });
            }
        }

        /* renamed from: n */
        public void m19873n(final Exception exc) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23503d.f23519b)).mo19850c(exc);
                    }
                });
            }
        }

        /* renamed from: o */
        public void m19874o(final AudioSink.C4246a c4246a) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23491d.f23519b)).mo19848a(c4246a);
                    }
                });
            }
        }

        /* renamed from: p */
        public void m19875p(final AudioSink.C4246a c4246a) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23465d.f23519b)).mo19849b(c4246a);
                    }
                });
            }
        }

        /* renamed from: q */
        public void m19876q(final String str, final long j14, final long j15) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23510d.f23519b)).mo19852f(str, j14, j15);
                    }
                });
            }
        }

        /* renamed from: r */
        public void m19877r(final String str) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23514d.f23519b)).mo19851e(str);
                    }
                });
            }
        }

        /* renamed from: s */
        public void m19878s(final C4336e c4336e) {
            c4336e.m20136c();
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4297v.a.m19863d(this.f23516d, c4336e);
                    }
                });
            }
        }

        /* renamed from: t */
        public void m19879t(final C4336e c4336e) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23433d.f23519b)).mo19853g(c4336e);
                    }
                });
            }
        }

        /* renamed from: u */
        public void m19880u(final C4165a c4165a, final C4340f c4340f) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4297v.a.m19867h(this.f23505d, c4165a, c4340f);
                    }
                });
            }
        }

        /* renamed from: v */
        public void m19881v(final long j14) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23449d.f23519b)).mo19857r(j14);
                    }
                });
            }
        }

        /* renamed from: w */
        public void m19882w(final boolean z14) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23508d.f23519b)).onSkipSilenceEnabledChanged(z14);
                    }
                });
            }
        }

        /* renamed from: x */
        public void m19883x(final int i14, final long j14, final long j15) {
            Handler handler = this.f23518a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4297v) C4197k0.m19260i(this.f23472d.f23519b)).mo19858w(i14, j14, j15);
                    }
                });
            }
        }
    }

    /* renamed from: a */
    default void mo19848a(AudioSink.C4246a c4246a) {
    }

    /* renamed from: b */
    default void mo19849b(AudioSink.C4246a c4246a) {
    }

    /* renamed from: c */
    default void mo19850c(Exception exc) {
    }

    /* renamed from: e */
    default void mo19851e(String str) {
    }

    /* renamed from: g */
    default void mo19853g(C4336e c4336e) {
    }

    /* renamed from: m */
    default void mo19855m(C4336e c4336e) {
    }

    /* renamed from: o */
    default void mo19856o(Exception exc) {
    }

    default void onSkipSilenceEnabledChanged(boolean z14) {
    }

    /* renamed from: r */
    default void mo19857r(long j14) {
    }

    @Deprecated
    /* renamed from: x */
    default void m19859x(C4165a c4165a) {
    }

    /* renamed from: l */
    default void mo19854l(C4165a c4165a, C4340f c4340f) {
    }

    /* renamed from: f */
    default void mo19852f(String str, long j14, long j15) {
    }

    /* renamed from: w */
    default void mo19858w(int i14, long j14, long j15) {
    }
}
