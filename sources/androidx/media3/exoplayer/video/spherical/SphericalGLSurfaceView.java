package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.GlUtil;
import androidx.media3.exoplayer.video.spherical.C4479a;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.exoplayer.video.spherical.ViewOnTouchListenerC4480b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p008a6.C0283h;
import p008a6.InterfaceC0276a;
import p800z5.InterfaceC86850i;

/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: p */
    public static final /* synthetic */ int f24975p = 0;

    /* renamed from: d */
    public final CopyOnWriteArrayList<InterfaceC4478b> f24976d;

    /* renamed from: e */
    public final SensorManager f24977e;

    /* renamed from: f */
    public final Sensor f24978f;

    /* renamed from: g */
    public final C4479a f24979g;

    /* renamed from: h */
    public final Handler f24980h;

    /* renamed from: i */
    public final ViewOnTouchListenerC4480b f24981i;

    /* renamed from: j */
    public final C0283h f24982j;

    /* renamed from: k */
    public SurfaceTexture f24983k;

    /* renamed from: l */
    public Surface f24984l;

    /* renamed from: m */
    public boolean f24985m;

    /* renamed from: n */
    public boolean f24986n;

    /* renamed from: o */
    public boolean f24987o;

    /* renamed from: androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView$a */
    public final class C4477a implements GLSurfaceView.Renderer, ViewOnTouchListenerC4480b.a, C4479a.a {

        /* renamed from: d */
        public final C0283h f24988d;

        /* renamed from: g */
        public final float[] f24991g;

        /* renamed from: h */
        public final float[] f24992h;

        /* renamed from: i */
        public final float[] f24993i;

        /* renamed from: j */
        public float f24994j;

        /* renamed from: k */
        public float f24995k;

        /* renamed from: e */
        public final float[] f24989e = new float[16];

        /* renamed from: f */
        public final float[] f24990f = new float[16];

        /* renamed from: l */
        public final float[] f24996l = new float[16];

        /* renamed from: m */
        public final float[] f24997m = new float[16];

        public C4477a(C0283h c0283h) {
            float[] fArr = new float[16];
            this.f24991g = fArr;
            float[] fArr2 = new float[16];
            this.f24992h = fArr2;
            float[] fArr3 = new float[16];
            this.f24993i = fArr3;
            this.f24988d = c0283h;
            GlUtil.m19045k(fArr);
            GlUtil.m19045k(fArr2);
            GlUtil.m19045k(fArr3);
            this.f24995k = 3.1415927f;
        }

        @Override // androidx.media3.exoplayer.video.spherical.C4479a.a
        /* renamed from: a */
        public synchronized void mo21581a(float[] fArr, float f14) {
            float[] fArr2 = this.f24991g;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f24995k = -f14;
            m21584d();
        }

        @Override // androidx.media3.exoplayer.video.spherical.ViewOnTouchListenerC4480b.a
        /* renamed from: b */
        public synchronized void mo21582b(PointF pointF) {
            this.f24994j = pointF.y;
            m21584d();
            Matrix.setRotateM(this.f24993i, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        /* renamed from: c */
        public final float m21583c(float f14) {
            if (f14 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f14)) * 2.0d);
            }
            return 90.0f;
        }

        /* renamed from: d */
        public final void m21584d() {
            Matrix.setRotateM(this.f24992h, 0, -this.f24994j, (float) Math.cos(this.f24995k), (float) Math.sin(this.f24995k), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f24997m, 0, this.f24991g, 0, this.f24993i, 0);
                Matrix.multiplyMM(this.f24996l, 0, this.f24992h, 0, this.f24997m, 0);
            }
            Matrix.multiplyMM(this.f24990f, 0, this.f24989e, 0, this.f24996l, 0);
            this.f24988d.m819c(this.f24990f, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.ViewOnTouchListenerC4480b.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i14, int i15) {
            GLES20.glViewport(0, 0, i14, i15);
            float f14 = i14 / i15;
            Matrix.perspectiveM(this.f24989e, 0, m21583c(f14), f14, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m21578e(this.f24988d.m821f());
        }
    }

    /* renamed from: androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView$b */
    public interface InterfaceC4478b {
        /* renamed from: A */
        void mo21023A(Surface surface);

        /* renamed from: B */
        void mo21024B(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21573a(SphericalGLSurfaceView sphericalGLSurfaceView) {
        Surface surface = sphericalGLSurfaceView.f24984l;
        if (surface != null) {
            Iterator<InterfaceC4478b> it = sphericalGLSurfaceView.f24976d.iterator();
            while (it.hasNext()) {
                it.next().mo21023A(surface);
            }
        }
        m21576f(sphericalGLSurfaceView.f24983k, surface);
        sphericalGLSurfaceView.f24983k = null;
        sphericalGLSurfaceView.f24984l = null;
    }

    /* renamed from: b */
    public static /* synthetic */ void m21574b(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.f24983k;
        Surface surface = sphericalGLSurfaceView.f24984l;
        Surface surface2 = new Surface(surfaceTexture);
        sphericalGLSurfaceView.f24983k = surfaceTexture;
        sphericalGLSurfaceView.f24984l = surface2;
        Iterator<InterfaceC4478b> it = sphericalGLSurfaceView.f24976d.iterator();
        while (it.hasNext()) {
            it.next().mo21024B(surface2);
        }
        m21576f(surfaceTexture2, surface);
    }

    /* renamed from: f */
    public static void m21576f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* renamed from: d */
    public void m21577d(InterfaceC4478b interfaceC4478b) {
        this.f24976d.add(interfaceC4478b);
    }

    /* renamed from: e */
    public final void m21578e(final SurfaceTexture surfaceTexture) {
        this.f24980h.post(new Runnable() { // from class: a6.j
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m21574b(this.f1330d, surfaceTexture);
            }
        });
    }

    /* renamed from: g */
    public void m21579g(InterfaceC4478b interfaceC4478b) {
        this.f24976d.remove(interfaceC4478b);
    }

    public InterfaceC0276a getCameraMotionListener() {
        return this.f24982j;
    }

    public InterfaceC86850i getVideoFrameMetadataListener() {
        return this.f24982j;
    }

    public Surface getVideoSurface() {
        return this.f24984l;
    }

    /* renamed from: h */
    public final void m21580h() {
        boolean z14 = this.f24985m && this.f24986n;
        Sensor sensor = this.f24978f;
        if (sensor == null || z14 == this.f24987o) {
            return;
        }
        if (z14) {
            this.f24977e.registerListener(this.f24979g, sensor, 0);
        } else {
            this.f24977e.unregisterListener(this.f24979g);
        }
        this.f24987o = z14;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f24980h.post(new Runnable() { // from class: a6.i
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m21573a(this.f1329d);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f24986n = false;
        m21580h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f24986n = true;
        m21580h();
    }

    public void setDefaultStereoMode(int i14) {
        this.f24982j.m822g(i14);
    }

    public void setUseSensorRotation(boolean z14) {
        this.f24985m = z14;
        m21580h();
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24976d = new CopyOnWriteArrayList<>();
        this.f24980h = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C4176a.m19074e(context.getSystemService("sensor"));
        this.f24977e = sensorManager;
        Sensor defaultSensor = C4197k0.f23020a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f24978f = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C0283h c0283h = new C0283h();
        this.f24982j = c0283h;
        C4477a c4477a = new C4477a(c0283h);
        ViewOnTouchListenerC4480b viewOnTouchListenerC4480b = new ViewOnTouchListenerC4480b(context, c4477a, 25.0f);
        this.f24981i = viewOnTouchListenerC4480b;
        this.f24979g = new C4479a(((WindowManager) C4176a.m19074e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), viewOnTouchListenerC4480b, c4477a);
        this.f24985m = true;
        setEGLContextClientVersion(2);
        setRenderer(c4477a);
        setOnTouchListener(viewOnTouchListenerC4480b);
    }
}
