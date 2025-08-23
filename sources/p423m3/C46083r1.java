package p423m3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p052c3.C7442c;
import p423m3.C46032e2;
import p631u4.C74756a;

/* compiled from: WindowInsetsAnimationCompat.java */
/* renamed from: m3.r1 */
/* loaded from: classes.dex */
public final class C46083r1 {

    /* renamed from: a */
    public e f185047a;

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* renamed from: m3.r1$c */
    public static class c extends e {

        /* renamed from: e */
        public static final Interpolator f185052e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* renamed from: f */
        public static final Interpolator f185053f = new C74756a();

        /* renamed from: g */
        public static final Interpolator f185054g = new DecelerateInterpolator();

        /* compiled from: WindowInsetsAnimationCompat.java */
        /* renamed from: m3.r1$c$a */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a */
            public final b f185055a;

            /* renamed from: b */
            public C46032e2 f185056b;

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: m3.r1$c$a$a, reason: collision with other inner class name */
            public class C89954a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: d */
                public final /* synthetic */ C46083r1 f185057d;

                /* renamed from: e */
                public final /* synthetic */ C46032e2 f185058e;

                /* renamed from: f */
                public final /* synthetic */ C46032e2 f185059f;

                /* renamed from: g */
                public final /* synthetic */ int f185060g;

                /* renamed from: h */
                public final /* synthetic */ View f185061h;

                public C89954a(C46083r1 c46083r1, C46032e2 c46032e2, C46032e2 c46032e22, int i14, View view) {
                    this.f185057d = c46083r1;
                    this.f185058e = c46032e2;
                    this.f185059f = c46032e22;
                    this.f185060g = i14;
                    this.f185061h = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f185057d.m145393e(valueAnimator.getAnimatedFraction());
                    c.m145405k(this.f185061h, c.m145409o(this.f185058e, this.f185059f, this.f185057d.m145391b(), this.f185060g), Collections.singletonList(this.f185057d));
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: m3.r1$c$a$b */
            public class b extends AnimatorListenerAdapter {

                /* renamed from: d */
                public final /* synthetic */ C46083r1 f185063d;

                /* renamed from: e */
                public final /* synthetic */ View f185064e;

                public b(C46083r1 c46083r1, View view) {
                    this.f185063d = c46083r1;
                    this.f185064e = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f185063d.m145393e(1.0f);
                    c.m145403i(this.f185064e, this.f185063d);
                }
            }

            /* compiled from: WindowInsetsAnimationCompat.java */
            /* renamed from: m3.r1$c$a$c, reason: collision with other inner class name */
            public class RunnableC89955c implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ View f185066d;

                /* renamed from: e */
                public final /* synthetic */ C46083r1 f185067e;

                /* renamed from: f */
                public final /* synthetic */ a f185068f;

                /* renamed from: g */
                public final /* synthetic */ ValueAnimator f185069g;

                public RunnableC89955c(View view, C46083r1 c46083r1, a aVar, ValueAnimator valueAnimator) {
                    this.f185066d = view;
                    this.f185067e = c46083r1;
                    this.f185068f = aVar;
                    this.f185069g = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m145406l(this.f185066d, this.f185067e, this.f185068f);
                    this.f185069g.start();
                }
            }

