package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.video.InterfaceC4475e;
import p200e5.C24012i0;

/* compiled from: VideoRendererEventListener.java */
/* renamed from: androidx.media3.exoplayer.video.e */
/* loaded from: classes.dex */
public interface InterfaceC4475e {

    /* compiled from: VideoRendererEventListener.java */
    /* renamed from: androidx.media3.exoplayer.video.e$a */
    public static final class a {

        /* renamed from: a */
        public final Handler f24973a;

        /* renamed from: b */
        public final InterfaceC4475e f24974b;

        public a(Handler handler, InterfaceC4475e interfaceC4475e) {
            this.f24973a = interfaceC4475e != null ? (Handler) C4176a.m19074e(handler) : null;
            this.f24974b = interfaceC4475e;
        }

        /* renamed from: d */
        public static /* synthetic */ void m21556d(a aVar, C4336e c4336e) {
            aVar.getClass();
            c4336e.m20136c();
            ((InterfaceC4475e) C4197k0.m19260i(aVar.f24974b)).mo21033v(c4336e);
        }

        /* renamed from: h */
        public static /* synthetic */ void m21560h(a aVar, C4165a c4165a, C4340f c4340f) {
            ((InterfaceC4475e) C4197k0.m19260i(aVar.f24974b)).m21552y(c4165a);
            ((InterfaceC4475e) C4197k0.m19260i(aVar.f24974b)).mo21032u(c4165a, c4340f);
        }

        /* renamed from: k */
        public void m21563k(final String str, final long j14, final long j15) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358580d.f24974b)).mo21029q(str, j14, j15);
                    }
                });
            }
        }

        /* renamed from: l */
        public void m21564l(final String str) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358604d.f24974b)).mo21025d(str);
                    }
                });
            }
        }

        /* renamed from: m */
        public void m21565m(final C4336e c4336e) {
            c4336e.m20136c();
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4475e.a.m21556d(this.f358602d, c4336e);
                    }
                });
            }
        }

        /* renamed from: n */
        public void m21566n(final int i14, final long j14) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358586d.f24974b)).mo21027n(i14, j14);
                    }
                });
            }
        }

        /* renamed from: o */
        public void m21567o(final C4336e c4336e) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358597d.f24974b)).mo21026h(c4336e);
                    }
                });
            }
        }

        /* renamed from: p */
        public void m21568p(final C4165a c4165a, final C4340f c4340f) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4475e.a.m21560h(this.f358599d, c4165a, c4340f);
                    }
                });
            }
        }

        /* renamed from: q */
        public void m21569q(final Object obj) {
            if (this.f24973a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f24973a.post(new Runnable() { // from class: z5.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358589d.f24974b)).mo21031t(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* renamed from: r */
        public void m21570r(final long j14, final int i14) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358592d.f24974b)).mo21028p(j14, i14);
                    }
                });
            }
        }

        /* renamed from: s */
        public void m21571s(final Exception exc) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358595d.f24974b)).mo21030s(exc);
                    }
                });
            }
        }

        /* renamed from: t */
        public void m21572t(final C24012i0 c24012i0) {
            Handler handler = this.f24973a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: z5.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC4475e) C4197k0.m19260i(this.f358584d.f24974b)).onVideoSizeChanged(c24012i0);
                    }
                });
            }
        }
    }

    /* renamed from: d */
    default void mo21025d(String str) {
    }

    /* renamed from: h */
    default void mo21026h(C4336e c4336e) {
    }

    default void onVideoSizeChanged(C24012i0 c24012i0) {
    }

    /* renamed from: s */
    default void mo21030s(Exception exc) {
    }

    /* renamed from: v */
    default void mo21033v(C4336e c4336e) {
    }

    @Deprecated
    /* renamed from: y */
    default void m21552y(C4165a c4165a) {
    }

    /* renamed from: n */
    default void mo21027n(int i14, long j14) {
    }

    /* renamed from: p */
    default void mo21028p(long j14, int i14) {
    }

    /* renamed from: t */
    default void mo21031t(Object obj, long j14) {
    }

    /* renamed from: u */
    default void mo21032u(C4165a c4165a, C4340f c4340f) {
    }

    /* renamed from: q */
    default void mo21029q(String str, long j14, long j15) {
    }
}
