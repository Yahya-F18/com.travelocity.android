package androidx.media3.p022ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PlayerControlViewLayoutManager.java */
/* renamed from: androidx.media3.ui.b0 */
/* loaded from: classes12.dex */
public final class C4558b0 {

    /* renamed from: A */
    public boolean f25386A;

    /* renamed from: B */
    public boolean f25387B;

    /* renamed from: a */
    public final PlayerControlView f25389a;

    /* renamed from: b */
    public final View f25390b;

    /* renamed from: c */
    public final ViewGroup f25391c;

    /* renamed from: d */
    public final ViewGroup f25392d;

    /* renamed from: e */
    public final ViewGroup f25393e;

    /* renamed from: f */
    public final ViewGroup f25394f;

    /* renamed from: g */
    public final ViewGroup f25395g;

    /* renamed from: h */
    public final ViewGroup f25396h;

    /* renamed from: i */
    public final ViewGroup f25397i;

    /* renamed from: j */
    public final View f25398j;

    /* renamed from: k */
    public final View f25399k;

    /* renamed from: l */
    public final AnimatorSet f25400l;

    /* renamed from: m */
    public final AnimatorSet f25401m;

    /* renamed from: n */
    public final AnimatorSet f25402n;

    /* renamed from: o */
    public final AnimatorSet f25403o;

    /* renamed from: p */
    public final AnimatorSet f25404p;

    /* renamed from: q */
    public final ValueAnimator f25405q;

    /* renamed from: r */
    public final ValueAnimator f25406r;

    /* renamed from: s */
    public final Runnable f25407s = new Runnable() { // from class: androidx.media3.ui.n
        @Override // java.lang.Runnable
        public final void run() {
            this.f25488d.m21936Y();
        }
    };

    /* renamed from: t */
    public final Runnable f25408t = new Runnable() { // from class: androidx.media3.ui.u
        @Override // java.lang.Runnable
        public final void run() {
            this.f25494d.m21916D();
        }
    };

    /* renamed from: u */
    public final Runnable f25409u = new Runnable() { // from class: androidx.media3.ui.v
        @Override // java.lang.Runnable
        public final void run() {
            this.f25495d.m21920H();
        }
    };

    /* renamed from: v */
    public final Runnable f25410v = new Runnable() { // from class: androidx.media3.ui.w
        @Override // java.lang.Runnable
        public final void run() {
            this.f25496d.m21919G();
        }
    };

    /* renamed from: w */
    public final Runnable f25411w = new Runnable() { // from class: androidx.media3.ui.x
        @Override // java.lang.Runnable
        public final void run() {
            this.f25497d.m21917E();
        }
    };

