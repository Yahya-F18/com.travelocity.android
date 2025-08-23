package p008a6;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4183d0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.GlUtil;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;
import p800z5.InterfaceC86850i;

/* compiled from: SceneRenderer.java */
/* renamed from: a6.h */
/* loaded from: classes.dex */
public final class C0283h implements InterfaceC86850i, InterfaceC0276a {

    /* renamed from: l */
    public int f1324l;

    /* renamed from: m */
    public SurfaceTexture f1325m;

    /* renamed from: p */
    public byte[] f1328p;

    /* renamed from: d */
    public final AtomicBoolean f1316d = new AtomicBoolean();

    /* renamed from: e */
    public final AtomicBoolean f1317e = new AtomicBoolean(true);

    /* renamed from: f */
    public final C0281f f1318f = new C0281f();

    /* renamed from: g */
    public final C0278c f1319g = new C0278c();

    /* renamed from: h */
    public final C4183d0<Long> f1320h = new C4183d0<>();

    /* renamed from: i */
    public final C4183d0<C0279d> f1321i = new C4183d0<>();

    /* renamed from: j */
    public final float[] f1322j = new float[16];

    /* renamed from: k */
    public final float[] f1323k = new float[16];

    /* renamed from: n */
    public volatile int f1326n = 0;

    /* renamed from: o */
    public int f1327o = -1;

    @Override // p008a6.InterfaceC0276a
    /* renamed from: a */
    public void mo782a(long j14, float[] fArr) {
        this.f1319g.m797e(j14, fArr);
    }

    /* renamed from: c */
    public void m819c(float[] fArr, boolean z14) {
        GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            GlUtil.m19036b();
        } catch (GlUtil.GlException e14) {
            C4203p.m19338d("SceneRenderer", "Failed to draw a frame", e14);
        }
        if (this.f1316d.compareAndSet(true, false)) {
            ((SurfaceTexture) C4176a.m19074e(this.f1325m)).updateTexImage();
            try {
                GlUtil.m19036b();
            } catch (GlUtil.GlException e15) {
                C4203p.m19338d("SceneRenderer", "Failed to draw a frame", e15);
            }
            if (this.f1317e.compareAndSet(true, false)) {
                GlUtil.m19045k(this.f1322j);
            }
            long timestamp = this.f1325m.getTimestamp();
            Long lM19117g = this.f1320h.m19117g(timestamp);
            if (lM19117g != null) {
                this.f1319g.m795c(this.f1322j, lM19117g.longValue());
            }
            C0279d c0279dM19120j = this.f1321i.m19120j(timestamp);
            if (c0279dM19120j != null) {
                this.f1318f.m813d(c0279dM19120j);
            }
        }
        Matrix.multiplyMM(this.f1323k, 0, fArr, 0, this.f1322j, 0);
        this.f1318f.m811a(this.f1324l, this.f1323k, z14);
    }

    @Override // p008a6.InterfaceC0276a
    /* renamed from: d */
    public void mo783d() {
        this.f1320h.m19114c();
        this.f1319g.m796d();
        this.f1317e.set(true);
    }

    @Override // p800z5.InterfaceC86850i
    /* renamed from: e */
    public void mo820e(long j14, long j15, C4165a c4165a, MediaFormat mediaFormat) {
        this.f1320h.m19112a(j15, Long.valueOf(j14));
        m823h(c4165a.f22786v, c4165a.f22787w, j15);
    }

    /* renamed from: f */
    public SurfaceTexture m821f() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.m19036b();
            this.f1318f.m812b();
            GlUtil.m19036b();
            this.f1324l = GlUtil.m19040f();
        } catch (GlUtil.GlException e14) {
            C4203p.m19338d("SceneRenderer", "Failed to initialize the renderer", e14);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f1324l);
        this.f1325m = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: a6.g
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f1315d.f1316d.set(true);
            }
        });
        return this.f1325m;
    }

    /* renamed from: g */
    public void m822g(int i14) {
        this.f1326n = i14;
    }

    /* renamed from: h */
    public final void m823h(byte[] bArr, int i14, long j14) {
        byte[] bArr2 = this.f1328p;
        int i15 = this.f1327o;
        this.f1328p = bArr;
        if (i14 == -1) {
            i14 = this.f1326n;
        }
        this.f1327o = i14;
        if (i15 == i14 && Arrays.equals(bArr2, this.f1328p)) {
            return;
        }
        byte[] bArr3 = this.f1328p;
        C0279d c0279dM803a = bArr3 != null ? C0280e.m803a(bArr3, this.f1327o) : null;
        if (c0279dM803a == null || !C0281f.m810c(c0279dM803a)) {
            c0279dM803a = C0279d.m799b(this.f1327o);
        }
        this.f1321i.m19112a(j14, c0279dM803a);
    }
}
