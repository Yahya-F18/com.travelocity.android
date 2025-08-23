package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.circularreveal.C18906a;
import com.google.android.material.circularreveal.C18907b;
import com.google.android.material.circularreveal.InterfaceC18908c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import hl3.C32369a;
import hl3.C32370b;
import hl3.C32371c;
import hl3.C32372d;
import hl3.C32373e;
import hl3.C32376h;
import hl3.C32377i;
import hl3.C32378j;
import java.util.ArrayList;
import java.util.List;
import p423m3.C46023c1;
import sl3.C69304a;

@Deprecated
/* loaded from: classes10.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final Rect f63196c;

    /* renamed from: d */
    public final RectF f63197d;

    /* renamed from: e */
    public final RectF f63198e;

    /* renamed from: f */
    public final int[] f63199f;

    /* renamed from: g */
    public float f63200g;

    /* renamed from: h */
    public float f63201h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    public class C19108a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ boolean f63202d;

        /* renamed from: e */
        public final /* synthetic */ View f63203e;

        /* renamed from: f */
        public final /* synthetic */ View f63204f;

        public C19108a(boolean z14, View view, View view2) {
            this.f63202d = z14;
            this.f63203e = view;
            this.f63204f = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f63202d) {
                return;
            }
            this.f63203e.setVisibility(4);
            this.f63204f.setAlpha(1.0f);
            this.f63204f.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f63202d) {
                this.f63203e.setVisibility(0);
                this.f63204f.setAlpha(0.0f);
                this.f63204f.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    public class C19109b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: d */
        public final /* synthetic */ View f63206d;

        public C19109b(View view) {
            this.f63206d = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f63206d.invalidate();
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    public class C19110c extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC18908c f63208d;

        /* renamed from: e */
        public final /* synthetic */ Drawable f63209e;

        public C19110c(InterfaceC18908c interfaceC18908c, Drawable drawable) {
            this.f63208d = interfaceC18908c;
            this.f63209e = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f63208d.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f63208d.setCircularRevealOverlayDrawable(this.f63209e);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    public class C19111d extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC18908c f63211d;

        public C19111d(InterfaceC18908c interfaceC18908c) {
            this.f63211d = interfaceC18908c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC18908c.e revealInfo = this.f63211d.getRevealInfo();
            revealInfo.f61929c = Float.MAX_VALUE;
            this.f63211d.setRevealInfo(revealInfo);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    public static class C19112e {

        /* renamed from: a */
        public C32376h f63213a;

        /* renamed from: b */
        public C32378j f63214b;
    }

    public FabTransformationBehavior() {
        this.f63196c = new Rect();
        this.f63197d = new RectF();
        this.f63198e = new RectF();
        this.f63199f = new int[2];
    }

    /* renamed from: A */
    public abstract C19112e mo52094A(Context context, boolean z14);

    /* renamed from: B */
    public final ViewGroup m52095B(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* renamed from: f */
    public AnimatorSet mo52093f(@NonNull View view, @NonNull View view2, boolean z14, boolean z15) {
        C19112e c19112eMo52094A = mo52094A(view2.getContext(), z14);
        if (z14) {
            this.f63200g = view.getTranslationX();
            this.f63201h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m52109t(view, view2, z14, z15, c19112eMo52094A, arrayList, arrayList2);
        RectF rectF = this.f63197d;
        m52114y(view, view2, z14, z15, c19112eMo52094A, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m52108s(view, view2, z14, c19112eMo52094A, arrayList);
        m52111v(view, view2, z14, z15, c19112eMo52094A, arrayList, arrayList2);
        m52110u(view, view2, z14, z15, c19112eMo52094A, fWidth, fHeight, arrayList, arrayList2);
        m52107r(view, view2, z14, z15, c19112eMo52094A, arrayList, arrayList2);
        m52106q(view, view2, z14, z15, c19112eMo52094A, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C32370b.m95831a(animatorSet, arrayList);
        animatorSet.addListener(new C19108a(z14, view2, view));
        int size = arrayList2.size();
        for (int i14 = 0; i14 < size; i14++) {
            animatorSet.addListener(arrayList2.get(i14));
        }
        return animatorSet;
    }

    /* renamed from: g */
    public final ViewGroup m52096g(@NonNull View view) {
        View viewFindViewById = view.findViewById(C18818R.id.mtrl_child_content_container);
        return viewFindViewById != null ? m52095B(viewFindViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m52095B(((ViewGroup) view).getChildAt(0)) : m52095B(view);
    }

    /* renamed from: h */
    public final void m52097h(@NonNull View view, @NonNull C19112e c19112e, @NonNull C32377i c32377i, @NonNull C32377i c32377i2, float f14, float f15, float f16, float f17, @NonNull RectF rectF) {
        float fM52104o = m52104o(c19112e, c32377i, f14, f16);
        float fM52104o2 = m52104o(c19112e, c32377i2, f15, f17);
        Rect rect = this.f63196c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f63197d;
        rectF2.set(rect);
        RectF rectF3 = this.f63198e;
        m52105p(view, rectF3);
        rectF3.offset(fM52104o, fM52104o2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: i */
    public final void m52098i(@NonNull View view, @NonNull RectF rectF) {
        m52105p(view, rectF);
        rectF.offset(this.f63200g, this.f63201h);
    }

    @NonNull
    /* renamed from: j */
    public final Pair<C32377i, C32377i> m52099j(float f14, float f15, boolean z14, @NonNull C19112e c19112e) {
        C32377i c32377iM95844e;
        C32377i c32377iM95844e2;
        if (f14 == 0.0f || f15 == 0.0f) {
            c32377iM95844e = c19112e.f63213a.m95844e("translationXLinear");
            c32377iM95844e2 = c19112e.f63213a.m95844e("translationYLinear");
        } else if ((!z14 || f15 >= 0.0f) && (z14 || f15 <= 0.0f)) {
            c32377iM95844e = c19112e.f63213a.m95844e("translationXCurveDownwards");
            c32377iM95844e2 = c19112e.f63213a.m95844e("translationYCurveDownwards");
        } else {
            c32377iM95844e = c19112e.f63213a.m95844e("translationXCurveUpwards");
            c32377iM95844e2 = c19112e.f63213a.m95844e("translationYCurveUpwards");
        }
        return new Pair<>(c32377iM95844e, c32377iM95844e2);
    }

    /* renamed from: k */
    public final float m52100k(@NonNull View view, @NonNull View view2, @NonNull C32378j c32378j) {
        RectF rectF = this.f63197d;
        RectF rectF2 = this.f63198e;
        m52098i(view, rectF);
        m52105p(view2, rectF2);
        rectF2.offset(-m52102m(view, view2, c32378j), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: l */
    public final float m52101l(@NonNull View view, @NonNull View view2, @NonNull C32378j c32378j) {
        RectF rectF = this.f63197d;
        RectF rectF2 = this.f63198e;
        m52098i(view, rectF);
        m52105p(view2, rectF2);
        rectF2.offset(0.0f, -m52103n(view, view2, c32378j));
        return rectF.centerY() - rectF2.top;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean layoutDependsOn(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    /* renamed from: m */
    public final float m52102m(@NonNull View view, @NonNull View view2, @NonNull C32378j c32378j) {
        float fCenterX;
        float fCenterX2;
        float f14;
        RectF rectF = this.f63197d;
        RectF rectF2 = this.f63198e;
        m52098i(view, rectF);
        m52105p(view2, rectF2);
        int i14 = c32378j.f121760a & 7;
        if (i14 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i14 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i14 != 5) {
                f14 = 0.0f;
                return f14 + c32378j.f121761b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f14 = fCenterX - fCenterX2;
        return f14 + c32378j.f121761b;
    }

    /* renamed from: n */
    public final float m52103n(@NonNull View view, @NonNull View view2, @NonNull C32378j c32378j) {
        float fCenterY;
        float fCenterY2;
        float f14;
        RectF rectF = this.f63197d;
        RectF rectF2 = this.f63198e;
        m52098i(view, rectF);
        m52105p(view2, rectF2);
        int i14 = c32378j.f121760a & 112;
        if (i14 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i14 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i14 != 80) {
                f14 = 0.0f;
                return f14 + c32378j.f121762c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f14 = fCenterY - fCenterY2;
        return f14 + c32378j.f121762c;
    }

    /* renamed from: o */
    public final float m52104o(@NonNull C19112e c19112e, @NonNull C32377i c32377i, float f14, float f15) {
        long jM95852c = c32377i.m95852c();
        long jM95853d = c32377i.m95853d();
        C32377i c32377iM95844e = c19112e.f63213a.m95844e("expansion");
        return C32369a.m95828a(f14, f15, c32377i.m95854e().getInterpolation((((c32377iM95844e.m95852c() + c32377iM95844e.m95853d()) + 17) - jM95852c) / jM95853d));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
        if (c3725f.f21006h == 0) {
            c3725f.f21006h = 80;
        }
    }

    /* renamed from: p */
    public final void m52105p(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f63199f);
        rectF.offsetTo(r3[0], r3[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: q */
    public final void m52106q(View view, View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupM52096g;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC18908c) && C18907b.f61922a == 0) || (viewGroupM52096g = m52096g(view2)) == null) {
                return;
            }
            if (z14) {
                if (!z15) {
                    C32372d.f121746a.set(viewGroupM52096g, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM52096g, C32372d.f121746a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM52096g, C32372d.f121746a, 0.0f);
            }
            c19112e.f63213a.m95844e("contentFade").m95851a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final void m52107r(@NonNull View view, View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof InterfaceC18908c) {
            InterfaceC18908c interfaceC18908c = (InterfaceC18908c) view2;
            int iM52115z = m52115z(view);
            int i14 = 16777215 & iM52115z;
            if (z14) {
                if (!z15) {
                    interfaceC18908c.setCircularRevealScrimColor(iM52115z);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC18908c, InterfaceC18908c.d.f61926a, i14);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(interfaceC18908c, InterfaceC18908c.d.f61926a, iM52115z);
            }
            objectAnimatorOfInt.setEvaluator(C32371c.m95832b());
            c19112e.f63213a.m95844e("color").m95851a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    /* renamed from: s */
    public final void m52108s(@NonNull View view, @NonNull View view2, boolean z14, @NonNull C19112e c19112e, @NonNull List<Animator> list) {
        float fM52102m = m52102m(view, view2, c19112e.f63214b);
        float fM52103n = m52103n(view, view2, c19112e.f63214b);
        Pair<C32377i, C32377i> pairM52099j = m52099j(fM52102m, fM52103n, z14, c19112e);
        C32377i c32377i = (C32377i) pairM52099j.first;
        C32377i c32377i2 = (C32377i) pairM52099j.second;
        Property property = View.TRANSLATION_X;
        if (!z14) {
            fM52102m = this.f63200g;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM52102m);
        Property property2 = View.TRANSLATION_Y;
        if (!z14) {
            fM52103n = this.f63201h;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM52103n);
        c32377i.m95851a(objectAnimatorOfFloat);
        c32377i2.m95851a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @TargetApi(21)
    /* renamed from: t */
    public final void m52109t(View view, @NonNull View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM145034u = C46023c1.m145034u(view2) - C46023c1.m145034u(view);
        if (z14) {
            if (!z15) {
                view2.setTranslationZ(-fM145034u);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM145034u);
        }
        c19112e.f63213a.m95844e("elevation").m95851a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final void m52110u(@NonNull View view, View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, float f14, float f15, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        Animator animatorM50605a;
        if (view2 instanceof InterfaceC18908c) {
            InterfaceC18908c interfaceC18908c = (InterfaceC18908c) view2;
            float fM52100k = m52100k(view, view2, c19112e.f63214b);
            float fM52101l = m52101l(view, view2, c19112e.f63214b);
            ((FloatingActionButton) view).m50850i(this.f63196c);
            float fWidth = this.f63196c.width() / 2.0f;
            C32377i c32377iM95844e = c19112e.f63213a.m95844e("expansion");
            if (z14) {
                if (!z15) {
                    interfaceC18908c.setRevealInfo(new InterfaceC18908c.e(fM52100k, fM52101l, fWidth));
                }
                if (z15) {
                    fWidth = interfaceC18908c.getRevealInfo().f61929c;
                }
                animatorM50605a = C18906a.m50605a(interfaceC18908c, fM52100k, fM52101l, C69304a.m216514b(fM52100k, fM52101l, 0.0f, 0.0f, f14, f15));
                animatorM50605a.addListener(new C19111d(interfaceC18908c));
                m52113x(view2, c32377iM95844e.m95852c(), (int) fM52100k, (int) fM52101l, fWidth, list);
            } else {
                float f16 = interfaceC18908c.getRevealInfo().f61929c;
                Animator animatorM50605a2 = C18906a.m50605a(interfaceC18908c, fM52100k, fM52101l, fWidth);
                int i14 = (int) fM52100k;
                int i15 = (int) fM52101l;
                m52113x(view2, c32377iM95844e.m95852c(), i14, i15, f16, list);
                m52112w(view2, c32377iM95844e.m95852c(), c32377iM95844e.m95853d(), c19112e.f63213a.m95845f(), i14, i15, fWidth, list);
                animatorM50605a = animatorM50605a2;
            }
            c32377iM95844e.m95851a(animatorM50605a);
            list.add(animatorM50605a);
            list2.add(C18906a.m50606b(interfaceC18908c));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final void m52111v(View view, View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, @NonNull List<Animator> list, @NonNull List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof InterfaceC18908c) && (view instanceof ImageView)) {
            InterfaceC18908c interfaceC18908c = (InterfaceC18908c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z14) {
                if (!z15) {
                    drawable.setAlpha(SuggestionResultType.REGION);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C32373e.f121747b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, C32373e.f121747b, SuggestionResultType.REGION);
            }
            objectAnimatorOfInt.addUpdateListener(new C19109b(view2));
            c19112e.f63213a.m95844e("iconFade").m95851a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new C19110c(interfaceC18908c, drawable));
        }
    }

    /* renamed from: w */
    public final void m52112w(View view, long j14, long j15, long j16, int i14, int i15, float f14, @NonNull List<Animator> list) {
        long j17 = j14 + j15;
        if (j17 < j16) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i14, i15, f14, f14);
            animatorCreateCircularReveal.setStartDelay(j17);
            animatorCreateCircularReveal.setDuration(j16 - j17);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* renamed from: x */
    public final void m52113x(View view, long j14, int i14, int i15, float f14, @NonNull List<Animator> list) {
        if (j14 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i14, i15, f14, f14);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j14);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* renamed from: y */
    public final void m52114y(@NonNull View view, @NonNull View view2, boolean z14, boolean z15, @NonNull C19112e c19112e, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2, @NonNull RectF rectF) {
        C32377i c32377i;
        C32377i c32377i2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM52102m = m52102m(view, view2, c19112e.f63214b);
        float fM52103n = m52103n(view, view2, c19112e.f63214b);
        Pair<C32377i, C32377i> pairM52099j = m52099j(fM52102m, fM52103n, z14, c19112e);
        C32377i c32377i3 = (C32377i) pairM52099j.first;
        C32377i c32377i4 = (C32377i) pairM52099j.second;
        if (z14) {
            if (!z15) {
                view2.setTranslationX(-fM52102m);
                view2.setTranslationY(-fM52103n);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            c32377i = c32377i4;
            c32377i2 = c32377i3;
            m52097h(view2, c19112e, c32377i2, c32377i, -fM52102m, -fM52103n, 0.0f, 0.0f, rectF);
        } else {
            c32377i = c32377i4;
            c32377i2 = c32377i3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM52102m);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM52103n);
        }
        c32377i2.m95851a(objectAnimatorOfFloat);
        c32377i.m95851a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* renamed from: z */
    public final int m52115z(@NonNull View view) {
        ColorStateList colorStateListM145026q = C46023c1.m145026q(view);
        if (colorStateListM145026q != null) {
            return colorStateListM145026q.getColorForState(view.getDrawableState(), colorStateListM145026q.getDefaultColor());
        }
        return 0;
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63196c = new Rect();
        this.f63197d = new RectF();
        this.f63198e = new RectF();
        this.f63199f = new int[2];
    }
}
