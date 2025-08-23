package androidx.media3.common.util;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.media3.common.util.GlUtil;

/* compiled from: EGLSurfaceTexture.java */
/* renamed from: androidx.media3.common.util.j */
/* loaded from: classes.dex */
public final class RunnableC4194j implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: j */
    public static final int[] f23000j = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: d */
    public final Handler f23001d;

    /* renamed from: e */
    public final int[] f23002e;

    /* renamed from: f */
    public EGLDisplay f23003f;

    /* renamed from: g */
    public EGLContext f23004g;

    /* renamed from: h */
    public EGLSurface f23005h;

    /* renamed from: i */
    public SurfaceTexture f23006i;

    /* compiled from: EGLSurfaceTexture.java */
    /* renamed from: androidx.media3.common.util.j$a */
    public interface a {
    }

    public RunnableC4194j(Handler handler) {
        this(handler, null);
    }

    /* renamed from: a */
    public static EGLConfig m19163a(EGLDisplay eGLDisplay) throws GlUtil.GlException {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f23000j, 0, eGLConfigArr, 0, 1, iArr, 0);
        GlUtil.m19037c(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, C4197k0.m19196G("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* renamed from: b */
    public static EGLContext m19164b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i14) throws GlUtil.GlException {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i14 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        GlUtil.m19037c(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* renamed from: c */
    public static EGLSurface m19165c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i14) throws GlUtil.GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i14 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i14 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            GlUtil.m19037c(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        GlUtil.m19037c(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* renamed from: e */
    public static void m19166e(int[] iArr) throws GlUtil.GlException {
        GLES20.glGenTextures(1, iArr, 0);
        GlUtil.m19036b();
    }

    /* renamed from: f */
    public static EGLDisplay m19167f() throws GlUtil.GlException {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        GlUtil.m19037c(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        GlUtil.m19037c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* renamed from: g */
    public SurfaceTexture m19169g() {
        return (SurfaceTexture) C4176a.m19074e(this.f23006i);
    }

    /* renamed from: h */
    public void m19170h(int i14) throws GlUtil.GlException {
        EGLDisplay eGLDisplayM19167f = m19167f();
        this.f23003f = eGLDisplayM19167f;
        EGLConfig eGLConfigM19163a = m19163a(eGLDisplayM19167f);
        EGLContext eGLContextM19164b = m19164b(this.f23003f, eGLConfigM19163a, i14);
        this.f23004g = eGLContextM19164b;
        this.f23005h = m19165c(this.f23003f, eGLConfigM19163a, eGLContextM19164b, i14);
        m19166e(this.f23002e);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f23002e[0]);
        this.f23006i = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public void m19171i() {
        this.f23001d.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f23006i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f23002e, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f23003f;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f23003f;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f23005h;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f23003f, this.f23005h);
            }
            EGLContext eGLContext = this.f23004g;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f23003f, eGLContext);
            }
            if (C4197k0.f23020a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f23003f;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f23003f);
            }
            this.f23003f = null;
            this.f23004g = null;
            this.f23005h = null;
            this.f23006i = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f23001d.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m19168d();
        SurfaceTexture surfaceTexture = this.f23006i;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public RunnableC4194j(Handler handler, a aVar) {
        this.f23001d = handler;
        this.f23002e = new int[1];
    }

    /* renamed from: d */
    public final void m19168d() {
    }
}
