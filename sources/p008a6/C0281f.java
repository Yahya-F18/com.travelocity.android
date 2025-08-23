package p008a6;

import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.C4196k;
import androidx.media3.common.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p008a6.C0279d;

/* compiled from: ProjectionRenderer.java */
/* renamed from: a6.f */
/* loaded from: classes.dex */
public final class C0281f {

    /* renamed from: j */
    public static final float[] f1297j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: k */
    public static final float[] f1298k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: l */
    public static final float[] f1299l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: m */
    public static final float[] f1300m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: n */
    public static final float[] f1301n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: a */
    public int f1302a;

    /* renamed from: b */
    public a f1303b;

    /* renamed from: c */
    public a f1304c;

    /* renamed from: d */
    public C4196k f1305d;

    /* renamed from: e */
    public int f1306e;

    /* renamed from: f */
    public int f1307f;

    /* renamed from: g */
    public int f1308g;

    /* renamed from: h */
    public int f1309h;

    /* renamed from: i */
    public int f1310i;

    /* compiled from: ProjectionRenderer.java */
    /* renamed from: a6.f$a */
    public static class a {

        /* renamed from: a */
        public final int f1311a;

        /* renamed from: b */
        public final FloatBuffer f1312b;

        /* renamed from: c */
        public final FloatBuffer f1313c;

        /* renamed from: d */
        public final int f1314d;

        public a(C0279d.b bVar) {
            this.f1311a = bVar.m802a();
            this.f1312b = GlUtil.m19039e(bVar.f1295c);
            this.f1313c = GlUtil.m19039e(bVar.f1296d);
            int i14 = bVar.f1294b;
            if (i14 == 1) {
                this.f1314d = 5;
            } else if (i14 != 2) {
                this.f1314d = 4;
            } else {
                this.f1314d = 6;
            }
        }
    }

    /* renamed from: c */
    public static boolean m810c(C0279d c0279d) {
        C0279d.a aVar = c0279d.f1288a;
        C0279d.a aVar2 = c0279d.f1289b;
        return aVar.m801b() == 1 && aVar.m800a(0).f1293a == 0 && aVar2.m801b() == 1 && aVar2.m800a(0).f1293a == 0;
    }

    /* renamed from: a */
    public void m811a(int i14, float[] fArr, boolean z14) {
        a aVar = z14 ? this.f1304c : this.f1303b;
        if (aVar == null) {
            return;
        }
        int i15 = this.f1302a;
        GLES20.glUniformMatrix3fv(this.f1307f, 1, false, i15 == 1 ? z14 ? f1299l : f1298k : i15 == 2 ? z14 ? f1301n : f1300m : f1297j, 0);
        GLES20.glUniformMatrix4fv(this.f1306e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i14);
        GLES20.glUniform1i(this.f1310i, 0);
        try {
            GlUtil.m19036b();
        } catch (GlUtil.GlException e14) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e14);
        }
        GLES20.glVertexAttribPointer(this.f1308g, 3, 5126, false, 12, (Buffer) aVar.f1312b);
        try {
            GlUtil.m19036b();
        } catch (GlUtil.GlException e15) {
            Log.e("ProjectionRenderer", "Failed to load position data", e15);
        }
        GLES20.glVertexAttribPointer(this.f1309h, 2, 5126, false, 8, (Buffer) aVar.f1313c);
        try {
            GlUtil.m19036b();
        } catch (GlUtil.GlException e16) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e16);
        }
        GLES20.glDrawArrays(aVar.f1314d, 0, aVar.f1311a);
        try {
            GlUtil.m19036b();
        } catch (GlUtil.GlException e17) {
            Log.e("ProjectionRenderer", "Failed to render", e17);
        }
    }

    /* renamed from: b */
    public void m812b() {
        try {
            C4196k c4196k = new C4196k("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f1305d = c4196k;
            this.f1306e = c4196k.m19181j("uMvpMatrix");
            this.f1307f = this.f1305d.m19181j("uTexMatrix");
            this.f1308g = this.f1305d.m19179e("aPosition");
            this.f1309h = this.f1305d.m19179e("aTexCoords");
            this.f1310i = this.f1305d.m19181j("uTexture");
        } catch (GlUtil.GlException e14) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e14);
        }
    }

    /* renamed from: d */
    public void m813d(C0279d c0279d) {
        if (m810c(c0279d)) {
            this.f1302a = c0279d.f1290c;
            a aVar = new a(c0279d.f1288a.m800a(0));
            this.f1303b = aVar;
            if (!c0279d.f1291d) {
                aVar = new a(c0279d.f1289b.m800a(0));
            }
            this.f1304c = aVar;
        }
    }
}
