package com.expedia.bookings.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimatorProvider.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J2\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u0015H\u0016J2\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u0015H\u0016J2\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\u0015H\u0016¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/utils/AnimatorProvider;", "Lcom/expedia/bookings/utils/AnimatorSource;", "<init>", "()V", "getAnimatorSet", "Landroid/animation/AnimatorSet;", "animators", "", "Landroid/animation/Animator;", "interpolator", "Landroid/animation/TimeInterpolator;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/animation/AnimatorListenerAdapter;", "getRotationAnimator", "view", "Landroid/view/View;", "startRotation", "", "endRotation", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "getHeightChangeAnimator", "startHeight", "", "endHeight", "getAlphaAnimator", "startAlpha", "endAlpha", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AnimatorProvider implements AnimatorSource {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAlphaAnimator$lambda$4$lambda$3(View view, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHeightChangeAnimator$lambda$2$lambda$1(View view, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.m123813h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ViewExtensionsKt.changeHeight(view, ((Integer) animatedValue).intValue());
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(animator);
        }
    }

    @Override // com.expedia.bookings.utils.AnimatorSource
    @NotNull
    public Animator getAlphaAnimator(@NotNull final View view, float startAlpha, float endAlpha, long duration, final ValueAnimator.AnimatorUpdateListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(startAlpha, endAlpha);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.bookings.utils.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimatorProvider.getAlphaAnimator$lambda$4$lambda$3(view, listener, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "apply(...)");
        return valueAnimatorOfFloat;
    }

    @Override // com.expedia.bookings.utils.AnimatorSource
    @NotNull
    public AnimatorSet getAnimatorSet(@NotNull Collection<? extends Animator> animators, TimeInterpolator interpolator, AnimatorListenerAdapter listener) {
        Intrinsics.checkNotNullParameter(animators, "animators");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Collection<Animator>) animators);
        if (interpolator != null) {
            animatorSet.setInterpolator(interpolator);
        }
        if (listener != null) {
            animatorSet.addListener(listener);
        }
        return animatorSet;
    }

    @Override // com.expedia.bookings.utils.AnimatorSource
    @NotNull
    public Animator getHeightChangeAnimator(@NotNull final View view, int startHeight, int endHeight, long duration, final ValueAnimator.AnimatorUpdateListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(startHeight, endHeight);
        valueAnimatorOfInt.setDuration(duration);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.expedia.bookings.utils.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimatorProvider.getHeightChangeAnimator$lambda$2$lambda$1(view, listener, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }

    @Override // com.expedia.bookings.utils.AnimatorSource
    @NotNull
    public Animator getRotationAnimator(@NotNull View view, float startRotation, float endRotation, long duration, ValueAnimator.AnimatorUpdateListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", startRotation, endRotation);
        objectAnimatorOfFloat.setDuration(duration);
        if (listener != null) {
            objectAnimatorOfFloat.addUpdateListener(listener);
        }
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }
}
