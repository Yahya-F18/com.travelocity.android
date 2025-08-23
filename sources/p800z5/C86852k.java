package p800z5;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;

/* compiled from: VideoFrameReleaseHelper.java */
/* renamed from: z5.k */
/* loaded from: classes.dex */
public final class C86852k {

    /* renamed from: a */
    public final C86848g f358554a = new C86848g();

    /* renamed from: b */
    public final c f358555b;

    /* renamed from: c */
    public final f f358556c;

    /* renamed from: d */
    public boolean f358557d;

    /* renamed from: e */
    public Surface f358558e;

    /* renamed from: f */
    public float f358559f;

    /* renamed from: g */
    public float f358560g;

    /* renamed from: h */
    public float f358561h;

    /* renamed from: i */
    public float f358562i;

    /* renamed from: j */
    public int f358563j;

    /* renamed from: k */
    public long f358564k;

    /* renamed from: l */
    public long f358565l;

    /* renamed from: m */
    public long f358566m;

    /* renamed from: n */
    public long f358567n;

    /* renamed from: o */
    public long f358568o;

    /* renamed from: p */
    public long f358569p;

    /* renamed from: q */
    public long f358570q;

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m272606a(Surface surface) {
            return surface instanceof PlaceholderSurface;
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$b */
    public static final class b {
        /* renamed from: a */
        public static void m272607a(Surface surface, float f14) {
            try {
                surface.setFrameRate(f14, f14 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e14) {
                C4203p.m19338d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e14);
            }
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$c */
    public interface c {

        /* compiled from: VideoFrameReleaseHelper.java */
        /* renamed from: z5.k$c$a */
        public interface a {
            /* renamed from: a */
            void mo272587a(Display display);
        }

        /* renamed from: a */
        void mo272608a();

        /* renamed from: b */
        void mo272609b(a aVar);
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$f */
    public static final class f implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: i */
        public static final f f358574i = new f();

        /* renamed from: d */
        public volatile long f358575d = -9223372036854775807L;

        /* renamed from: e */
        public final Handler f358576e;

        /* renamed from: f */
        public final HandlerThread f358577f;

        /* renamed from: g */
        public Choreographer f358578g;

        /* renamed from: h */
        public int f358579h;

        public f() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f358577f = handlerThread;
            handlerThread.start();
            Handler handlerM19311z = C4197k0.m19311z(handlerThread.getLooper(), this);
            this.f358576e = handlerM19311z;
            handlerM19311z.sendEmptyMessage(0);
        }

        /* renamed from: d */
        public static f m272613d() {
            return f358574i;
        }

        /* renamed from: a */
        public void m272614a() {
            this.f358576e.sendEmptyMessage(1);
        }

        /* renamed from: b */
        public final void m272615b() {
            Choreographer choreographer = this.f358578g;
            if (choreographer != null) {
                int i14 = this.f358579h + 1;
                this.f358579h = i14;
                if (i14 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        /* renamed from: c */
        public final void m272616c() {
            try {
                this.f358578g = Choreographer.getInstance();
            } catch (RuntimeException e14) {
                C4203p.m19343i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e14);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j14) {
            this.f358575d = j14;
            ((Choreographer) C4176a.m19074e(this.f358578g)).postFrameCallbackDelayed(this, 500L);
        }

        /* renamed from: e */
        public void m272617e() {
            this.f358576e.sendEmptyMessage(2);
        }

        /* renamed from: f */
        public final void m272618f() {
            Choreographer choreographer = this.f358578g;
            if (choreographer != null) {
                int i14 = this.f358579h - 1;
                this.f358579h = i14;
                if (i14 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f358575d = -9223372036854775807L;
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 0) {
                m272616c();
                return true;
            }
            if (i14 == 1) {
                m272615b();
                return true;
            }
            if (i14 != 2) {
                return false;
            }
            m272618f();
            return true;
        }
    }

    public C86852k(Context context) {
        c cVarM272591f = m272591f(context);
        this.f358555b = cVarM272591f;
        this.f358556c = cVarM272591f != null ? f.m272613d() : null;
        this.f358564k = -9223372036854775807L;
        this.f358565l = -9223372036854775807L;
        this.f358559f = -1.0f;
        this.f358562i = 1.0f;
        this.f358563j = 0;
    }

    /* renamed from: c */
    public static boolean m272589c(long j14, long j15) {
        return Math.abs(j14 - j15) <= 20000000;
    }

    /* renamed from: e */
    public static long m272590e(long j14, long j15, long j16) {
        long j17;
        long j18 = j15 + (((j14 - j15) / j16) * j16);
        if (j14 <= j18) {
            j17 = j18 - j16;
        } else {
            long j19 = j16 + j18;
            j17 = j18;
            j18 = j19;
        }
        return j18 - j14 < j14 - j17 ? j18 : j17;
    }

    /* renamed from: f */
    public static c m272591f(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            cVarM272611d = C4197k0.f23020a >= 17 ? e.m272611d(applicationContext) : null;
            if (cVarM272611d == null) {
                return d.m272610c(applicationContext);
            }
        }
        return cVarM272611d;
    }

    /* renamed from: b */
    public long m272592b(long j14) {
        long j15;
        if (this.f358569p == -1 || !this.f358554a.m272577e()) {
            j15 = j14;
        } else {
            long jM272573a = this.f358570q + ((long) ((this.f358554a.m272573a() * (this.f358566m - this.f358569p)) / this.f358562i));
            if (m272589c(j14, jM272573a)) {
                j15 = jM272573a;
            } else {
                m272601n();
                j15 = j14;
            }
        }
        this.f358567n = this.f358566m;
        this.f358568o = j15;
        f fVar = this.f358556c;
        if (fVar != null && this.f358564k != -9223372036854775807L) {
            long j16 = fVar.f358575d;
            if (j16 != -9223372036854775807L) {
                return m272590e(j15, j16, this.f358564k) - this.f358565l;
            }
        }
        return j15;
    }

    /* renamed from: d */
    public final void m272593d() {
        Surface surface;
        if (C4197k0.f23020a < 30 || (surface = this.f358558e) == null || this.f358563j == Integer.MIN_VALUE || this.f358561h == 0.0f) {
            return;
        }
        this.f358561h = 0.0f;
        b.m272607a(surface, 0.0f);
    }

    /* renamed from: g */
    public void m272594g(float f14) {
        this.f358559f = f14;
        this.f358554a.m272579g();
        m272604q();
    }

    /* renamed from: h */
    public void m272595h(long j14) {
        long j15 = this.f358567n;
        if (j15 != -1) {
            this.f358569p = j15;
            this.f358570q = this.f358568o;
        }
        this.f358566m++;
        this.f358554a.m272578f(j14 * 1000);
        m272604q();
    }

    /* renamed from: i */
    public void m272596i(float f14) {
        this.f358562i = f14;
        m272601n();
        m272605r(false);
    }

    /* renamed from: j */
    public void m272597j() {
        m272601n();
    }

    /* renamed from: k */
    public void m272598k() {
        this.f358557d = true;
        m272601n();
        if (this.f358555b != null) {
            ((f) C4176a.m19074e(this.f358556c)).m272614a();
            this.f358555b.mo272609b(new c.a() { // from class: z5.j
                @Override // p800z5.C86852k.c.a
                /* renamed from: a */
                public final void mo272587a(Display display) {
                    this.f358553a.m272603p(display);
                }
            });
        }
        m272605r(false);
    }

    /* renamed from: l */
    public void m272599l() {
        this.f358557d = false;
        c cVar = this.f358555b;
        if (cVar != null) {
            cVar.mo272608a();
            ((f) C4176a.m19074e(this.f358556c)).m272617e();
        }
        m272593d();
    }

    /* renamed from: m */
    public void m272600m(Surface surface) {
        if (C4197k0.f23020a >= 17 && a.m272606a(surface)) {
            surface = null;
        }
        if (this.f358558e == surface) {
            return;
        }
        m272593d();
        this.f358558e = surface;
        m272605r(true);
    }

    /* renamed from: n */
    public final void m272601n() {
        this.f358566m = 0L;
        this.f358569p = -1L;
        this.f358567n = -1L;
    }

    /* renamed from: o */
    public void m272602o(int i14) {
        if (this.f358563j == i14) {
            return;
        }
        this.f358563j = i14;
        m272605r(true);
    }

    /* renamed from: p */
    public final void m272603p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            this.f358564k = refreshRate;
            this.f358565l = (refreshRate * 80) / 100;
        } else {
            C4203p.m19342h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f358564k = -9223372036854775807L;
            this.f358565l = -9223372036854775807L;
        }
    }

    /* renamed from: q */
    public final void m272604q() {
        if (C4197k0.f23020a < 30 || this.f358558e == null) {
            return;
        }
        float fM272574b = this.f358554a.m272577e() ? this.f358554a.m272574b() : this.f358559f;
        float f14 = this.f358560g;
        if (fM272574b == f14) {
            return;
        }
        if (fM272574b != -1.0f && f14 != -1.0f) {
            if (Math.abs(fM272574b - this.f358560g) < ((!this.f358554a.m272577e() || this.f358554a.m272576d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fM272574b == -1.0f && this.f358554a.m272575c() < 30) {
            return;
        }
        this.f358560g = fM272574b;
        m272605r(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m272605r(boolean r4) {
        /*
            r3 = this;
            int r0 = androidx.media3.common.util.C4197k0.f23020a
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f358558e
            if (r0 == 0) goto L30
            int r1 = r3.f358563j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f358557d
            if (r1 == 0) goto L21
            float r1 = r3.f358560g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f358562i
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f358561h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            goto L30
        L2b:
            r3.f358561h = r1
            p800z5.C86852k.b.m272607a(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p800z5.C86852k.m272605r(boolean):void");
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$d */
    public static final class d implements c {

        /* renamed from: a */
        public final WindowManager f358571a;

        public d(WindowManager windowManager) {
            this.f358571a = windowManager;
        }

        /* renamed from: c */
        public static c m272610c(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new d(windowManager);
            }
            return null;
        }

        @Override // p800z5.C86852k.c
        /* renamed from: b */
        public void mo272609b(c.a aVar) {
            aVar.mo272587a(this.f358571a.getDefaultDisplay());
        }

        @Override // p800z5.C86852k.c
        /* renamed from: a */
        public void mo272608a() {
        }
    }

    /* compiled from: VideoFrameReleaseHelper.java */
    /* renamed from: z5.k$e */
    public static final class e implements c, DisplayManager.DisplayListener {

        /* renamed from: a */
        public final DisplayManager f358572a;

        /* renamed from: b */
        public c.a f358573b;

        public e(DisplayManager displayManager) {
            this.f358572a = displayManager;
        }

        /* renamed from: d */
        public static c m272611d(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY);
            if (displayManager != null) {
                return new e(displayManager);
            }
            return null;
        }

        @Override // p800z5.C86852k.c
        /* renamed from: a */
        public void mo272608a() {
            this.f358572a.unregisterDisplayListener(this);
            this.f358573b = null;
        }

        @Override // p800z5.C86852k.c
        /* renamed from: b */
        public void mo272609b(c.a aVar) {
            this.f358573b = aVar;
            this.f358572a.registerDisplayListener(this, C4197k0.m19184A());
            aVar.mo272587a(m272612c());
        }

        /* renamed from: c */
        public final Display m272612c() {
            return this.f358572a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i14) {
            c.a aVar = this.f358573b;
            if (aVar == null || i14 != 0) {
                return;
            }
            aVar.mo272587a(m272612c());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i14) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i14) {
        }
    }
}
