package p762y2;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.C3712a;
import com.expedia.p125lx.common.MapConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p561r2.C63575c;

/* compiled from: MotionPaths.java */
/* renamed from: y2.o */
/* loaded from: classes.dex */
public class C84682o implements Comparable<C84682o> {

    /* renamed from: v */
    public static String[] f348818v = {"position", "x", "y", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "pathRotate"};

    /* renamed from: d */
    public C63575c f348819d;

    /* renamed from: f */
    public float f348821f;

    /* renamed from: g */
    public float f348822g;

    /* renamed from: h */
    public float f348823h;

    /* renamed from: i */
    public float f348824i;

    /* renamed from: j */
    public float f348825j;

    /* renamed from: k */
    public float f348826k;

    /* renamed from: n */
    public int f348829n;

    /* renamed from: o */
    public int f348830o;

    /* renamed from: p */
    public float f348831p;

    /* renamed from: q */
    public C84680m f348832q;

    /* renamed from: r */
    public LinkedHashMap<String, C3712a> f348833r;

    /* renamed from: s */
    public int f348834s;

    /* renamed from: t */
    public double[] f348835t;

    /* renamed from: u */
    public double[] f348836u;

    /* renamed from: e */
    public int f348820e = 0;

    /* renamed from: l */
    public float f348827l = Float.NaN;

    /* renamed from: m */
    public float f348828m = Float.NaN;

    public C84682o() {
        int i14 = AbstractC84671d.f348649f;
        this.f348829n = i14;
        this.f348830o = i14;
        this.f348831p = Float.NaN;
        this.f348832q = null;
        this.f348833r = new LinkedHashMap<>();
        this.f348834s = 0;
        this.f348835t = new double[18];
        this.f348836u = new double[18];
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C84682o c84682o) {
        return Float.compare(this.f348822g, c84682o.f348822g);
    }

    /* renamed from: b */
    public final boolean m266639b(float f14, float f15) {
        return (Float.isNaN(f14) || Float.isNaN(f15)) ? Float.isNaN(f14) != Float.isNaN(f15) : Math.abs(f14 - f15) > 1.0E-6f;
    }

    /* renamed from: i */
    public void m266640i(C84682o c84682o, boolean[] zArr, String[] strArr, boolean z14) {
        boolean zM266639b = m266639b(this.f348823h, c84682o.f348823h);
        boolean zM266639b2 = m266639b(this.f348824i, c84682o.f348824i);
        zArr[0] = zArr[0] | m266639b(this.f348822g, c84682o.f348822g);
        boolean z15 = zM266639b | zM266639b2 | z14;
        zArr[1] = zArr[1] | z15;
        zArr[2] = z15 | zArr[2];
        zArr[3] = zArr[3] | m266639b(this.f348825j, c84682o.f348825j);
        zArr[4] = m266639b(this.f348826k, c84682o.f348826k) | zArr[4];
    }

    /* renamed from: k */
    public void m266641k(double[] dArr, int[] iArr) {
        float[] fArr = {this.f348822g, this.f348823h, this.f348824i, this.f348825j, this.f348826k, this.f348827l};
        int i14 = 0;
        for (int i15 : iArr) {
            if (i15 < 6) {
                dArr[i14] = fArr[r0];
                i14++;
            }
        }
    }