            public a(@NonNull View view, @NonNull b bVar) {
                this.f185055a = bVar;
                C46032e2 c46032e2M144965F = C46023c1.m144965F(view);
                this.f185056b = c46032e2M144965F != null ? new C46032e2.b(c46032e2M144965F).m145196a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f185056b = C46032e2.m145172y(windowInsets, view);
                    return c.m145407m(view, windowInsets);
                }
                C46032e2 c46032e2M145172y = C46032e2.m145172y(windowInsets, view);
                if (this.f185056b == null) {
                    this.f185056b = C46023c1.m144965F(view);
                }
                if (this.f185056b == null) {
                    this.f185056b = c46032e2M145172y;
                    return c.m145407m(view, windowInsets);
                }
                b bVarM145408n = c.m145408n(view);
                if (bVarM145408n != null && Objects.equals(bVarM145408n.f185050d, windowInsets)) {
                    return c.m145407m(view, windowInsets);
                }
                int iM145399e = c.m145399e(c46032e2M145172y, this.f185056b);
                if (iM145399e == 0) {
                    return c.m145407m(view, windowInsets);
                }
                C46032e2 c46032e2 = this.f185056b;
                C46083r1 c46083r1 = new C46083r1(iM145399e, c.m145401g(iM145399e, c46032e2M145172y, c46032e2), 160L);
                c46083r1.m145393e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c46083r1.m145390a());
                a aVarM145400f = c.m145400f(c46032e2M145172y, c46032e2, iM145399e);
                c.m145404j(view, c46083r1, windowInsets, false);
                duration.addUpdateListener(new C89954a(c46083r1, c46032e2M145172y, c46032e2, iM145399e, view));
                duration.addListener(new b(c46083r1, view));
                ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(view, new RunnableC89955c(view, c46083r1, aVarM145400f, duration));
                this.f185056b = c46032e2M145172y;
                return c.m145407m(view, windowInsets);
            }
        }

        public c(int i14, Interpolator interpolator, long j14) {
            super(i14, interpolator, j14);
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: e */
        public static int m145399e(@NonNull C46032e2 c46032e2, @NonNull C46032e2 c46032e22) {
            int i14 = 0;
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if (!c46032e2.m145178f(i15).equals(c46032e22.m145178f(i15))) {
                    i14 |= i15;
                }
            }
            return i14;
        }

        @NonNull
        /* renamed from: f */
        public static a m145400f(@NonNull C46032e2 c46032e2, @NonNull C46032e2 c46032e22, int i14) {
            C7442c c7442cM145178f = c46032e2.m145178f(i14);
            C7442c c7442cM145178f2 = c46032e22.m145178f(i14);
            return new a(C7442c.m31281b(Math.min(c7442cM145178f.f38452a, c7442cM145178f2.f38452a), Math.min(c7442cM145178f.f38453b, c7442cM145178f2.f38453b), Math.min(c7442cM145178f.f38454c, c7442cM145178f2.f38454c), Math.min(c7442cM145178f.f38455d, c7442cM145178f2.f38455d)), C7442c.m31281b(Math.max(c7442cM145178f.f38452a, c7442cM145178f2.f38452a), Math.max(c7442cM145178f.f38453b, c7442cM145178f2.f38453b), Math.max(c7442cM145178f.f38454c, c7442cM145178f2.f38454c), Math.max(c7442cM145178f.f38455d, c7442cM145178f2.f38455d)));
        }

        /* renamed from: g */
        public static Interpolator m145401g(int i14, C46032e2 c46032e2, C46032e2 c46032e22) {
            return (i14 & 8) != 0 ? c46032e2.m145178f(C46032e2.l.m145237d()).f38455d > c46032e22.m145178f(C46032e2.l.m145237d()).f38455d ? f185052e : f185053f : f185054g;
        }

        @NonNull
        /* renamed from: h */
        public static View.OnApplyWindowInsetsListener m145402h(@NonNull View view, @NonNull b bVar) {
            return new a(view, bVar);
        }

        /* renamed from: i */
        public static void m145403i(@NonNull View view, @NonNull C46083r1 c46083r1) {
            b bVarM145408n = m145408n(view);
            if (bVarM145408n != null) {
                bVarM145408n.mo7532b(c46083r1);
                if (bVarM145408n.m145398a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    m145403i(viewGroup.getChildAt(i14), c46083r1);
                }
            }
        }

        /* renamed from: j */
        public static void m145404j(View view, C46083r1 c46083r1, WindowInsets windowInsets, boolean z14) {
            b bVarM145408n = m145408n(view);
            if (bVarM145408n != null) {
                bVarM145408n.f185050d = windowInsets;
                if (!z14) {
                    bVarM145408n.mo7533c(c46083r1);
                    z14 = bVarM145408n.m145398a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    m145404j(viewGroup.getChildAt(i14), c46083r1, windowInsets, z14);
                }
            }
        }

        /* renamed from: k */
        public static void m145405k(@NonNull View view, @NonNull C46032e2 c46032e2, @NonNull List<C46083r1> list) {
            b bVarM145408n = m145408n(view);
            if (bVarM145408n != null) {
                c46032e2 = bVarM145408n.mo7534d(c46032e2, list);
                if (bVarM145408n.m145398a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    m145405k(viewGroup.getChildAt(i14), c46032e2, list);
                }
            }
        }

        /* renamed from: l */
        public static void m145406l(View view, C46083r1 c46083r1, a aVar) {
            b bVarM145408n = m145408n(view);
            if (bVarM145408n != null) {
                bVarM145408n.mo7535e(c46083r1, aVar);
                if (bVarM145408n.m145398a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                    m145406l(viewGroup.getChildAt(i14), c46083r1, aVar);
                }
            }
        }

        @NonNull
        /* renamed from: m */
        public static WindowInsets m145407m(@NonNull View view, @NonNull WindowInsets windowInsets) {
            return view.getTag(C3728R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* renamed from: n */
        public static b m145408n(View view) {
            Object tag = view.getTag(C3728R.id.tag_window_insets_animation_callback);
            if (tag instanceof a) {
                return ((a) tag).f185055a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        /* renamed from: o */
        public static C46032e2 m145409o(C46032e2 c46032e2, C46032e2 c46032e22, float f14, int i14) {
            C46032e2.b bVar = new C46032e2.b(c46032e2);
            for (int i15 = 1; i15 <= 256; i15 <<= 1) {
                if ((i14 & i15) == 0) {
                    bVar.m145197b(i15, c46032e2.m145178f(i15));
                } else {
                    C7442c c7442cM145178f = c46032e2.m145178f(i15);
                    C7442c c7442cM145178f2 = c46032e22.m145178f(i15);
                    float f15 = 1.0f - f14;
                    bVar.m145197b(i15, C46032e2.m145170p(c7442cM145178f, (int) (((c7442cM145178f.f38452a - c7442cM145178f2.f38452a) * f15) + 0.5d), (int) (((c7442cM145178f.f38453b - c7442cM145178f2.f38453b) * f15) + 0.5d), (int) (((c7442cM145178f.f38454c - c7442cM145178f2.f38454c) * f15) + 0.5d), (int) (((c7442cM145178f.f38455d - c7442cM145178f2.f38455d) * f15) + 0.5d)));
                }
            }
            return bVar.m145196a();
        }

        /* renamed from: p */
        public static void m145410p(@NonNull View view, b bVar) {
            Object tag = view.getTag(C3728R.id.tag_on_apply_window_listener);
            if (bVar == null) {
                view.setTag(C3728R.id.tag_window_insets_animation_callback, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM145402h = m145402h(view, bVar);
            view.setTag(C3728R.id.tag_window_insets_animation_callback, onApplyWindowInsetsListenerM145402h);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM145402h);
            }
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* renamed from: m3.r1$e */
    public static class e {

        /* renamed from: a */
        public final int f185076a;

        /* renamed from: b */
        public float f185077b;

        /* renamed from: c */
        public final Interpolator f185078c;

        /* renamed from: d */
        public final long f185079d;

        public e(int i14, Interpolator interpolator, long j14) {
            this.f185076a = i14;
            this.f185078c = interpolator;
            this.f185079d = j14;
        }

        /* renamed from: a */
        public long mo145415a() {
            return this.f185079d;
        }

        /* renamed from: b */
        public float mo145416b() {
            Interpolator interpolator = this.f185078c;
            return interpolator != null ? interpolator.getInterpolation(this.f185077b) : this.f185077b;
        }

        /* renamed from: c */
        public int mo145417c() {
            return this.f185076a;
        }

        /* renamed from: d */
        public void mo145418d(float f14) {
            this.f185077b = f14;
        }
    }

    public C46083r1(int i14, Interpolator interpolator, long j14) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f185047a = new d(i14, interpolator, j14);
        } else {
            this.f185047a = new c(i14, interpolator, j14);
        }
    }

    /* renamed from: d */
    public static void m145388d(@NonNull View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.m145414h(view, bVar);
        } else {
            c.m145410p(view, bVar);
        }
    }

    /* renamed from: f */
    public static C46083r1 m145389f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C46083r1(windowInsetsAnimation);
    }

    /* renamed from: a */
    public long m145390a() {
        return this.f185047a.mo145415a();
    }

    /* renamed from: b */
    public float m145391b() {
        return this.f185047a.mo145416b();
    }

    /* renamed from: c */
    public int m145392c() {
        return this.f185047a.mo145417c();
    }

    /* renamed from: e */
    public void m145393e(float f14) {
        this.f185047a.mo145418d(f14);
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* renamed from: m3.r1$d */
    public static class d extends e {

        /* renamed from: e */
        @NonNull
        public final WindowInsetsAnimation f185071e;

        /* compiled from: WindowInsetsAnimationCompat.java */
        /* renamed from: m3.r1$d$a */
        public static class a extends WindowInsetsAnimation$Callback {

            /* renamed from: a */
            public final b f185072a;

            /* renamed from: b */
            public List<C46083r1> f185073b;

            /* renamed from: c */
            public ArrayList<C46083r1> f185074c;

            /* renamed from: d */
            public final HashMap<WindowInsetsAnimation, C46083r1> f185075d;

            public a(@NonNull b bVar) {
                super(bVar.m145398a());
                this.f185075d = new HashMap<>();
                this.f185072a = bVar;
            }

            @NonNull
            /* renamed from: a */
            public final C46083r1 m145419a(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                C46083r1 c46083r1 = this.f185075d.get(windowInsetsAnimation);
                if (c46083r1 != null) {
                    return c46083r1;
                }
                C46083r1 c46083r1M145389f = C46083r1.m145389f(windowInsetsAnimation);
                this.f185075d.put(windowInsetsAnimation, c46083r1M145389f);
                return c46083r1M145389f;
            }

            public void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f185072a.mo7532b(m145419a(windowInsetsAnimation));
                this.f185075d.remove(windowInsetsAnimation);
            }

            public void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                this.f185072a.mo7533c(m145419a(windowInsetsAnimation));
            }

            @NonNull
            public WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                ArrayList<C46083r1> arrayList = this.f185074c;
                if (arrayList == null) {
                    ArrayList<C46083r1> arrayList2 = new ArrayList<>(list.size());
                    this.f185074c = arrayList2;
                    this.f185073b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM145149a = C46024c2.m145149a(list.get(size));
                    C46083r1 c46083r1M145419a = m145419a(windowInsetsAnimationM145149a);
                    c46083r1M145419a.m145393e(windowInsetsAnimationM145149a.getFraction());
                    this.f185074c.add(c46083r1M145419a);
                }
                return this.f185072a.mo7534d(C46032e2.m145171x(windowInsets), this.f185073b).m145194w();
            }

            @NonNull
            public WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                return this.f185072a.mo7535e(m145419a(windowInsetsAnimation), a.m145394d(bounds)).m145397c();
            }
        }

        public d(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f185071e = windowInsetsAnimation;
        }

        @NonNull
        /* renamed from: e */
        public static WindowInsetsAnimation.Bounds m145411e(@NonNull a aVar) {
            C46020b2.m144953a();
            return C46016a2.m144930a(aVar.m145395a().m31284e(), aVar.m145396b().m31284e());
        }

        @NonNull
        /* renamed from: f */
        public static C7442c m145412f(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return C7442c.m31283d(bounds.getUpperBound());
        }

        @NonNull
        /* renamed from: g */
        public static C7442c m145413g(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return C7442c.m31283d(bounds.getLowerBound());
        }

        /* renamed from: h */
        public static void m145414h(@NonNull View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // p423m3.C46083r1.e
        /* renamed from: a */
        public long mo145415a() {
            return this.f185071e.getDurationMillis();
        }

        @Override // p423m3.C46083r1.e
        /* renamed from: b */
        public float mo145416b() {
            return this.f185071e.getInterpolatedFraction();
        }

        @Override // p423m3.C46083r1.e
        /* renamed from: c */
        public int mo145417c() {
            return this.f185071e.getTypeMask();
        }

        @Override // p423m3.C46083r1.e
        /* renamed from: d */
        public void mo145418d(float f14) {
            this.f185071e.setFraction(f14);
        }

        public d(int i14, Interpolator interpolator, long j14) {
            this(C46111z1.m145475a(i14, interpolator, j14));
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* renamed from: m3.r1$a */
    public static final class a {

        /* renamed from: a */
        public final C7442c f185048a;

        /* renamed from: b */
        public final C7442c f185049b;

        public a(@NonNull C7442c c7442c, @NonNull C7442c c7442c2) {
            this.f185048a = c7442c;
            this.f185049b = c7442c2;
        }

        @NonNull
        /* renamed from: d */
        public static a m145394d(@NonNull WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        @NonNull
        /* renamed from: a */
        public C7442c m145395a() {
            return this.f185048a;
        }

        @NonNull
        /* renamed from: b */
        public C7442c m145396b() {
            return this.f185049b;
        }

        @NonNull
        /* renamed from: c */
        public WindowInsetsAnimation.Bounds m145397c() {
            return d.m145411e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f185048a + " upper=" + this.f185049b + "}";
        }

        public a(@NonNull WindowInsetsAnimation.Bounds bounds) {
            this.f185048a = d.m145413g(bounds);
            this.f185049b = d.m145412f(bounds);
        }
    }

    public C46083r1(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f185047a = new d(windowInsetsAnimation);
        }
    }

    /* compiled from: WindowInsetsAnimationCompat.java */
    /* renamed from: m3.r1$b */
    public static abstract class b {

        /* renamed from: d */
        public WindowInsets f185050d;

        /* renamed from: e */
        public final int f185051e;

        public b(int i14) {
            this.f185051e = i14;
        }

        /* renamed from: a */
        public final int m145398a() {
            return this.f185051e;
        }

        @NonNull
        /* renamed from: d */
        public abstract C46032e2 mo7534d(@NonNull C46032e2 c46032e2, @NonNull List<C46083r1> list);

        /* renamed from: b */
        public void mo7532b(@NonNull C46083r1 c46083r1) {
        }

        /* renamed from: c */
        public void mo7533c(@NonNull C46083r1 c46083r1) {
        }

        @NonNull
        /* renamed from: e */
        public a mo7535e(@NonNull C46083r1 c46083r1, @NonNull a aVar) {
            return aVar;
        }
    }
}
