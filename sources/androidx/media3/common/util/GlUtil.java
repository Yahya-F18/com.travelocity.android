package androidx.media3.common.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class GlUtil {

    /* renamed from: a */
    public static final int[] f22957a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* renamed from: b */
    public static final int[] f22958b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* renamed from: c */
    public static final int[] f22959c = {12445, 13120, 12344, 12344};

    /* renamed from: d */
    public static final int[] f22960d = {12344};

    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    /* renamed from: androidx.media3.common.util.GlUtil$a */
    public static final class C4172a {
        /* renamed from: a */
        public static void m19046a(String str) throws GlException {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12288) {
                return;
            }
            throw new GlException(str + ", error code: 0x" + Integer.toHexString(iEglGetError));
        }

        /* renamed from: b */
        public static EGLContext m19047b(EGLContext eGLContext, EGLDisplay eGLDisplay, int i14, int[] iArr) throws GlException {
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, m19056k(eGLDisplay, iArr), eGLContext, new int[]{12440, i14, 12344}, 0);
            if (eGLContextEglCreateContext != null) {
                GlUtil.m19036b();
                return eGLContextEglCreateContext;
            }
            EGL14.eglTerminate(eGLDisplay);
            throw new GlException("eglCreateContext() failed to create a valid context. The device may not support EGL version " + i14);
        }

        /* renamed from: c */
        public static EGLSurface m19048c(EGLDisplay eGLDisplay, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, m19056k(eGLDisplay, iArr), iArr2, 0);
            m19046a("Error creating a new EGL Pbuffer surface");
            return eGLSurfaceEglCreatePbufferSurface;
        }

        /* renamed from: d */
        public static EGLSurface m19049d(EGLDisplay eGLDisplay, Object obj, int[] iArr, int[] iArr2) throws GlException {
            EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, m19056k(eGLDisplay, iArr), obj, iArr2, 0);
            m19046a("Error creating a new EGL surface");
            return eGLSurfaceEglCreateWindowSurface;
        }

        /* renamed from: e */
        public static void m19050e(EGLDisplay eGLDisplay, EGLContext eGLContext) throws GlException {
            if (eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            m19046a("Error releasing context");
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                m19046a("Error destroying context");
            }
            EGL14.eglReleaseThread();
            m19046a("Error releasing thread");
            EGL14.eglTerminate(eGLDisplay);
            m19046a("Error terminating display");
        }

        /* renamed from: f */
        public static void m19051f(EGLDisplay eGLDisplay, EGLSurface eGLSurface) throws GlException {
            if (eGLDisplay == null || eGLSurface == null || EGL14.eglGetCurrentSurface(12377) == EGL14.EGL_NO_SURFACE) {
                return;
            }
            EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            m19046a("Error destroying surface");
        }

        /* renamed from: g */
        public static void m19052g(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i14, int i15, int i16) throws GlException {
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            m19046a("Error making context current");
            GlUtil.m19041g(i14, i15, i16);
        }

        /* renamed from: h */
        public static int m19053h() throws GlException {
            int[] iArr = new int[1];
            EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
            GlUtil.m19036b();
            return iArr[0];
        }

        /* renamed from: i */
        public static EGLContext m19054i() {
            return EGL14.eglGetCurrentContext();
        }

        /* renamed from: j */
        public static EGLDisplay m19055j() throws GlException {
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            GlUtil.m19037c(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
            GlUtil.m19037c(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
            GlUtil.m19036b();
            return eGLDisplayEglGetDisplay;
        }

        /* renamed from: k */
        private static EGLConfig m19056k(EGLDisplay eGLDisplay, int[] iArr) throws GlException {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                return eGLConfigArr[0];
            }
            throw new GlException("eglChooseConfig failed.");
        }

        /* renamed from: l */
        public static boolean m19057l(String str) {
            String strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
    }

    /* renamed from: a */
    public static void m19035a(int i14, int i15) throws GlException {
        GLES20.glBindTexture(i14, i15);
        m19036b();
        GLES20.glTexParameteri(i14, 10240, 9729);
        m19036b();
        GLES20.glTexParameteri(i14, 10241, 9729);
        m19036b();
        GLES20.glTexParameteri(i14, 10242, 33071);
        m19036b();
        GLES20.glTexParameteri(i14, 10243, 33071);
        m19036b();
    }

    /* renamed from: b */
    public static void m19036b() throws GlException {
        StringBuilder sb4 = new StringBuilder();
        boolean z14 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z14) {
                sb4.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb4.append("glError: ");
            sb4.append(strGluErrorString);
            z14 = true;
        }
        if (z14) {
            throw new GlException(sb4.toString());
        }
    }

    /* renamed from: c */
    public static void m19037c(boolean z14, String str) throws GlException {
        if (!z14) {
            throw new GlException(str);
        }
    }

    /* renamed from: d */
    public static FloatBuffer m19038d(int i14) {
        return ByteBuffer.allocateDirect(i14 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* renamed from: e */
    public static FloatBuffer m19039e(float[] fArr) {
        return (FloatBuffer) m19038d(fArr.length).put(fArr).flip();
    }

    /* renamed from: f */
    public static int m19040f() throws GlException {
        int iM19042h = m19042h();
        m19035a(36197, iM19042h);
        return iM19042h;
    }

    /* renamed from: g */
    public static void m19041g(int i14, int i15, int i16) throws GlException {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i14) {
            GLES20.glBindFramebuffer(36160, i14);
        }
        m19036b();
        GLES20.glViewport(0, 0, i15, i16);
        m19036b();
    }

    /* renamed from: h */
    public static int m19042h() throws GlException {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m19036b();
        return iArr[0];
    }

    /* renamed from: i */
    public static boolean m19043i(Context context) {
        int i14 = C4197k0.f23020a;
        if (i14 < 24) {
            return false;
        }
        if (i14 < 26 && ("samsung".equals(C4197k0.f23022c) || "XT1650".equals(C4197k0.f23023d))) {
            return false;
        }
        if (i14 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return C4172a.m19057l("EGL_EXT_protected_content");
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m19044j() {
        return C4197k0.f23020a >= 17 && C4172a.m19057l("EGL_KHR_surfaceless_context");
    }

    /* renamed from: k */
    public static void m19045k(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
