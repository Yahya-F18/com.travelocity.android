package p725x2;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3712a;
import com.expedia.p125lx.common.MapConstants;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p561r2.AbstractC63574b;
import p561r2.AbstractC63584l;
import p561r2.C63576d;

/* compiled from: ViewTimeCycle.java */
/* renamed from: x2.e */
/* loaded from: classes.dex */
public abstract class AbstractC81463e extends AbstractC63584l {

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$a */
    public static class a extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setAlpha(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$b */
    public static class b extends AbstractC81463e {

        /* renamed from: l */
        public String f336674l;

        /* renamed from: m */
        public SparseArray<C3712a> f336675m;

        /* renamed from: n */
        public SparseArray<float[]> f336676n = new SparseArray<>();

        /* renamed from: o */
        public float[] f336677o;

        /* renamed from: p */
        public float[] f336678p;

        public b(String str, SparseArray<C3712a> sparseArray) {
            this.f336674l = str.split(",")[1];
            this.f336675m = sparseArray;
        }

        @Override // p561r2.AbstractC63584l
        /* renamed from: b */
        public void mo198007b(int i14, float f14, float f15, int i15, float f16) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // p561r2.AbstractC63584l
        /* renamed from: e */
        public void mo198010e(int i14) {
            int size = this.f336675m.size();
            int iM16050g = this.f336675m.valueAt(0).m16050g();
            double[] dArr = new double[size];
            int i15 = iM16050g + 2;
            this.f336677o = new float[i15];
            this.f336678p = new float[iM16050g];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i15);
            for (int i16 = 0; i16 < size; i16++) {
                int iKeyAt = this.f336675m.keyAt(i16);
                C3712a c3712aValueAt = this.f336675m.valueAt(i16);
                float[] fArrValueAt = this.f336676n.valueAt(i16);
                dArr[i16] = iKeyAt * 0.01d;
                c3712aValueAt.m16049f(this.f336677o);
                int i17 = 0;
                while (true) {
                    if (i17 < this.f336677o.length) {
                        dArr2[i16][i17] = r8[i17];
                        i17++;
                    }
                }
                double[] dArr3 = dArr2[i16];
                dArr3[iM16050g] = fArrValueAt[0];
                dArr3[iM16050g + 1] = fArrValueAt[1];
            }
            this.f253690a = AbstractC63574b.m197965a(i14, dArr, dArr2);
        }

        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            this.f253690a.mo197951e(f14, this.f336677o);
            float[] fArr = this.f336677o;
            float f15 = fArr[fArr.length - 2];
            float f16 = fArr[fArr.length - 1];
            long j15 = j14 - this.f253698i;
            if (Float.isNaN(this.f253699j)) {
                float fM197972a = c63576d.m197972a(view, this.f336674l, 0);
                this.f253699j = fM197972a;
                if (Float.isNaN(fM197972a)) {
                    this.f253699j = 0.0f;
                }
            }
            float f17 = (float) ((this.f253699j + ((j15 * 1.0E-9d) * f15)) % 1.0d);
            this.f253699j = f17;
            this.f253698i = j14;
            float fM198006a = m198006a(f17);
            this.f253697h = false;
            int i14 = 0;
            while (true) {
                float[] fArr2 = this.f336678p;
                if (i14 >= fArr2.length) {
                    break;
                }
                boolean z14 = this.f253697h;
                float f18 = this.f336677o[i14];
                this.f253697h = z14 | (((double) f18) != MapConstants.DEFAULT_COORDINATE);
                fArr2[i14] = (f18 * fM198006a) + f16;
                i14++;
            }
            C81459a.m257927b(this.f336675m.valueAt(0), view, this.f336678p);
            if (f15 != 0.0f) {
                this.f253697h = true;
            }
            return this.f253697h;
        }

        /* renamed from: j */
        public void m257940j(int i14, C3712a c3712a, float f14, int i15, float f15) {
            this.f336675m.append(i14, c3712a);
            this.f336676n.append(i14, new float[]{f14, f15});
            this.f253691b = Math.max(this.f253691b, i15);
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$c */
    public static class c extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setElevation(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$d */
    public static class d extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            return this.f253697h;
        }

        /* renamed from: j */
        public boolean m257941j(View view, C63576d c63576d, float f14, long j14, double d14, double d15) {
            view.setRotation(m257938f(f14, j14, view, c63576d) + ((float) Math.toDegrees(Math.atan2(d15, d14))));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$e */
    public static class e extends AbstractC81463e {

        /* renamed from: l */
        public boolean f336679l = false;

        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m257938f(f14, j14, view, c63576d));
            } else {
                if (this.f336679l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f336679l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m257938f(f14, j14, view, c63576d)));
                    } catch (IllegalAccessException e14) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e14);
                    } catch (InvocationTargetException e15) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e15);
                    }
                }
            }
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$f */
    public static class f extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setRotation(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$g */
    public static class g extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setRotationX(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$h */
    public static class h extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setRotationY(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$i */
    public static class i extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setScaleX(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$j */
    public static class j extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setScaleY(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$k */
    public static class k extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setTranslationX(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$l */
    public static class l extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setTranslationY(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* compiled from: ViewTimeCycle.java */
    /* renamed from: x2.e$m */
    public static class m extends AbstractC81463e {
        @Override // p725x2.AbstractC81463e
        /* renamed from: i */
        public boolean mo257939i(View view, float f14, long j14, C63576d c63576d) {
            view.setTranslationZ(m257938f(f14, j14, view, c63576d));
            return this.f253697h;
        }
    }

    /* renamed from: g */
    public static AbstractC81463e m257936g(String str, SparseArray<C3712a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: h */
    public static AbstractC81463e m257937h(String str, long j14) {
        AbstractC81463e gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.m198008c(j14);
        return gVar;
    }

    /* renamed from: f */
    public float m257938f(float f14, long j14, View view, C63576d c63576d) {
        this.f253690a.mo197951e(f14, this.f253696g);
        float[] fArr = this.f253696g;
        float f15 = fArr[1];
        if (f15 == 0.0f) {
            this.f253697h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f253699j)) {
            float fM197972a = c63576d.m197972a(view, this.f253695f, 0);
            this.f253699j = fM197972a;
            if (Float.isNaN(fM197972a)) {
                this.f253699j = 0.0f;
            }
        }
        float f16 = (float) ((this.f253699j + (((j14 - this.f253698i) * 1.0E-9d) * f15)) % 1.0d);
        this.f253699j = f16;
        c63576d.m197973b(view, this.f253695f, 0, f16);
        this.f253698i = j14;
        float f17 = this.f253696g[0];
        float fM198006a = (m198006a(this.f253699j) * f17) + this.f253696g[2];
        this.f253697h = (f17 == 0.0f && f15 == 0.0f) ? false : true;
        return fM198006a;
    }

    /* renamed from: i */
    public abstract boolean mo257939i(View view, float f14, long j14, C63576d c63576d);
}
