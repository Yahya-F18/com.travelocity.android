package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import hl3.C32370b;
import hl3.C32377i;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: classes10.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    public final C32377i f63215c;

    /* renamed from: d */
    public final C32377i f63216d;

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    public class C19113a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ boolean f63217d;

        /* renamed from: e */
        public final /* synthetic */ View f63218e;

        public C19113a(boolean z14, View view) {
            this.f63217d = z14;
            this.f63218e = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f63217d) {
                return;
            }
            this.f63218e.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f63217d) {
                this.f63218e.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f63215c = new C32377i(75L, 150L);
        this.f63216d = new C32377i(0L, 150L);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    /* renamed from: f */
    public AnimatorSet mo52093f(@NonNull View view, @NonNull View view2, boolean z14, boolean z15) {
        ArrayList arrayList = new ArrayList();
        m52116g(view2, z14, z15, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C32370b.m95831a(animatorSet, arrayList);
        animatorSet.addListener(new C19113a(z14, view2));
        return animatorSet;
    }

    /* renamed from: g */
    public final void m52116g(@NonNull View view, boolean z14, boolean z15, @NonNull List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        C32377i c32377i = z14 ? this.f63215c : this.f63216d;
        if (z14) {
            if (!z15) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c32377i.m95851a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
        return super.onTouchEvent(coordinatorLayout, view, motionEvent);
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63215c = new C32377i(75L, 150L);
        this.f63216d = new C32377i(0L, 150L);
    }
}
