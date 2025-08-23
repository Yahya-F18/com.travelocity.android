package p052c3;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.util.ArrayList;

/* compiled from: PathParser.java */
/* renamed from: c3.e */
/* loaded from: classes.dex */
public final class C7444e {

    /* compiled from: PathParser.java */
    /* renamed from: c3.e$a */
    public static class a {

        /* renamed from: a */
        public int f38457a;

        /* renamed from: b */
        public boolean f38458b;
    }

    /* renamed from: a */
    public static void m31288a(ArrayList<b> arrayList, char c14, float[] fArr) {
        arrayList.add(new b(c14, fArr));
    }

    /* renamed from: b */
    public static boolean m31289b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i14 = 0; i14 < bVarArr.length; i14++) {
            if (bVarArr[i14].f38459a != bVarArr2[i14].f38459a || bVarArr[i14].f38460b.length != bVarArr2[i14].f38460b.length) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static float[] m31290c(float[] fArr, int i14, int i15) {
        if (i14 > i15) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i14 < 0 || i14 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i16 = i15 - i14;
        int iMin = Math.min(i16, length - i14);
        float[] fArr2 = new float[i16];
        System.arraycopy(fArr, i14, fArr2, 0, iMin);
        return fArr2;
    }

    @NonNull
    /* renamed from: d */
    public static b[] m31291d(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        int i15 = 1;
        while (i15 < str.length()) {
            int iM31296i = m31296i(str, i15);
            String strTrim = str.substring(i14, iM31296i).trim();
            if (!strTrim.isEmpty()) {
                m31288a(arrayList, strTrim.charAt(0), m31295h(strTrim));
            }
            i14 = iM31296i;
            i15 = iM31296i + 1;
        }
        if (i15 - i14 == 1 && i14 < str.length()) {
            m31288a(arrayList, str.charAt(i14), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    @NonNull
    /* renamed from: e */
    public static Path m31292e(@NonNull String str) {
        Path path = new Path();
        try {
            b.m31306h(m31291d(str), path);
            return path;
        } catch (RuntimeException e14) {
            throw new RuntimeException("Error in parsing " + str, e14);
        }
    }

    @NonNull
    /* renamed from: f */
    public static b[] m31293f(@NonNull b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i14 = 0; i14 < bVarArr.length; i14++) {
            bVarArr2[i14] = new b(bVarArr[i14]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m31294g(java.lang.String r8, int r9, p052c3.C7444e.a r10) {
        /*
            r0 = 0
            r10.f38458b = r0
            r1 = r9
            r2 = r0
            r3 = r2
            r4 = r3
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = r0
            r3 = r7
            goto L36
        L27:
            r10.f38458b = r7
        L29:
            r2 = r0
            r4 = r7
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.f38458b = r7
            goto L29
        L33:
            r2 = r0
            goto L36
        L35:
            r2 = r7
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.f38457a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p052c3.C7444e.m31294g(java.lang.String, int, c3.e$a):void");
    }

    /* renamed from: h */
    public static float[] m31295h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i14 = 1;
            int i15 = 0;
            while (i14 < length) {
                m31294g(str, i14, aVar);
                int i16 = aVar.f38457a;
                if (i14 < i16) {
                    fArr[i15] = Float.parseFloat(str.substring(i14, i16));
                    i15++;
                }
                i14 = aVar.f38458b ? i16 : i16 + 1;
            }
            return m31290c(fArr, 0, i15);
        } catch (NumberFormatException e14) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e14);
        }
    }

    /* renamed from: i */
    public static int m31296i(String str, int i14) {
        while (i14 < str.length()) {
            char cCharAt = str.charAt(i14);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i14++;
        }
        return i14;
    }

    /* renamed from: j */
    public static void m31297j(@NonNull b[] bVarArr, @NonNull Path path) {
        float[] fArr = new float[6];
        char c14 = 'm';
        for (b bVar : bVarArr) {
            b.m31303e(path, fArr, c14, bVar.f38459a, bVar.f38460b);
            c14 = bVar.f38459a;
        }
    }

    /* renamed from: k */
    public static void m31298k(@NonNull b[] bVarArr, @NonNull b[] bVarArr2) {
        for (int i14 = 0; i14 < bVarArr2.length; i14++) {
            bVarArr[i14].f38459a = bVarArr2[i14].f38459a;
            for (int i15 = 0; i15 < bVarArr2[i14].f38460b.length; i15++) {
                bVarArr[i14].f38460b[i15] = bVarArr2[i14].f38460b[i15];
            }
        }
    }

    /* compiled from: PathParser.java */
    /* renamed from: c3.e$b */
    public static class b {

        /* renamed from: a */
        public char f38459a;

        /* renamed from: b */
        public final float[] f38460b;

        public b(char c14, float[] fArr) {
            this.f38459a = c14;
            this.f38460b = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: e */
        public static void m31303e(Path path, float[] fArr, char c14, char c15, float[] fArr2) {
            int i14;
            int i15;
            boolean z14;
            boolean z15;
            char c16;
            char c17;
            int i16;
            float f14;
            boolean z16;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            boolean z17;
            float f24;
            float f25;
            float f26;
            float f27;
            float f28;
            float f29;
            float f34;
            float f35;
            float f36;
            float f37;
            Path path2 = path;
            boolean z18 = false;
            float f38 = fArr[0];
            boolean z19 = true;
            float f39 = fArr[1];
            char c18 = 2;
            float f44 = fArr[2];
            char c19 = 3;
            float f45 = fArr[3];
            float f46 = fArr[4];
            float f47 = fArr[5];
            switch (c15) {
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 'a':
                    i14 = 7;
                    i15 = i14;
                    break;
                case 'C':
                case 'c':
                    i14 = 6;
                    i15 = i14;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i15 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i15 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i15 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f46, f47);
                    f38 = f46;
                    f44 = f38;
                    f39 = f47;
                    f45 = f39;
                    i15 = 2;
                    break;
            }
            float f48 = f38;
            float f49 = f39;
            float f54 = f46;
            float f55 = f47;
            int i17 = 0;
            char c24 = c14;
            while (i17 < fArr2.length) {
                if (c15 == 'A') {
                    float f56 = f48;
                    float f57 = f49;
                    z14 = z18;
                    z15 = z19;
                    c16 = c18;
                    c17 = c19;
                    i16 = i17;
                    int i18 = i16 + 5;
                    float f58 = fArr2[i18];
                    int i19 = i16 + 6;
                    float f59 = fArr2[i19];
                    float f64 = fArr2[i16];
                    float f65 = fArr2[i16 + 1];
                    float f66 = fArr2[i16 + 2];
                    if (fArr2[i16 + 3] != 0.0f) {
                        f14 = 0.0f;
                        z16 = z15;
                    } else {
                        f14 = 0.0f;
                        z16 = z14;
                    }
                    m31305g(path, f56, f57, f58, f59, f64, f65, f66, z16, fArr2[i16 + 4] != f14 ? z15 : z14);
                    f44 = fArr2[i18];
                    f48 = f44;
                    f45 = fArr2[i19];
                    f49 = f45;
                } else if (c15 == 'C') {
                    z14 = z18;
                    z15 = z19;
                    c16 = c18;
                    c17 = c19;
                    i16 = i17;
                    int i24 = i16 + 2;
                    int i25 = i16 + 3;
                    int i26 = i16 + 4;
                    int i27 = i16 + 5;
                    path2.cubicTo(fArr2[i16], fArr2[i16 + 1], fArr2[i24], fArr2[i25], fArr2[i26], fArr2[i27]);
                    float f67 = fArr2[i26];
                    float f68 = fArr2[i27];
                    float f69 = fArr2[i24];
                    float f74 = fArr2[i25];
                    f48 = f67;
                    f49 = f68;
                    f45 = f74;
                    f44 = f69;
                } else if (c15 != 'H') {
                    if (c15 != 'Q') {
                        z14 = z18;
                        if (c15 == 'V') {
                            z15 = z19;
                            c16 = c18;
                            c17 = c19;
                            i16 = i17;
                            path2.lineTo(f48, fArr2[i16]);
                            f17 = fArr2[i16];
                        } else if (c15 != 'a') {
                            if (c15 != 'c') {
                                z15 = z19;
                                if (c15 != 'h') {
                                    if (c15 != 'q') {
                                        c16 = c18;
                                        if (c15 != 'v') {
                                            if (c15 != 'L') {
                                                if (c15 != 'M') {
                                                    c17 = c19;
                                                    if (c15 == 'S') {
                                                        if (c24 == 'c' || c24 == 's' || c24 == 'C' || c24 == 'S') {
                                                            f48 = (f48 * 2.0f) - f44;
                                                            f49 = (f49 * 2.0f) - f45;
                                                        }
                                                        float f75 = f48;
                                                        float f76 = f49;
                                                        int i28 = i17 + 1;
                                                        int i29 = i17 + 2;
                                                        int i34 = i17 + 3;
                                                        path2.cubicTo(f75, f76, fArr2[i17], fArr2[i28], fArr2[i29], fArr2[i34]);
                                                        f15 = fArr2[i17];
                                                        f16 = fArr2[i28];
                                                        f48 = fArr2[i29];
                                                        f49 = fArr2[i34];
                                                        i16 = i17;
                                                    } else if (c15 == 'T') {
                                                        if (c24 == 'q' || c24 == 't' || c24 == 'Q' || c24 == 'T') {
                                                            f48 = (f48 * 2.0f) - f44;
                                                            f49 = (f49 * 2.0f) - f45;
                                                        }
                                                        int i35 = i17 + 1;
                                                        path2.quadTo(f48, f49, fArr2[i17], fArr2[i35]);
                                                        float f77 = fArr2[i17];
                                                        f17 = fArr2[i35];
                                                        f44 = f48;
                                                        f45 = f49;
                                                        i16 = i17;
                                                        f48 = f77;
                                                    } else if (c15 == 'l') {
                                                        int i36 = i17 + 1;
                                                        path2.rLineTo(fArr2[i17], fArr2[i36]);
                                                        f48 += fArr2[i17];
                                                        f27 = fArr2[i36];
                                                    } else if (c15 == 'm') {
                                                        float f78 = fArr2[i17];
                                                        f48 += f78;
                                                        float f79 = fArr2[i17 + 1];
                                                        f49 += f79;
                                                        if (i17 > 0) {
                                                            path2.rLineTo(f78, f79);
                                                        } else {
                                                            path2.rMoveTo(f78, f79);
                                                            f54 = f48;
                                                        }
                                                    } else if (c15 == 's') {
                                                        if (c24 == 'c' || c24 == 's' || c24 == 'C' || c24 == 'S') {
                                                            f34 = f49 - f45;
                                                            f35 = f48 - f44;
                                                        } else {
                                                            f35 = 0.0f;
                                                            f34 = 0.0f;
                                                        }
                                                        int i37 = i17 + 1;
                                                        int i38 = i17 + 2;
                                                        int i39 = i17 + 3;
                                                        path2.rCubicTo(f35, f34, fArr2[i17], fArr2[i37], fArr2[i38], fArr2[i39]);
                                                        f24 = fArr2[i17] + f48;
                                                        f25 = fArr2[i37] + f49;
                                                        f48 += fArr2[i38];
                                                        f26 = fArr2[i39];
                                                    } else if (c15 == 't') {
                                                        if (c24 == 'q' || c24 == 't' || c24 == 'Q' || c24 == 'T') {
                                                            f36 = f48 - f44;
                                                            f37 = f49 - f45;
                                                        } else {
                                                            f37 = 0.0f;
                                                            f36 = 0.0f;
                                                        }
                                                        int i44 = i17 + 1;
                                                        path2.rQuadTo(f36, f37, fArr2[i17], fArr2[i44]);
                                                        float f84 = f36 + f48;
                                                        float f85 = f37 + f49;
                                                        f48 += fArr2[i17];
                                                        f49 += fArr2[i44];
                                                        f45 = f85;
                                                        f44 = f84;
                                                    }
                                                } else {
                                                    c17 = c19;
                                                    f28 = fArr2[i17];
                                                    f29 = fArr2[i17 + 1];
                                                    if (i17 > 0) {
                                                        path2.lineTo(f28, f29);
                                                    } else {
                                                        path2.moveTo(f28, f29);
                                                        f48 = f28;
                                                        f54 = f48;
                                                        f49 = f29;
                                                    }
                                                }
                                                f55 = f49;
                                            } else {
                                                c17 = c19;
                                                int i45 = i17 + 1;
                                                path2.lineTo(fArr2[i17], fArr2[i45]);
                                                f28 = fArr2[i17];
                                                f29 = fArr2[i45];
                                            }
                                            f48 = f28;
                                            f49 = f29;
                                        } else {
                                            c17 = c19;
                                            path2.rLineTo(0.0f, fArr2[i17]);
                                            f27 = fArr2[i17];
                                        }
                                        f49 += f27;
                                    } else {
                                        c16 = c18;
                                        c17 = c19;
                                        int i46 = i17 + 1;
                                        int i47 = i17 + 2;
                                        int i48 = i17 + 3;
                                        path2.rQuadTo(fArr2[i17], fArr2[i46], fArr2[i47], fArr2[i48]);
                                        f24 = fArr2[i17] + f48;
                                        f25 = fArr2[i46] + f49;
                                        f48 += fArr2[i47];
                                        f26 = fArr2[i48];
                                    }
                                    f49 += f26;
                                    f44 = f24;
                                    f45 = f25;
                                } else {
                                    c16 = c18;
                                    c17 = c19;
                                    path2.rLineTo(fArr2[i17], 0.0f);
                                    f48 += fArr2[i17];
                                }
                            } else {
                                z15 = z19;
                                c16 = c18;
                                c17 = c19;
                                int i49 = i17 + 2;
                                int i54 = i17 + 3;
                                int i55 = i17 + 4;
                                int i56 = i17 + 5;
                                path2.rCubicTo(fArr2[i17], fArr2[i17 + 1], fArr2[i49], fArr2[i54], fArr2[i55], fArr2[i56]);
                                float f86 = fArr2[i49] + f48;
                                float f87 = fArr2[i54] + f49;
                                f48 += fArr2[i55];
                                f49 += fArr2[i56];
                                f44 = f86;
                                f45 = f87;
                            }
                            i16 = i17;
                        } else {
                            z15 = z19;
                            c16 = c18;
                            c17 = c19;
                            int i57 = i17 + 5;
                            float f88 = fArr2[i57] + f48;
                            int i58 = i17 + 6;
                            float f89 = fArr2[i58] + f49;
                            float f94 = fArr2[i17];
                            float f95 = fArr2[i17 + 1];
                            float f96 = fArr2[i17 + 2];
                            if (fArr2[i17 + 3] != 0.0f) {
                                f18 = 0.0f;
                                f19 = f49;
                                z17 = z15;
                            } else {
                                f18 = 0.0f;
                                f19 = f49;
                                z17 = z14;
                            }
                            i16 = i17;
                            boolean z24 = fArr2[i17 + 4] != f18 ? z15 : z14;
                            float f97 = f48;
                            m31305g(path, f97, f19, f88, f89, f94, f95, f96, z17, z24);
                            f48 = f97 + fArr2[i57];
                            f49 = f19 + fArr2[i58];
                            f44 = f48;
                            f45 = f49;
                        }
                        f49 = f17;
                    } else {
                        z14 = z18;
                        z15 = z19;
                        c16 = c18;
                        c17 = c19;
                        i16 = i17;
                        int i59 = i16 + 1;
                        int i64 = i16 + 2;
                        int i65 = i16 + 3;
                        path2.quadTo(fArr2[i16], fArr2[i59], fArr2[i64], fArr2[i65]);
                        f15 = fArr2[i16];
                        f16 = fArr2[i59];
                        f48 = fArr2[i64];
                        f49 = fArr2[i65];
                    }
                    f44 = f15;
                    f45 = f16;
                } else {
                    z14 = z18;
                    z15 = z19;
                    c16 = c18;
                    c17 = c19;
                    i16 = i17;
                    path2.lineTo(fArr2[i16], f49);
                    f48 = fArr2[i16];
                }
                i17 = i16 + i15;
                path2 = path;
                c24 = c15;
                z18 = z14;
                z19 = z15;
                c18 = c16;
                c19 = c17;
            }
            fArr[z18 ? 1 : 0] = f48;
            fArr[z19 ? 1 : 0] = f49;
            fArr[c18] = f44;
            fArr[c19] = f45;
            fArr[4] = f54;
            fArr[5] = f55;
        }

        /* renamed from: f */
        public static void m31304f(Path path, double d14, double d15, double d16, double d17, double d18, double d19, double d24, double d25, double d26) {
            double d27 = d16;
            int iCeil = (int) Math.ceil(Math.abs((d26 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d24);
            double dSin = Math.sin(d24);
            double dCos2 = Math.cos(d25);
            double dSin2 = Math.sin(d25);
            double d28 = -d27;
            double d29 = d28 * dCos;
            double d34 = d17 * dSin;
            double d35 = (d29 * dSin2) - (d34 * dCos2);
            double d36 = d28 * dSin;
            double d37 = d17 * dCos;
            double d38 = (dSin2 * d36) + (dCos2 * d37);
            double d39 = d26 / iCeil;
            double d44 = d38;
            double d45 = d35;
            int i14 = 0;
            double d46 = d18;
            double d47 = d19;
            double d48 = d25;
            while (i14 < iCeil) {
                double d49 = d48 + d39;
                double dSin3 = Math.sin(d49);
                double dCos3 = Math.cos(d49);
                double d54 = (d14 + ((d27 * dCos) * dCos3)) - (d34 * dSin3);
                int i15 = i14;
                double d55 = d15 + (d16 * dSin * dCos3) + (d37 * dSin3);
                double d56 = (d29 * dSin3) - (d34 * dCos3);
                double d57 = (dSin3 * d36) + (dCos3 * d37);
                double d58 = d49 - d48;
                double dTan = Math.tan(d58 / 2.0d);
                double dSin4 = (Math.sin(d58) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d59 = d46 + (d45 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d59, (float) (d47 + (d44 * dSin4)), (float) (d54 - (dSin4 * d56)), (float) (d55 - (dSin4 * d57)), (float) d54, (float) d55);
                dSin = dSin;
                d39 = d39;
                d46 = d54;
                d36 = d36;
                d48 = d49;
                d44 = d57;
                dCos = dCos;
                d27 = d16;
                d47 = d55;
                i14 = i15 + 1;
                iCeil = iCeil;
                d45 = d56;
            }
        }

        /* renamed from: g */
        public static void m31305g(Path path, float f14, float f15, float f16, float f17, float f18, float f19, float f24, boolean z14, boolean z15) {
            double d14;
            double d15;
            double radians = Math.toRadians(f24);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d16 = f14;
            double d17 = f15;
            double d18 = f18;
            double d19 = ((d16 * dCos) + (d17 * dSin)) / d18;
            double d24 = f19;
            double d25 = (((-f14) * dSin) + (d17 * dCos)) / d24;
            double d26 = f17;
            double d27 = ((f16 * dCos) + (d26 * dSin)) / d18;
            double d28 = (((-f16) * dSin) + (d26 * dCos)) / d24;
            double d29 = d19 - d27;
            double d34 = d25 - d28;
            double d35 = (d19 + d27) / 2.0d;
            double d36 = (d25 + d28) / 2.0d;
            double d37 = (d29 * d29) + (d34 * d34);
            if (d37 == MapConstants.DEFAULT_COORDINATE) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d38 = (1.0d / d37) - 0.25d;
            if (d38 < MapConstants.DEFAULT_COORDINATE) {
                Log.w("PathParser", "Points are too far apart " + d37);
                float fSqrt = (float) (Math.sqrt(d37) / 1.99999d);
                m31305g(path, f14, f15, f16, f17, f18 * fSqrt, fSqrt * f19, f24, z14, z15);
                return;
            }
            double dSqrt = Math.sqrt(d38);
            double d39 = d29 * dSqrt;
            double d44 = dSqrt * d34;
            if (z14 == z15) {
                d14 = d35 - d44;
                d15 = d36 + d39;
            } else {
                d14 = d35 + d44;
                d15 = d36 - d39;
            }
            double dAtan2 = Math.atan2(d25 - d15, d19 - d14);
            double dAtan22 = Math.atan2(d28 - d15, d27 - d14) - dAtan2;
            if (z15 != (dAtan22 >= MapConstants.DEFAULT_COORDINATE)) {
                dAtan22 = dAtan22 > MapConstants.DEFAULT_COORDINATE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d45 = d14 * d18;
            double d46 = d15 * d24;
            m31304f(path, (d45 * dCos) - (d46 * dSin), (d45 * dSin) + (d46 * dCos), d18, d24, d16, d17, radians, dAtan2, dAtan22);
        }

        @Deprecated
        /* renamed from: h */
        public static void m31306h(@NonNull b[] bVarArr, @NonNull Path path) {
            C7444e.m31297j(bVarArr, path);
        }

        public b(b bVar) {
            this.f38459a = bVar.f38459a;
            float[] fArr = bVar.f38460b;
            this.f38460b = C7444e.m31290c(fArr, 0, fArr.length);
        }
    }
}
