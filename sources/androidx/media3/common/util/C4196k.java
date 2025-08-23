package androidx.media3.common.util;

import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: GlProgram.java */
/* renamed from: androidx.media3.common.util.k */
/* loaded from: classes.dex */
public final class C4196k {

    /* renamed from: a */
    public final int f23008a;

    /* renamed from: b */
    public final a[] f23009b;

    /* renamed from: c */
    public final b[] f23010c;

    /* renamed from: d */
    public final Map<String, a> f23011d;

    /* renamed from: e */
    public final Map<String, b> f23012e;

    /* compiled from: GlProgram.java */
    /* renamed from: androidx.media3.common.util.k$a */
    public static final class a {

        /* renamed from: a */
        public final String f23013a;

        /* renamed from: b */
        public final int f23014b;

        public a(String str, int i14) {
            this.f23013a = str;
            this.f23014b = i14;
        }

        /* renamed from: a */
        public static a m19182a(int i14, int i15) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i14, 35722, iArr, 0);
            int i16 = iArr[0];
            byte[] bArr = new byte[i16];
            GLES20.glGetActiveAttrib(i14, i15, i16, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C4196k.m19177h(bArr));
            return new a(str, C4196k.m19176f(i14, str));
        }
    }

    /* compiled from: GlProgram.java */
    /* renamed from: androidx.media3.common.util.k$b */
    public static final class b {

        /* renamed from: a */
        public final String f23015a;

        /* renamed from: b */
        public final int f23016b;

        /* renamed from: c */
        public final int f23017c;

        /* renamed from: d */
        public final float[] f23018d = new float[16];

        /* renamed from: e */
        public final int[] f23019e = new int[4];

        public b(String str, int i14, int i15) {
            this.f23015a = str;
            this.f23016b = i14;
            this.f23017c = i15;
        }

        /* renamed from: a */
        public static b m19183a(int i14, int i15) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i14, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i16 = iArr[0];
            byte[] bArr = new byte[i16];
            GLES20.glGetActiveUniform(i14, i15, i16, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C4196k.m19177h(bArr));
            return new b(str, C4196k.m19178i(i14, str), iArr2[0]);
        }
    }

    public C4196k(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f23008a = iGlCreateProgram;
        GlUtil.m19036b();
        m19175d(iGlCreateProgram, 35633, str);
        m19175d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.m19037c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f23011d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f23009b = new a[iArr2[0]];
        for (int i14 = 0; i14 < iArr2[0]; i14++) {
            a aVarM19182a = a.m19182a(this.f23008a, i14);
            this.f23009b[i14] = aVarM19182a;
            this.f23011d.put(aVarM19182a.f23013a, aVarM19182a);
        }
        this.f23012e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f23008a, 35718, iArr3, 0);
        this.f23010c = new b[iArr3[0]];
        for (int i15 = 0; i15 < iArr3[0]; i15++) {
            b bVarM19183a = b.m19183a(this.f23008a, i15);
            this.f23010c[i15] = bVarM19183a;
            this.f23012e.put(bVarM19183a.f23015a, bVarM19183a);
        }
        GlUtil.m19036b();
    }

    /* renamed from: d */
    public static void m19175d(int i14, int i15, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i15);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.m19037c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i14, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.m19036b();
    }

    /* renamed from: f */
    public static int m19176f(int i14, String str) {
        return GLES20.glGetAttribLocation(i14, str);
    }

    /* renamed from: h */
    public static int m19177h(byte[] bArr) {
        for (int i14 = 0; i14 < bArr.length; i14++) {
            if (bArr[i14] == 0) {
                return i14;
            }
        }
        return bArr.length;
    }

    /* renamed from: i */
    public static int m19178i(int i14, String str) {
        return GLES20.glGetUniformLocation(i14, str);
    }

    /* renamed from: e */
    public int m19179e(String str) throws GlUtil.GlException {
        int iM19180g = m19180g(str);
        GLES20.glEnableVertexAttribArray(iM19180g);
        GlUtil.m19036b();
        return iM19180g;
    }

    /* renamed from: g */
    public final int m19180g(String str) {
        return m19176f(this.f23008a, str);
    }

    /* renamed from: j */
    public int m19181j(String str) {
        return m19178i(this.f23008a, str);
    }
}