    /* renamed from: l */
    public void m266642l(double d14, int[] iArr, double[] dArr, float[] fArr, int i14) {
        float f14 = this.f348823h;
        float fCos = this.f348824i;
        float f15 = this.f348825j;
        float f16 = this.f348826k;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            float f17 = (float) dArr[i15];
            int i16 = iArr[i15];
            if (i16 == 1) {
                f14 = f17;
            } else if (i16 == 2) {
                fCos = f17;
            } else if (i16 == 3) {
                f15 = f17;
            } else if (i16 == 4) {
                f16 = f17;
            }
        }
        C84680m c84680m = this.f348832q;
        if (c84680m != null) {
            float[] fArr2 = new float[2];
            c84680m.m266623h(d14, fArr2, new float[2]);
            float f18 = fArr2[0];
            float f19 = fArr2[1];
            double d15 = f14;
            double d16 = fCos;
            float fSin = (float) ((f18 + (Math.sin(d16) * d15)) - (f15 / 2.0f));
            fCos = (float) ((f19 - (d15 * Math.cos(d16))) - (f16 / 2.0f));
            f14 = fSin;
        }
        fArr[i14] = f14 + (f15 / 2.0f) + 0.0f;
        fArr[i14 + 1] = fCos + (f16 / 2.0f) + 0.0f;
    }

    /* renamed from: m */
    public void m266643m(double d14, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f14;
        float fSin = this.f348823h;
        float fCos = this.f348824i;
        float f15 = this.f348825j;
        float f16 = this.f348826k;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f24 = 0.0f;
        for (int i14 = 0; i14 < iArr.length; i14++) {
            float f25 = (float) dArr[i14];
            float f26 = (float) dArr2[i14];
            int i15 = iArr[i14];
            if (i15 == 1) {
                fSin = f25;
                f17 = f26;
            } else if (i15 == 2) {
                fCos = f25;
                f19 = f26;
            } else if (i15 == 3) {
                f15 = f25;
                f18 = f26;
            } else if (i15 == 4) {
                f16 = f25;
                f24 = f26;
            }
        }
        float f27 = (f18 / 2.0f) + f17;
        float fCos2 = (f24 / 2.0f) + f19;
        C84680m c84680m = this.f348832q;
        if (c84680m != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            c84680m.m266623h(d14, fArr3, fArr4);
            float f28 = fArr3[0];
            float f29 = fArr3[1];
            float f34 = fArr4[0];
            float f35 = fArr4[1];
            double d15 = f28;
            f14 = 2.0f;
            double d16 = fSin;
            double d17 = fCos;
            fSin = (float) ((d15 + (Math.sin(d17) * d16)) - (f15 / 2.0f));
            fCos = (float) ((f29 - (Math.cos(d17) * d16)) - (f16 / 2.0f));
            double d18 = f34;
            double d19 = f17;
            double d24 = f19;
            float fSin2 = (float) (d18 + (Math.sin(d17) * d19) + (Math.cos(d17) * d24));
            fCos2 = (float) ((f35 - (d19 * Math.cos(d17))) + (Math.sin(d17) * d24));
            f27 = fSin2;
        } else {
            f14 = 2.0f;
        }
        fArr[0] = fSin + (f15 / f14) + 0.0f;
        fArr[1] = fCos + (f16 / f14) + 0.0f;
        fArr2[0] = f27;
        fArr2[1] = fCos2;
    }

    /* renamed from: p */
    public int m266644p(String str, double[] dArr, int i14) {
        C3712a c3712a = this.f348833r.get(str);
        int i15 = 0;
        if (c3712a == null) {
            return 0;
        }
        if (c3712a.m16050g() == 1) {
            dArr[i14] = c3712a.m16048e();
            return 1;
        }
        int iM16050g = c3712a.m16050g();
        c3712a.m16049f(new float[iM16050g]);
        while (i15 < iM16050g) {
            dArr[i14] = r1[i15];
            i15++;
            i14++;
        }
        return iM16050g;
    }

    /* renamed from: q */
    public int m266645q(String str) {
        C3712a c3712a = this.f348833r.get(str);
        if (c3712a == null) {
            return 0;
        }
        return c3712a.m16050g();
    }

    /* renamed from: r */
    public void m266646r(int[] iArr, double[] dArr, float[] fArr, int i14) {
        float f14 = this.f348823h;
        float fCos = this.f348824i;
        float f15 = this.f348825j;
        float f16 = this.f348826k;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            float f17 = (float) dArr[i15];
            int i16 = iArr[i15];
            if (i16 == 1) {
                f14 = f17;
            } else if (i16 == 2) {
                fCos = f17;
            } else if (i16 == 3) {
                f15 = f17;
            } else if (i16 == 4) {
                f16 = f17;
            }
        }
        C84680m c84680m = this.f348832q;
        if (c84680m != null) {
            float fM266624i = c84680m.m266624i();
            float fM266625j = this.f348832q.m266625j();
            double d14 = f14;
            double d15 = fCos;
            float fSin = (float) ((fM266624i + (Math.sin(d15) * d14)) - (f15 / 2.0f));
            fCos = (float) ((fM266625j - (d14 * Math.cos(d15))) - (f16 / 2.0f));
            f14 = fSin;
        }
        float f18 = f15 + f14;
        float f19 = f16 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i14] = f14 + 0.0f;
        fArr[i14 + 1] = fCos + 0.0f;
        fArr[i14 + 2] = f18 + 0.0f;
        fArr[i14 + 3] = fCos + 0.0f;
        fArr[i14 + 4] = f18 + 0.0f;
        fArr[i14 + 5] = f19 + 0.0f;
        fArr[i14 + 6] = f14 + 0.0f;
        fArr[i14 + 7] = f19 + 0.0f;
    }

    /* renamed from: s */
    public boolean m266647s(String str) {
        return this.f348833r.containsKey(str);
    }

    /* renamed from: t */
    public void m266648t(C84675h c84675h, C84682o c84682o, C84682o c84682o2) {
        float f14 = c84675h.f348650a / 100.0f;
        this.f348821f = f14;
        this.f348820e = c84675h.f348698j;
        float f15 = Float.isNaN(c84675h.f348699k) ? f14 : c84675h.f348699k;
        float f16 = Float.isNaN(c84675h.f348700l) ? f14 : c84675h.f348700l;
        float f17 = c84682o2.f348825j;
        float f18 = c84682o.f348825j;
        float f19 = c84682o2.f348826k;
        float f24 = c84682o.f348826k;
        this.f348822g = this.f348821f;
        float f25 = c84682o.f348823h;
        float f26 = c84682o.f348824i;
        float f27 = f14;
        float f28 = (c84682o2.f348823h + (f17 / 2.0f)) - ((f18 / 2.0f) + f25);
        float f29 = (c84682o2.f348824i + (f19 / 2.0f)) - (f26 + (f24 / 2.0f));
        float f34 = ((f17 - f18) * f15) / 2.0f;
        this.f348823h = (int) ((f25 + (f28 * f27)) - f34);
        float f35 = ((f19 - f24) * f16) / 2.0f;
        this.f348824i = (int) ((f26 + (f29 * f27)) - f35);
        this.f348825j = (int) (f18 + r9);
        this.f348826k = (int) (f24 + r12);
        float f36 = Float.isNaN(c84675h.f348701m) ? f27 : c84675h.f348701m;
        float f37 = Float.isNaN(c84675h.f348704p) ? 0.0f : c84675h.f348704p;
        if (!Float.isNaN(c84675h.f348702n)) {
            f27 = c84675h.f348702n;
        }
        float f38 = Float.isNaN(c84675h.f348703o) ? 0.0f : c84675h.f348703o;
        this.f348834s = 0;
        this.f348823h = (int) (((c84682o.f348823h + (f36 * f28)) + (f38 * f29)) - f34);
        this.f348824i = (int) (((c84682o.f348824i + (f28 * f37)) + (f29 * f27)) - f35);
        this.f348819d = C63575c.m197967c(c84675h.f348696h);
        this.f348829n = c84675h.f348697i;
    }

    /* renamed from: u */
    public void m266649u(C84675h c84675h, C84682o c84682o, C84682o c84682o2) {
        float f14 = c84675h.f348650a / 100.0f;
        this.f348821f = f14;
        this.f348820e = c84675h.f348698j;
        float f15 = Float.isNaN(c84675h.f348699k) ? f14 : c84675h.f348699k;
        float f16 = Float.isNaN(c84675h.f348700l) ? f14 : c84675h.f348700l;
        float f17 = c84682o2.f348825j - c84682o.f348825j;
        float f18 = c84682o2.f348826k - c84682o.f348826k;
        this.f348822g = this.f348821f;
        if (!Float.isNaN(c84675h.f348701m)) {
            f14 = c84675h.f348701m;
        }
        float f19 = c84682o.f348823h;
        float f24 = c84682o.f348825j;
        float f25 = c84682o.f348824i;
        float f26 = c84682o.f348826k;
        float f27 = f14;
        float f28 = (c84682o2.f348823h + (c84682o2.f348825j / 2.0f)) - ((f24 / 2.0f) + f19);
        float f29 = (c84682o2.f348824i + (c84682o2.f348826k / 2.0f)) - ((f26 / 2.0f) + f25);
        float f34 = f28 * f27;
        float f35 = (f17 * f15) / 2.0f;
        this.f348823h = (int) ((f19 + f34) - f35);
        float f36 = f29 * f27;
        float f37 = (f18 * f16) / 2.0f;
        this.f348824i = (int) ((f25 + f36) - f37);
        this.f348825j = (int) (f24 + r7);
        this.f348826k = (int) (f26 + r8);
        float f38 = Float.isNaN(c84675h.f348702n) ? 0.0f : c84675h.f348702n;
        this.f348834s = 1;
        float f39 = (int) ((c84682o.f348823h + f34) - f35);
        float f44 = (int) ((c84682o.f348824i + f36) - f37);
        this.f348823h = f39 + ((-f29) * f38);
        this.f348824i = f44 + (f28 * f38);
        this.f348830o = this.f348830o;
        this.f348819d = C63575c.m197967c(c84675h.f348696h);
        this.f348829n = c84675h.f348697i;
    }

    /* renamed from: v */
    public void m266650v(int i14, int i15, C84675h c84675h, C84682o c84682o, C84682o c84682o2) {
        float fMin;
        float f14;
        float f15 = c84675h.f348650a / 100.0f;
        this.f348821f = f15;
        this.f348820e = c84675h.f348698j;
        this.f348834s = c84675h.f348705q;
        float f16 = Float.isNaN(c84675h.f348699k) ? f15 : c84675h.f348699k;
        float f17 = Float.isNaN(c84675h.f348700l) ? f15 : c84675h.f348700l;
        float f18 = c84682o2.f348825j;
        float f19 = c84682o.f348825j;
        float f24 = c84682o2.f348826k;
        float f25 = c84682o.f348826k;
        this.f348822g = this.f348821f;
        this.f348825j = (int) (f19 + ((f18 - f19) * f16));
        this.f348826k = (int) (f25 + ((f24 - f25) * f17));
        int i16 = c84675h.f348705q;
        if (i16 == 1) {
            float f26 = Float.isNaN(c84675h.f348701m) ? f15 : c84675h.f348701m;
            float f27 = c84682o2.f348823h;
            float f28 = c84682o.f348823h;
            this.f348823h = (f26 * (f27 - f28)) + f28;
            if (!Float.isNaN(c84675h.f348702n)) {
                f15 = c84675h.f348702n;
            }
            float f29 = c84682o2.f348824i;
            float f34 = c84682o.f348824i;
            this.f348824i = (f15 * (f29 - f34)) + f34;
        } else if (i16 != 2) {
            float f35 = Float.isNaN(c84675h.f348701m) ? f15 : c84675h.f348701m;
            float f36 = c84682o2.f348823h;
            float f37 = c84682o.f348823h;
            this.f348823h = (f35 * (f36 - f37)) + f37;
            if (!Float.isNaN(c84675h.f348702n)) {
                f15 = c84675h.f348702n;
            }
            float f38 = c84682o2.f348824i;
            float f39 = c84682o.f348824i;
            this.f348824i = (f15 * (f38 - f39)) + f39;
        } else {
            if (Float.isNaN(c84675h.f348701m)) {
                float f44 = c84682o2.f348823h;
                float f45 = c84682o.f348823h;
                fMin = ((f44 - f45) * f15) + f45;
            } else {
                fMin = Math.min(f17, f16) * c84675h.f348701m;
            }
            this.f348823h = fMin;
            if (Float.isNaN(c84675h.f348702n)) {
                float f46 = c84682o2.f348824i;
                float f47 = c84682o.f348824i;
                f14 = (f15 * (f46 - f47)) + f47;
            } else {
                f14 = c84675h.f348702n;
            }
            this.f348824i = f14;
        }
        this.f348830o = c84682o.f348830o;
        this.f348819d = C63575c.m197967c(c84675h.f348696h);
        this.f348829n = c84675h.f348697i;
    }

    /* renamed from: w */
    public void m266651w(int i14, int i15, C84675h c84675h, C84682o c84682o, C84682o c84682o2) {
        float f14 = c84675h.f348650a / 100.0f;
        this.f348821f = f14;
        this.f348820e = c84675h.f348698j;
        float f15 = Float.isNaN(c84675h.f348699k) ? f14 : c84675h.f348699k;
        float f16 = Float.isNaN(c84675h.f348700l) ? f14 : c84675h.f348700l;
        float f17 = c84682o2.f348825j;
        float f18 = c84682o.f348825j;
        float f19 = c84682o2.f348826k;
        float f24 = c84682o.f348826k;
        this.f348822g = this.f348821f;
        float f25 = c84682o.f348823h;
        float f26 = c84682o.f348824i;
        float f27 = c84682o2.f348823h + (f17 / 2.0f);
        float f28 = c84682o2.f348824i + (f19 / 2.0f);
        float f29 = (f17 - f18) * f15;
        this.f348823h = (int) ((f25 + ((f27 - ((f18 / 2.0f) + f25)) * f14)) - (f29 / 2.0f));
        float f34 = (f19 - f24) * f16;
        this.f348824i = (int) ((f26 + ((f28 - (f26 + (f24 / 2.0f))) * f14)) - (f34 / 2.0f));
        this.f348825j = (int) (f18 + f29);
        this.f348826k = (int) (f24 + f34);
        this.f348834s = 2;
        if (!Float.isNaN(c84675h.f348701m)) {
            this.f348823h = (int) (c84675h.f348701m * ((int) (i14 - this.f348825j)));
        }
        if (!Float.isNaN(c84675h.f348702n)) {
            this.f348824i = (int) (c84675h.f348702n * ((int) (i15 - this.f348826k)));
        }
        this.f348830o = this.f348830o;
        this.f348819d = C63575c.m197967c(c84675h.f348696h);
        this.f348829n = c84675h.f348697i;
    }

    /* renamed from: x */
    public void m266652x(float f14, float f15, float f16, float f17) {
        this.f348823h = f14;
        this.f348824i = f15;
        this.f348825j = f16;
        this.f348826k = f17;
    }

    /* renamed from: y */
    public void m266653y(float f14, float f15, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        for (int i14 = 0; i14 < iArr.length; i14++) {
            float f24 = (float) dArr[i14];
            double d14 = dArr2[i14];
            int i15 = iArr[i14];
            if (i15 == 1) {
                f16 = f24;
            } else if (i15 == 2) {
                f18 = f24;
            } else if (i15 == 3) {
                f17 = f24;
            } else if (i15 == 4) {
                f19 = f24;
            }
        }
        float f25 = f16 - ((0.0f * f17) / 2.0f);
        float f26 = f18 - ((0.0f * f19) / 2.0f);
        fArr[0] = (f25 * (1.0f - f14)) + (((f17 * 1.0f) + f25) * f14) + 0.0f;
        fArr[1] = (f26 * (1.0f - f15)) + (((f19 * 1.0f) + f26) * f15) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public void m266654z(float f14, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z14) {
        float f15;
        float f16 = this.f348823h;
        float f17 = this.f348824i;
        float f18 = this.f348825j;
        float f19 = this.f348826k;
        if (iArr.length != 0 && this.f348835t.length <= iArr[iArr.length - 1]) {
            int i14 = iArr[iArr.length - 1] + 1;
            this.f348835t = new double[i14];
            this.f348836u = new double[i14];
        }
        Arrays.fill(this.f348835t, Double.NaN);
        for (int i15 = 0; i15 < iArr.length; i15++) {
            double[] dArr4 = this.f348835t;
            int i16 = iArr[i15];
            dArr4[i16] = dArr[i15];
            this.f348836u[i16] = dArr2[i15];
        }
        float f24 = Float.NaN;
        int i17 = 0;
        float f25 = 0.0f;
        float f26 = 0.0f;
        float f27 = 0.0f;
        float f28 = 0.0f;
        while (true) {
            double[] dArr5 = this.f348835t;
            if (i17 >= dArr5.length) {
                break;
            }
            boolean zIsNaN = Double.isNaN(dArr5[i17]);
            double d14 = MapConstants.DEFAULT_COORDINATE;
            if (zIsNaN && (dArr3 == null || dArr3[i17] == MapConstants.DEFAULT_COORDINATE)) {
                f15 = f24;
            } else {
                if (dArr3 != null) {
                    d14 = dArr3[i17];
                }
                if (!Double.isNaN(this.f348835t[i17])) {
                    d14 = this.f348835t[i17] + d14;
                }
                f15 = f24;
                float f29 = (float) d14;
                float f34 = (float) this.f348836u[i17];
                if (i17 == 1) {
                    f24 = f15;
                    f16 = f29;
                    f25 = f34;
                } else if (i17 == 2) {
                    f24 = f15;
                    f17 = f29;
                    f26 = f34;
                } else if (i17 == 3) {
                    f24 = f15;
                    f18 = f29;
                    f27 = f34;
                } else if (i17 == 4) {
                    f24 = f15;
                    f19 = f29;
                    f28 = f34;
                } else if (i17 == 5) {
                    f24 = f29;
                }
                i17++;
            }
            f24 = f15;
            i17++;
        }
        float f35 = f24;
        C84680m c84680m = this.f348832q;
        if (c84680m != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            c84680m.m266623h(f14, fArr, fArr2);
            float f36 = fArr[0];
            float f37 = fArr[1];
            float f38 = fArr2[0];
            float f39 = fArr2[1];
            double d15 = f16;
            double d16 = f17;
            float fSin = (float) ((f36 + (Math.sin(d16) * d15)) - (f18 / 2.0f));
            float fCos = (float) ((f37 - (Math.cos(d16) * d15)) - (f19 / 2.0f));
            double d17 = f38;
            double d18 = f25;
            double dSin = d17 + (Math.sin(d16) * d18);
            double dCos = Math.cos(d16) * d15;
            double d19 = f26;
            float f44 = (float) (dSin + (dCos * d19));
            float fCos2 = (float) ((f39 - (d18 * Math.cos(d16))) + (Math.sin(d16) * d15 * d19));
            if (dArr2.length >= 2) {
                dArr2[0] = f44;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f35)) {
                view.setRotation((float) (f35 + Math.toDegrees(Math.atan2(fCos2, f44))));
            }
            f16 = fSin;
            f17 = fCos;
        } else if (!Float.isNaN(f35)) {
            view.setRotation((float) (0.0f + f35 + Math.toDegrees(Math.atan2(f26 + (f28 / 2.0f), f25 + (f27 / 2.0f)))));
        }
        if (view instanceof InterfaceC84670c) {
            ((InterfaceC84670c) view).m266469a(f16, f17, f18 + f16, f19 + f17);
            return;
        }
        float f45 = f16 + 0.5f;
        int i18 = (int) f45;
        float f46 = f17 + 0.5f;
        int i19 = (int) f46;
        int i24 = (int) (f45 + f18);
        int i25 = (int) (f46 + f19);
        int i26 = i24 - i18;
        int i27 = i25 - i19;
        if (i26 != view.getMeasuredWidth() || i27 != view.getMeasuredHeight() || z14) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i26, 1073741824), View.MeasureSpec.makeMeasureSpec(i27, 1073741824));
        }
        view.layout(i18, i19, i24, i25);
    }

    public C84682o(int i14, int i15, C84675h c84675h, C84682o c84682o, C84682o c84682o2) {
        int i16 = AbstractC84671d.f348649f;
        this.f348829n = i16;
        this.f348830o = i16;
        this.f348831p = Float.NaN;
        this.f348832q = null;
        this.f348833r = new LinkedHashMap<>();
        this.f348834s = 0;
        this.f348835t = new double[18];
        this.f348836u = new double[18];
        if (c84682o.f348830o != AbstractC84671d.f348649f) {
            m266650v(i14, i15, c84675h, c84682o, c84682o2);
            return;
        }
        int i17 = c84675h.f348705q;
        if (i17 == 1) {
            m266649u(c84675h, c84682o, c84682o2);
        } else if (i17 != 2) {
            m266648t(c84675h, c84682o, c84682o2);
        } else {
            m266651w(i14, i15, c84675h, c84682o, c84682o2);
        }
    }
}
