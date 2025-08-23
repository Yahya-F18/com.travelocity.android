package androidx.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4196k;
import androidx.media3.common.util.GlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import okhttp3.internal.http2.Http2;
import p399l5.C42995g;
import p800z5.InterfaceC86849h;

/* loaded from: classes.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements InterfaceC86849h {

    /* renamed from: e */
    public static final /* synthetic */ int f24853e = 0;

    /* renamed from: d */
    public final C4469a f24854d;

    /* renamed from: androidx.media3.exoplayer.video.VideoDecoderGLSurfaceView$a */
    public static final class C4469a implements GLSurfaceView.Renderer {

        /* renamed from: n */
        public static final float[] f24855n = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* renamed from: o */
        public static final float[] f24856o = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: p */
        public static final float[] f24857p = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* renamed from: q */
        public static final String[] f24858q = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: r */
        public static final FloatBuffer f24859r = GlUtil.m19039e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: d */
        public final GLSurfaceView f24860d;

        /* renamed from: e */
        public final int[] f24861e = new int[3];

        /* renamed from: f */
        public final int[] f24862f = new int[3];

        /* renamed from: g */
        public final int[] f24863g = new int[3];

        /* renamed from: h */
        public final int[] f24864h = new int[3];

        /* renamed from: i */
        public final AtomicReference<C42995g> f24865i = new AtomicReference<>();

        /* renamed from: j */
        public final FloatBuffer[] f24866j = new FloatBuffer[3];

        /* renamed from: k */
        public C4196k f24867k;

        /* renamed from: l */
        public int f24868l;

        /* renamed from: m */
        public C42995g f24869m;

        public C4469a(GLSurfaceView gLSurfaceView) {
            this.f24860d = gLSurfaceView;
            for (int i14 = 0; i14 < 3; i14++) {
                int[] iArr = this.f24863g;
                this.f24864h[i14] = -1;
                iArr[i14] = -1;
            }
        }

        /* renamed from: a */
        public void m21411a(C42995g c42995g) {
            C42995g andSet = this.f24865i.getAndSet(c42995g);
            if (andSet != null) {
                andSet.mo135597y();
            }
            this.f24860d.requestRender();
        }

        /* renamed from: b */
        public final void m21412b() {
            try {
                GLES20.glGenTextures(3, this.f24861e, 0);
                for (int i14 = 0; i14 < 3; i14++) {
                    GLES20.glUniform1i(this.f24867k.m19181j(f24858q[i14]), i14);
                    GLES20.glActiveTexture(33984 + i14);
                    GlUtil.m19035a(3553, this.f24861e[i14]);
                }
                GlUtil.m19036b();
            } catch (GlUtil.GlException e14) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e14);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            C42995g andSet = this.f24865i.getAndSet(null);
            if (andSet == null && this.f24869m == null) {
                return;
            }
            if (andSet != null) {
                C42995g c42995g = this.f24869m;
                if (c42995g != null) {
                    c42995g.mo135597y();
                }
                this.f24869m = andSet;
            }
            C42995g c42995g2 = (C42995g) C4176a.m19074e(this.f24869m);
            float[] fArr = f24856o;
            int i14 = c42995g2.f171400l;
            if (i14 == 1) {
                fArr = f24855n;
            } else if (i14 == 3) {
                fArr = f24857p;
            }
            GLES20.glUniformMatrix3fv(this.f24868l, 1, false, fArr, 0);
            int[] iArr = (int[]) C4176a.m19074e(c42995g2.f171399k);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) C4176a.m19074e(c42995g2.f171398j);
            int i15 = 0;
            while (i15 < 3) {
                int i16 = i15 == 0 ? c42995g2.f171397i : (c42995g2.f171397i + 1) / 2;
                GLES20.glActiveTexture(33984 + i15);
                GLES20.glBindTexture(3553, this.f24861e[i15]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i15], i16, 0, 6409, 5121, byteBufferArr[i15]);
                i15++;
            }
            int i17 = c42995g2.f171396h;
            int i18 = (i17 + 1) / 2;
            int[] iArr2 = {i17, i18, i18};
            for (int i19 = 0; i19 < 3; i19++) {
                if (this.f24863g[i19] != iArr2[i19] || this.f24864h[i19] != iArr[i19]) {
                    C4176a.m19076g(iArr[i19] != 0);
                    float f14 = iArr2[i19] / iArr[i19];
                    this.f24866j[i19] = GlUtil.m19039e(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f14, 0.0f, f14, 1.0f});
                    GLES20.glVertexAttribPointer(this.f24862f[i19], 2, 5126, false, 0, (Buffer) this.f24866j[i19]);
                    this.f24863g[i19] = iArr2[i19];
                    this.f24864h[i19] = iArr[i19];
                }
            }
            GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.m19036b();
            } catch (GlUtil.GlException e14) {
                Log.e("VideoDecoderGLSV", "Failed to draw a frame", e14);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i14, int i15) {
            GLES20.glViewport(0, 0, i14, i15);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                C4196k c4196k = new C4196k("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f24867k = c4196k;
                GLES20.glVertexAttribPointer(c4196k.m19179e("in_pos"), 2, 5126, false, 0, (Buffer) f24859r);
                this.f24862f[0] = this.f24867k.m19179e("in_tc_y");
                this.f24862f[1] = this.f24867k.m19179e("in_tc_u");
                this.f24862f[2] = this.f24867k.m19179e("in_tc_v");
                this.f24868l = this.f24867k.m19181j("mColorConversion");
                GlUtil.m19036b();
                m21412b();
                GlUtil.m19036b();
            } catch (GlUtil.GlException e14) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e14);
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(C42995g c42995g) {
        this.f24854d.m21411a(c42995g);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4469a c4469a = new C4469a(this);
        this.f24854d = c4469a;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(c4469a);
        setRenderMode(0);
    }

    @Deprecated
    public InterfaceC86849h getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
