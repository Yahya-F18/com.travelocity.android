package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;

@Deprecated
/* loaded from: classes10.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b */
    public AnimatorSet f63194b;

    /* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    public class C19107a extends AnimatorListenerAdapter {
        public C19107a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.f63194b = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: d */
    public boolean mo52091d(View view, View view2, boolean z14, boolean z15) {
        AnimatorSet animatorSet = this.f63194b;
        boolean z16 = animatorSet != null;
        if (z16) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo52093f = mo52093f(view, view2, z14, z16);
        this.f63194b = animatorSetMo52093f;
        animatorSetMo52093f.addListener(new C19107a());
        this.f63194b.start();
        if (!z15) {
            this.f63194b.end();
        }
        return true;
    }

    @NonNull
    /* renamed from: f */
    public abstract AnimatorSet mo52093f(View view, View view2, boolean z14, boolean z15);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
