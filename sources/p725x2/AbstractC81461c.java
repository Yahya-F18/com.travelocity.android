package p725x2;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3712a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p561r2.AbstractC63577e;

/* compiled from: ViewOscillator.java */
/* renamed from: x2.c */
/* loaded from: classes.dex */
public abstract class AbstractC81461c extends AbstractC63577e {

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$a */
    public static class a extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setAlpha(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$b */
    public static class b extends AbstractC81461c {

        /* renamed from: h */
        public float[] f336667h = new float[1];

        /* renamed from: i */
        public C3712a f336668i;

        @Override // p561r2.AbstractC63577e
        /* renamed from: b */
        public void mo197975b(Object obj) {
            this.f336668i = (C3712a) obj;
        }

        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            this.f336667h[0] = m197974a(f14);
            C81459a.m257927b(this.f336668i, view, this.f336667h);
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$c */
    public static class c extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setElevation(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$e */
    public static class e extends AbstractC81461c {

        /* renamed from: h */
        public boolean f336669h = false;

        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m197974a(f14));
                return;
            }
            if (this.f336669h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f336669h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m197974a(f14)));
                } catch (IllegalAccessException e14) {
                    Log.e("ViewOscillator", "unable to setProgress", e14);
                } catch (InvocationTargetException e15) {
                    Log.e("ViewOscillator", "unable to setProgress", e15);
                }
            }
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$f */
    public static class f extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setRotation(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$g */
    public static class g extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setRotationX(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$h */
    public static class h extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setRotationY(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$i */
    public static class i extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setScaleX(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$j */
    public static class j extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setScaleY(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$k */
    public static class k extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setTranslationX(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$l */
    public static class l extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setTranslationY(m197974a(f14));
        }
    }

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$m */
    public static class m extends AbstractC81461c {
        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
            view.setTranslationZ(m197974a(f14));
        }
    }

    /* renamed from: h */
    public static AbstractC81461c m257928h(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    /* renamed from: i */
    public abstract void mo257929i(View view, float f14);

    /* compiled from: ViewOscillator.java */
    /* renamed from: x2.c$d */
    public static class d extends AbstractC81461c {
        /* renamed from: j */
        public void m257930j(View view, float f14, double d14, double d15) {
            view.setRotation(m197974a(f14) + ((float) Math.toDegrees(Math.atan2(d15, d14))));
        }

        @Override // p725x2.AbstractC81461c
        /* renamed from: i */
        public void mo257929i(View view, float f14) {
        }
    }
}
