package p725x2;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3712a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p561r2.AbstractC63574b;
import p561r2.AbstractC63582j;

/* compiled from: ViewSpline.java */
/* renamed from: x2.d */
/* loaded from: classes.dex */
public abstract class AbstractC81462d extends AbstractC63582j {

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$a */
    public static class a extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setAlpha(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$b */
    public static class b extends AbstractC81462d {

        /* renamed from: f */
        public String f336670f;

        /* renamed from: g */
        public SparseArray<C3712a> f336671g;

        /* renamed from: h */
        public float[] f336672h;

        public b(String str, SparseArray<C3712a> sparseArray) {
            this.f336670f = str.split(",")[1];
            this.f336671g = sparseArray;
        }

        @Override // p561r2.AbstractC63582j
        /* renamed from: b */
        public void mo197999b(int i14, float f14) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // p561r2.AbstractC63582j
        /* renamed from: d */
        public void mo198001d(int i14) {
            int size = this.f336671g.size();
            int iM16050g = this.f336671g.valueAt(0).m16050g();
            double[] dArr = new double[size];
            this.f336672h = new float[iM16050g];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM16050g);
            for (int i15 = 0; i15 < size; i15++) {
                int iKeyAt = this.f336671g.keyAt(i15);
                C3712a c3712aValueAt = this.f336671g.valueAt(i15);
                dArr[i15] = iKeyAt * 0.01d;
                c3712aValueAt.m16049f(this.f336672h);
                int i16 = 0;
                while (true) {
                    if (i16 < this.f336672h.length) {
                        dArr2[i15][i16] = r6[i16];
                        i16++;
                    }
                }
            }
            this.f253683a = AbstractC63574b.m197965a(i14, dArr, dArr2);
        }

        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            this.f253683a.mo197951e(f14, this.f336672h);
            C81459a.m257927b(this.f336671g.valueAt(0), view, this.f336672h);
        }

        /* renamed from: h */
        public void m257934h(int i14, C3712a c3712a) {
            this.f336671g.append(i14, c3712a);
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$c */
    public static class c extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setElevation(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$e */
    public static class e extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setPivotX(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$f */
    public static class f extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setPivotY(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$g */
    public static class g extends AbstractC81462d {

        /* renamed from: f */
        public boolean f336673f = false;

        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m197998a(f14));
                return;
            }
            if (this.f336673f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f336673f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m197998a(f14)));
                } catch (IllegalAccessException e14) {
                    Log.e("ViewSpline", "unable to setProgress", e14);
                } catch (InvocationTargetException e15) {
                    Log.e("ViewSpline", "unable to setProgress", e15);
                }
            }
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$h */
    public static class h extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setRotation(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$i */
    public static class i extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setRotationX(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$j */
    public static class j extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setRotationY(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$k */
    public static class k extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setScaleX(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$l */
    public static class l extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setScaleY(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$m */
    public static class m extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setTranslationX(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$n */
    public static class n extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setTranslationY(m197998a(f14));
        }
    }

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$o */
    public static class o extends AbstractC81462d {
        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
            view.setTranslationZ(m197998a(f14));
        }
    }

    /* renamed from: e */
    public static AbstractC81462d m257931e(String str, SparseArray<C3712a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: f */
    public static AbstractC81462d m257932f(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    /* renamed from: g */
    public abstract void mo257933g(View view, float f14);

    /* compiled from: ViewSpline.java */
    /* renamed from: x2.d$d */
    public static class d extends AbstractC81462d {
        /* renamed from: h */
        public void m257935h(View view, float f14, double d14, double d15) {
            view.setRotation(m197998a(f14) + ((float) Math.toDegrees(Math.atan2(d15, d14))));
        }

        @Override // p725x2.AbstractC81462d
        /* renamed from: g */
        public void mo257933g(View view, float f14) {
        }
    }
}
