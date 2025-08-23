package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.C18818R;
import hl3.C32369a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import tl3.C73236a;

/* loaded from: classes10.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.AbstractC3722c<V> {

    /* renamed from: j */
    public static final int f61475j = C18818R.attr.motionDurationLong2;

    /* renamed from: k */
    public static final int f61476k = C18818R.attr.motionDurationMedium4;

    /* renamed from: l */
    public static final int f61477l = C18818R.attr.motionEasingEmphasizedInterpolator;

    /* renamed from: a */
    @NonNull
    public final LinkedHashSet<InterfaceC18849b> f61478a;

    /* renamed from: b */
    public int f61479b;

    /* renamed from: c */
    public int f61480c;

    /* renamed from: d */
    public TimeInterpolator f61481d;

    /* renamed from: e */
    public TimeInterpolator f61482e;

    /* renamed from: f */
    public int f61483f;

    /* renamed from: g */
    public int f61484g;

    /* renamed from: h */
    public int f61485h;

    /* renamed from: i */
    public ViewPropertyAnimator f61486i;

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    public class C18848a extends AnimatorListenerAdapter {
        public C18848a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f61486i = null;
        }
    }

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    public interface InterfaceC18849b {
        /* renamed from: a */
        void m50006a(@NonNull View view, int i14);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f61478a = new LinkedHashSet<>();
        this.f61483f = 0;
        this.f61484g = 2;
        this.f61485h = 0;
    }

    /* renamed from: b */
    public final void m49997b(@NonNull V v14, int i14, long j14, TimeInterpolator timeInterpolator) {
        this.f61486i = v14.animate().translationY(i14).setInterpolator(timeInterpolator).setDuration(j14).setListener(new C18848a());
    }

    /* renamed from: c */
    public boolean m49998c() {
        return this.f61484g == 1;
    }

    /* renamed from: d */
    public boolean m49999d() {
        return this.f61484g == 2;
    }

    /* renamed from: e */
    public void m50000e(@NonNull V v14, int i14) {
        this.f61485h = i14;
        if (this.f61484g == 1) {
            v14.setTranslationY(this.f61483f + i14);
        }
    }

    /* renamed from: f */
    public void m50001f(@NonNull V v14) {
        m50002g(v14, true);
    }

    /* renamed from: g */
    public void m50002g(@NonNull V v14, boolean z14) {
        if (m49998c()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f61486i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v14.clearAnimation();
        }
        m50005j(v14, 1);
        int i14 = this.f61483f + this.f61485h;
        if (z14) {
            m49997b(v14, i14, this.f61480c, this.f61482e);
        } else {
            v14.setTranslationY(i14);
        }
    }

    /* renamed from: h */
    public void m50003h(@NonNull V v14) {
        m50004i(v14, true);
    }

    /* renamed from: i */
    public void m50004i(@NonNull V v14, boolean z14) {
        if (m49999d()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f61486i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v14.clearAnimation();
        }
        m50005j(v14, 2);
        if (z14) {
            m49997b(v14, 0, this.f61479b, this.f61481d);
        } else {
            v14.setTranslationY(0);
        }
    }

    /* renamed from: j */
    public final void m50005j(@NonNull V v14, int i14) {
        this.f61484g = i14;
        Iterator<InterfaceC18849b> it = this.f61478a.iterator();
        while (it.hasNext()) {
            it.next().m50006a(v14, this.f61484g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        this.f61483f = v14.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v14.getLayoutParams()).bottomMargin;
        this.f61479b = C73236a.m230851f(v14.getContext(), f61475j, 225);
        this.f61480c = C73236a.m230851f(v14.getContext(), f61476k, 175);
        Context context = v14.getContext();
        int i15 = f61477l;
        this.f61481d = C73236a.m230852g(context, i15, C32369a.f121743d);
        this.f61482e = C73236a.m230852g(v14.getContext(), i15, C32369a.f121742c);
        return super.onLayoutChild(coordinatorLayout, v14, i14);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, int i14, int i15, int i16, int i17, int i18, @NonNull int[] iArr) {
        if (i15 > 0) {
            m50001f(v14);
        } else if (i15 < 0) {
            m50003h(v14);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onStartNestedScroll(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull View view, @NonNull View view2, int i14, int i15) {
        return i14 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61478a = new LinkedHashSet<>();
        this.f61483f = 0;
        this.f61484g = 2;
        this.f61485h = 0;
    }
}
