package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.RunnableC4194j;

/* loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {

    /* renamed from: g */
    public static int f24843g;

    /* renamed from: h */
    public static boolean f24844h;

    /* renamed from: d */
    public final boolean f24845d;

    /* renamed from: e */
    public final HandlerThreadC4468b f24846e;

    /* renamed from: f */
    public boolean f24847f;

    /* renamed from: androidx.media3.exoplayer.video.PlaceholderSurface$b */
    public static class HandlerThreadC4468b extends HandlerThread implements Handler.Callback {

        /* renamed from: d */
        public RunnableC4194j f24848d;

        /* renamed from: e */
        public Handler f24849e;

        /* renamed from: f */
        public Error f24850f;

        /* renamed from: g */
        public RuntimeException f24851g;

        /* renamed from: h */
        public PlaceholderSurface f24852h;

        public HandlerThreadC4468b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* renamed from: a */
        public PlaceholderSurface m21407a(int i14) {
            boolean z14;
            start();
            this.f24849e = new Handler(getLooper(), this);
            this.f24848d = new RunnableC4194j(this.f24849e);
            synchronized (this) {
                z14 = false;
                this.f24849e.obtainMessage(1, i14, 0).sendToTarget();
                while (this.f24852h == null && this.f24851g == null && this.f24850f == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z14 = true;
                    }
                }
            }
            if (z14) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f24851g;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f24850f;
            if (error == null) {
                return (PlaceholderSurface) C4176a.m19074e(this.f24852h);
            }
            throw error;
        }

        /* renamed from: b */
        public final void m21408b(int i14) throws GlUtil.GlException {
            C4176a.m19074e(this.f24848d);
            this.f24848d.m19170h(i14);
            this.f24852h = new PlaceholderSurface(this, this.f24848d.m19169g(), i14 != 0);
        }

        /* renamed from: c */
        public void m21409c() {
            C4176a.m19074e(this.f24849e);
            this.f24849e.sendEmptyMessage(2);
        }

        /* renamed from: d */
        public final void m21410d() {
            C4176a.m19074e(this.f24848d);
            this.f24848d.m19171i();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i14 = message.what;
            try {
                if (i14 != 1) {
                    if (i14 != 2) {
                        return true;
                    }
                    try {
                        m21410d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    m21408b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e14) {
                    C4203p.m19338d("PlaceholderSurface", "Failed to initialize placeholder surface", e14);
                    this.f24851g = new IllegalStateException(e14);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e15) {
                    C4203p.m19338d("PlaceholderSurface", "Failed to initialize placeholder surface", e15);
                    this.f24850f = e15;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e16) {
                    C4203p.m19338d("PlaceholderSurface", "Failed to initialize placeholder surface", e16);
                    this.f24851g = e16;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th4) {
                synchronized (this) {
                    notify();
                    throw th4;
                }
            }
        }
    }

    /* renamed from: a */
    public static int m21404a(Context context) {
        if (GlUtil.m19043i(context)) {
            return GlUtil.m19044j() ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: b */
    public static synchronized boolean m21405b(Context context) {
        try {
            if (!f24844h) {
                f24843g = m21404a(context);
                f24844h = true;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f24843g != 0;
    }

    /* renamed from: c */
    public static PlaceholderSurface m21406c(Context context, boolean z14) {
        C4176a.m19076g(!z14 || m21405b(context));
        return new HandlerThreadC4468b().m21407a(z14 ? f24843g : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f24846e) {
            try {
                if (!this.f24847f) {
                    this.f24846e.m21409c();
                    this.f24847f = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public PlaceholderSurface(HandlerThreadC4468b handlerThreadC4468b, SurfaceTexture surfaceTexture, boolean z14) {
        super(surfaceTexture);
        this.f24846e = handlerThreadC4468b;
        this.f24845d = z14;
    }
}