    /* renamed from: x */
    public final View.OnLayoutChangeListener f25412x = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.y
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
            this.f25498d.m21925N(view, i14, i15, i16, i17, i18, i19, i24, i25);
        }
    };

    /* renamed from: C */
    public boolean f25388C = true;

    /* renamed from: z */
    public int f25414z = 0;

    /* renamed from: y */
    public final List<View> f25413y = new ArrayList();

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4558b0.this.f25390b != null) {
                C4558b0.this.f25390b.setVisibility(4);
            }
            if (C4558b0.this.f25391c != null) {
                C4558b0.this.f25391c.setVisibility(4);
            }
            if (C4558b0.this.f25393e != null) {
                C4558b0.this.f25393e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C4558b0.this.f25398j instanceof DefaultTimeBar) || C4558b0.this.f25386A) {
                return;
            }
            ((DefaultTimeBar) C4558b0.this.f25398j).m21682h(250L);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4558b0.this.f25390b != null) {
                C4558b0.this.f25390b.setVisibility(0);
            }
            if (C4558b0.this.f25391c != null) {
                C4558b0.this.f25391c.setVisibility(0);
            }
            if (C4558b0.this.f25393e != null) {
                C4558b0.this.f25393e.setVisibility(C4558b0.this.f25386A ? 0 : 4);
            }
            if (!(C4558b0.this.f25398j instanceof DefaultTimeBar) || C4558b0.this.f25386A) {
                return;
            }
            ((DefaultTimeBar) C4558b0.this.f25398j).m21691s(250L);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$c */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ PlayerControlView f25417d;

        public c(PlayerControlView playerControlView) {
            this.f25417d = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4558b0.this.m21933V(1);
            if (C4558b0.this.f25387B) {
                this.f25417d.post(C4558b0.this.f25407s);
                C4558b0.this.f25387B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4558b0.this.m21933V(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$d */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ PlayerControlView f25419d;

        public d(PlayerControlView playerControlView) {
            this.f25419d = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4558b0.this.m21933V(2);
            if (C4558b0.this.f25387B) {
                this.f25419d.post(C4558b0.this.f25407s);
                C4558b0.this.f25387B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4558b0.this.m21933V(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$e */
    public class e extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ PlayerControlView f25421d;

        public e(PlayerControlView playerControlView) {
            this.f25421d = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4558b0.this.m21933V(2);
            if (C4558b0.this.f25387B) {
                this.f25421d.post(C4558b0.this.f25407s);
                C4558b0.this.f25387B = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4558b0.this.m21933V(3);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$f */
    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4558b0.this.m21933V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4558b0.this.m21933V(4);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$g */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4558b0.this.m21933V(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4558b0.this.m21933V(4);
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$h */
    public class h extends AnimatorListenerAdapter {
        public h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4558b0.this.f25394f != null) {
                C4558b0.this.f25394f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4558b0.this.f25396h != null) {
                C4558b0.this.f25396h.setVisibility(0);
                C4558b0.this.f25396h.setTranslationX(C4558b0.this.f25396h.getWidth());
                C4558b0.this.f25396h.scrollTo(C4558b0.this.f25396h.getWidth(), 0);
            }
        }
    }

    /* compiled from: PlayerControlViewLayoutManager.java */
    /* renamed from: androidx.media3.ui.b0$i */
    public class i extends AnimatorListenerAdapter {
        public i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4558b0.this.f25396h != null) {
                C4558b0.this.f25396h.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4558b0.this.f25394f != null) {
                C4558b0.this.f25394f.setVisibility(0);
            }
        }
    }

    public C4558b0(PlayerControlView playerControlView) throws Resources.NotFoundException {
        this.f25389a = playerControlView;
        this.f25390b = playerControlView.findViewById(C4548R.id.exo_controls_background);
        this.f25391c = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_center_controls);
        this.f25393e = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_bottom_bar);
        this.f25392d = viewGroup;
        this.f25397i = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_time);
        View viewFindViewById = playerControlView.findViewById(C4548R.id.exo_progress);
        this.f25398j = viewFindViewById;
        this.f25394f = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_basic_controls);
        this.f25395g = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_extra_controls);
        this.f25396h = (ViewGroup) playerControlView.findViewById(C4548R.id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = playerControlView.findViewById(C4548R.id.exo_overflow_show);
        this.f25399k = viewFindViewById2;
        View viewFindViewById3 = playerControlView.findViewById(C4548R.id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f25499d.m21927P(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f25499d.m21927P(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.a0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4558b0.m21892d(this.f25384d, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4558b0.m21894f(this.f25489d, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(C4548R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(C4548R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(C4548R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f25400l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(playerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(m21888J(0.0f, dimension, viewFindViewById)).with(m21888J(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f25401m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(playerControlView));
        animatorSet2.play(m21888J(dimension, dimension2, viewFindViewById)).with(m21888J(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f25402n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(playerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(m21888J(0.0f, dimension2, viewFindViewById)).with(m21888J(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f25403o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(m21888J(dimension, 0.0f, viewFindViewById)).with(m21888J(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f25404p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(m21888J(dimension2, 0.0f, viewFindViewById)).with(m21888J(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f25405q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4558b0.m21889a(this.f25492d, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f25406r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4558b0.m21900l(this.f25493d, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    /* renamed from: B */
    public static int m21887B(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* renamed from: J */
    public static ObjectAnimator m21888J(float f14, float f15, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f14, f15);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21889a(C4558b0 c4558b0, ValueAnimator valueAnimator) {
        c4558b0.getClass();
        c4558b0.m21939y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: d */
    public static /* synthetic */ void m21892d(C4558b0 c4558b0, ValueAnimator valueAnimator) {
        c4558b0.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c4558b0.f25390b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c4558b0.f25391c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c4558b0.f25393e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m21894f(C4558b0 c4558b0, ValueAnimator valueAnimator) {
        c4558b0.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c4558b0.f25390b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c4558b0.f25391c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c4558b0.f25393e;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m21900l(C4558b0 c4558b0, ValueAnimator valueAnimator) {
        c4558b0.getClass();
        c4558b0.m21939y(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: z */
    public static int m21913z(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: A */
    public boolean m21914A(View view) {
        return view != null && this.f25413y.contains(view);
    }

    /* renamed from: C */
    public void m21915C() {
        int i14 = this.f25414z;
        if (i14 == 3 || i14 == 2) {
            return;
        }
        m21929R();
        if (!this.f25388C) {
            m21917E();
        } else if (this.f25414z == 1) {
            m21920H();
        } else {
            m21916D();
        }
    }

    /* renamed from: D */
    public final void m21916D() {
        this.f25402n.start();
    }

    /* renamed from: E */
    public final void m21917E() {
        m21933V(2);
    }

    /* renamed from: F */
    public void m21918F() {
        int i14 = this.f25414z;
        if (i14 == 3 || i14 == 2) {
            return;
        }
        m21929R();
        m21917E();
    }

    /* renamed from: G */
    public final void m21919G() {
        this.f25400l.start();
        m21928Q(this.f25409u, DefaultTileServerConfiguration.timeout);
    }

    /* renamed from: H */
    public final void m21920H() {
        this.f25401m.start();
    }

    /* renamed from: I */
    public boolean m21921I() {
        return this.f25414z == 0 && this.f25389a.m21758e0();
    }

    /* renamed from: K */
    public void m21922K() {
        this.f25389a.addOnLayoutChangeListener(this.f25412x);
    }

    /* renamed from: L */
    public void m21923L() {
        this.f25389a.removeOnLayoutChangeListener(this.f25412x);
    }

    /* renamed from: M */
    public void m21924M(boolean z14, int i14, int i15, int i16, int i17) {
        View view = this.f25390b;
        if (view != null) {
            view.layout(0, 0, i16 - i14, i17 - i15);
        }
    }

    /* renamed from: N */
    public final void m21925N(View view, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
        boolean zM21938a0 = m21938a0();
        if (this.f25386A != zM21938a0) {
            this.f25386A = zM21938a0;
            view.post(new Runnable() { // from class: androidx.media3.ui.p
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f25490d.m21937Z();
                }
            });
        }
        boolean z14 = i16 - i14 != i24 - i18;
        if (this.f25386A || !z14) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f25491d.m21926O();
            }
        });
    }

    /* renamed from: O */
    public final void m21926O() {
        int i14;
        if (this.f25394f == null || this.f25395g == null) {
            return;
        }
        int width = (this.f25389a.getWidth() - this.f25389a.getPaddingLeft()) - this.f25389a.getPaddingRight();
        while (true) {
            if (this.f25395g.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f25395g.getChildCount() - 2;
            View childAt = this.f25395g.getChildAt(childCount);
            this.f25395g.removeViewAt(childCount);
            this.f25394f.addView(childAt, 0);
        }
        View view = this.f25399k;
        if (view != null) {
            view.setVisibility(8);
        }
        int iM21887B = m21887B(this.f25397i);
        int childCount2 = this.f25394f.getChildCount() - 1;
        for (int i15 = 0; i15 < childCount2; i15++) {
            iM21887B += m21887B(this.f25394f.getChildAt(i15));
        }
        if (iM21887B <= width) {
            ViewGroup viewGroup = this.f25396h;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f25406r.isStarted()) {
                return;
            }
            this.f25405q.cancel();
            this.f25406r.start();
            return;
        }
        View view2 = this.f25399k;
        if (view2 != null) {
            view2.setVisibility(0);
            iM21887B += m21887B(this.f25399k);
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = this.f25394f.getChildAt(i16);
            iM21887B -= m21887B(childAt2);
            arrayList.add(childAt2);
            if (iM21887B <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f25394f.removeViews(0, arrayList.size());
        for (i14 = 0; i14 < arrayList.size(); i14++) {
            this.f25395g.addView((View) arrayList.get(i14), this.f25395g.getChildCount() - 1);
        }
    }

    /* renamed from: P */
    public final void m21927P(View view) {
        m21930S();
        if (view.getId() == C4548R.id.exo_overflow_show) {
            this.f25405q.start();
        } else if (view.getId() == C4548R.id.exo_overflow_hide) {
            this.f25406r.start();
        }
    }

    /* renamed from: Q */
    public final void m21928Q(Runnable runnable, long j14) {
        if (j14 >= 0) {
            this.f25389a.postDelayed(runnable, j14);
        }
    }

    /* renamed from: R */
    public void m21929R() {
        this.f25389a.removeCallbacks(this.f25411w);
        this.f25389a.removeCallbacks(this.f25408t);
        this.f25389a.removeCallbacks(this.f25410v);
        this.f25389a.removeCallbacks(this.f25409u);
    }

    /* renamed from: S */
    public void m21930S() {
        if (this.f25414z == 3) {
            return;
        }
        m21929R();
        int showTimeoutMs = this.f25389a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f25388C) {
                m21928Q(this.f25411w, showTimeoutMs);
            } else if (this.f25414z == 1) {
                m21928Q(this.f25409u, DefaultTileServerConfiguration.timeout);
            } else {
                m21928Q(this.f25410v, showTimeoutMs);
            }
        }
    }

    /* renamed from: T */
    public void m21931T(boolean z14) {
        this.f25388C = z14;
    }

    /* renamed from: U */
    public void m21932U(View view, boolean z14) {
        if (view == null) {
            return;
        }
        if (!z14) {
            view.setVisibility(8);
            this.f25413y.remove(view);
            return;
        }
        if (this.f25386A && m21934W(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f25413y.add(view);
    }

    /* renamed from: V */
    public final void m21933V(int i14) {
        int i15 = this.f25414z;
        this.f25414z = i14;
        if (i14 == 2) {
            this.f25389a.setVisibility(8);
        } else if (i15 == 2) {
            this.f25389a.setVisibility(0);
        }
        if (i15 != i14) {
            this.f25389a.m21759f0();
        }
    }

    /* renamed from: W */
    public final boolean m21934W(View view) {
        int id4 = view.getId();
        return id4 == C4548R.id.exo_bottom_bar || id4 == C4548R.id.exo_prev || id4 == C4548R.id.exo_next || id4 == C4548R.id.exo_rew || id4 == C4548R.id.exo_rew_with_amount || id4 == C4548R.id.exo_ffwd || id4 == C4548R.id.exo_ffwd_with_amount;
    }

    /* renamed from: X */
    public void m21935X() {
        if (!this.f25389a.m21758e0()) {
            this.f25389a.setVisibility(0);
            this.f25389a.m21768o0();
            this.f25389a.m21764k0();
        }
        m21936Y();
    }

    /* renamed from: Y */
    public final void m21936Y() {
        if (!this.f25388C) {
            m21933V(0);
            m21930S();
            return;
        }
        int i14 = this.f25414z;
        if (i14 == 1) {
            this.f25403o.start();
        } else if (i14 == 2) {
            this.f25404p.start();
        } else if (i14 == 3) {
            this.f25387B = true;
        } else if (i14 == 4) {
            return;
        }
        m21930S();
    }

    /* renamed from: Z */
    public final void m21937Z() throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f25393e;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f25386A ? 0 : 4);
        }
        if (this.f25398j != null) {
            int dimensionPixelSize = this.f25389a.getResources().getDimensionPixelSize(C4548R.dimen.exo_styled_progress_margin_bottom);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25398j.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.f25386A) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f25398j.setLayoutParams(marginLayoutParams);
            }
            View view = this.f25398j;
            if (view instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (this.f25386A) {
                    defaultTimeBar.m21683i(true);
                } else {
                    int i14 = this.f25414z;
                    if (i14 == 1) {
                        defaultTimeBar.m21683i(false);
                    } else if (i14 != 3) {
                        defaultTimeBar.m21690r();
                    }
                }
            }
        }
        for (View view2 : this.f25413y) {
            view2.setVisibility((this.f25386A && m21934W(view2)) ? 4 : 0);
        }
    }

    /* renamed from: a0 */
    public final boolean m21938a0() {
        int width = (this.f25389a.getWidth() - this.f25389a.getPaddingLeft()) - this.f25389a.getPaddingRight();
        int height = (this.f25389a.getHeight() - this.f25389a.getPaddingBottom()) - this.f25389a.getPaddingTop();
        int iM21887B = m21887B(this.f25391c);
        ViewGroup viewGroup = this.f25391c;
        int paddingLeft = iM21887B - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f25391c.getPaddingRight() : 0);
        int iM21913z = m21913z(this.f25391c);
        ViewGroup viewGroup2 = this.f25391c;
        return width <= Math.max(paddingLeft, m21887B(this.f25397i) + m21887B(this.f25399k)) || height <= (iM21913z - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f25391c.getPaddingBottom() : 0)) + (m21913z(this.f25392d) * 2);
    }

    /* renamed from: y */
    public final void m21939y(float f14) {
        if (this.f25396h != null) {
            this.f25396h.setTranslationX((int) (r0.getWidth() * (1.0f - f14)));
        }
        ViewGroup viewGroup = this.f25397i;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f - f14);
        }
        ViewGroup viewGroup2 = this.f25394f;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f14);
        }
    }
}
