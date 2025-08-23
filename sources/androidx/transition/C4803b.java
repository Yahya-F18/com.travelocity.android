package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import p172d8.C21342i;
import p172d8.C21349p;
import p423m3.C46023c1;

/* compiled from: Fade.java */
/* renamed from: androidx.transition.b */
/* loaded from: classes12.dex */
public class C4803b extends AbstractC4811j {

    /* compiled from: Fade.java */
    /* renamed from: androidx.transition.b$a */
    public class a extends C4807f {

        /* renamed from: d */
        public final /* synthetic */ View f26448d;

        public a(View view) {
            this.f26448d = view;
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            C21349p.m62726g(this.f26448d, 1.0f);
            C21349p.m62720a(this.f26448d);
            abstractC4806e.mo22996S(this);
        }
    }

    /* compiled from: Fade.java */
    /* renamed from: androidx.transition.b$b */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final View f26450d;

        /* renamed from: e */
        public boolean f26451e = false;

        public b(View view) {
            this.f26450d = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C21349p.m62726g(this.f26450d, 1.0f);
            if (this.f26451e) {
                this.f26450d.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C46023c1.m144982O(this.f26450d) && this.f26450d.getLayerType() == 0) {
                this.f26451e = true;
                this.f26450d.setLayerType(2, null);
            }
        }
    }

    public C4803b(int i14) {
        m23062l0(i14);
    }

    /* renamed from: n0 */
    public static float m22968n0(C21342i c21342i, float f14) {
        Float f15;
        return (c21342i == null || (f15 = (Float) c21342i.f73629a.get("android:fade:transitionAlpha")) == null) ? f14 : f15.floatValue();
    }

    @Override // androidx.transition.AbstractC4811j
    /* renamed from: h0 */
    public Animator mo22969h0(ViewGroup viewGroup, View view, C21342i c21342i, C21342i c21342i2) {
        float fM22968n0 = m22968n0(c21342i, 0.0f);
        return m22971m0(view, fM22968n0 != 1.0f ? fM22968n0 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.AbstractC4811j, androidx.transition.AbstractC4806e
    /* renamed from: j */
    public void mo22947j(@NonNull C21342i c21342i) {
        super.mo22947j(c21342i);
        c21342i.f73629a.put("android:fade:transitionAlpha", Float.valueOf(C21349p.m62722c(c21342i.f73630b)));
    }

    @Override // androidx.transition.AbstractC4811j
    /* renamed from: j0 */
    public Animator mo22970j0(ViewGroup viewGroup, View view, C21342i c21342i, C21342i c21342i2) {
        C21349p.m62724e(view);
        return m22971m0(view, m22968n0(c21342i, 1.0f), 0.0f);
    }

    /* renamed from: m0 */
    public final Animator m22971m0(View view, float f14, float f15) {
        if (f14 == f15) {
            return null;
        }
        C21349p.m62726g(view, f14);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C21349p.f73639b, f15);
        objectAnimatorOfFloat.addListener(new b(view));
        mo23004a(new a(view));
        return objectAnimatorOfFloat;
    }

    public C4803b() {
    }
}
