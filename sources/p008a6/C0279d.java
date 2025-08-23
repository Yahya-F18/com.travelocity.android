package p008a6;

import androidx.media3.common.util.C4176a;

/* compiled from: Projection.java */
/* renamed from: a6.d */
/* loaded from: classes.dex */
public final class C0279d {

    /* renamed from: a */
    public final a f1288a;

    /* renamed from: b */
    public final a f1289b;

    /* renamed from: c */
    public final int f1290c;

    /* renamed from: d */
    public final boolean f1291d;

    /* compiled from: Projection.java */
    /* renamed from: a6.d$a */
    public static final class a {

        /* renamed from: a */
        public final b[] f1292a;

        public a(b... bVarArr) {
            this.f1292a = bVarArr;
        }

        /* renamed from: a */
        public b m800a(int i14) {
            return this.f1292a[i14];
        }

        /* renamed from: b */
        public int m801b() {
            return this.f1292a.length;
        }
    }

    /* compiled from: Projection.java */
    /* renamed from: a6.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f1293a;

        /* renamed from: b */
        public final int f1294b;

        /* renamed from: c */
        public final float[] f1295c;

        /* renamed from: d */
        public final float[] f1296d;

        public b(int i14, float[] fArr, float[] fArr2, int i15) {
            this.f1293a = i14;
            C4176a.m19070a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f1295c = fArr;
            this.f1296d = fArr2;
            this.f1294b = i15;
        }

        /* renamed from: a */
        public int m802a() {
            return this.f1295c.length / 3;
        }
    }

    public C0279d(a aVar, int i14) {
        this(aVar, aVar, i14);
    }

    /* renamed from: a */
    public static C0279d m798a(float f14, int i14, int i15, float f15, float f16, int i16) {
        int i17;
        int i18 = i14;
        C4176a.m19070a(f14 > 0.0f);
        C4176a.m19070a(i18 >= 1);
        C4176a.m19070a(i15 >= 1);
        C4176a.m19070a(f15 > 0.0f && f15 <= 180.0f);
        C4176a.m19070a(f16 > 0.0f && f16 <= 360.0f);
        float radians = (float) Math.toRadians(f15);
        float radians2 = (float) Math.toRadians(f16);
        float f17 = radians / i18;
        float f18 = radians2 / i15;
        int i19 = i15 + 1;
        int i24 = ((i19 * 2) + 2) * i18;
        float[] fArr = new float[i24 * 3];
        float[] fArr2 = new float[i24 * 2];
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i25 < i18) {
            float f19 = radians / 2.0f;
            float f24 = (i25 * f17) - f19;
            int i28 = i25 + 1;
            float f25 = (i28 * f17) - f19;
            int i29 = 0;
            while (i29 < i19) {
                float f26 = radians;
                float f27 = radians2;
                int i34 = 0;
                int i35 = 2;
                while (i34 < i35) {
                    float f28 = f17;
                    float f29 = i29 * f18;
                    float f34 = f18;
                    float f35 = f24;
                    double d14 = f14;
                    double d15 = (f29 + 3.1415927f) - (f27 / 2.0f);
                    double d16 = i34 == 0 ? f24 : f25;
                    fArr[i26] = -((float) (Math.cos(d16) * Math.sin(d15) * d14));
                    fArr[i26 + 1] = (float) (d14 * Math.sin(d16));
                    int i36 = i26 + 3;
                    fArr[i26 + 2] = (float) (d14 * Math.cos(d15) * Math.cos(d16));
                    fArr2[i27] = f29 / f27;
                    int i37 = i27 + 2;
                    fArr2[i27 + 1] = ((i25 + i34) * f28) / f26;
                    if ((i29 == 0 && i34 == 0) || (i29 == i15 && i34 == 1)) {
                        System.arraycopy(fArr, i26, fArr, i36, 3);
                        i26 += 6;
                        i17 = 2;
                        System.arraycopy(fArr2, i27, fArr2, i37, 2);
                        i27 += 4;
                    } else {
                        i17 = 2;
                        i26 = i36;
                        i27 = i37;
                    }
                    i34++;
                    i35 = i17;
                    f17 = f28;
                    f18 = f34;
                    f24 = f35;
                }
                i29++;
                radians2 = f27;
                radians = f26;
                f17 = f17;
            }
            i18 = i14;
            i25 = i28;
        }
        return new C0279d(new a(new b(0, fArr, fArr2, 1)), i16);
    }

    /* renamed from: b */
    public static C0279d m799b(int i14) {
        return m798a(50.0f, 36, 72, 180.0f, 360.0f, i14);
    }

    public C0279d(a aVar, a aVar2, int i14) {
        this.f1288a = aVar;
        this.f1289b = aVar2;
        this.f1290c = i14;
        this.f1291d = aVar == aVar2;
    }
}
