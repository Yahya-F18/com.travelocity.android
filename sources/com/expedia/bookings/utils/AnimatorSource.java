package com.expedia.bookings.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Collection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimatorSource.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J2\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0013H&J2\u0010\u0014\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0013H&J2\u0010\u0018\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u0013H&¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/utils/AnimatorSource;", "", "getAnimatorSet", "Landroid/animation/AnimatorSet;", "animators", "", "Landroid/animation/Animator;", "interpolator", "Landroid/animation/TimeInterpolator;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/animation/AnimatorListenerAdapter;", "getRotationAnimator", "view", "Landroid/view/View;", "startRotation", "", "endRotation", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "getHeightChangeAnimator", "startHeight", "", "endHeight", "getAlphaAnimator", "startAlpha", "endAlpha", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AnimatorSource {
    @NotNull
    Animator getAlphaAnimator(@NotNull View view, float startAlpha, float endAlpha, long duration, ValueAnimator.AnimatorUpdateListener listener);

    @NotNull
    AnimatorSet getAnimatorSet(@NotNull Collection<? extends Animator> animators, TimeInterpolator interpolator, AnimatorListenerAdapter listener);

    @NotNull
    Animator getHeightChangeAnimator(@NotNull View view, int startHeight, int endHeight, long duration, ValueAnimator.AnimatorUpdateListener listener);

    @NotNull
    Animator getRotationAnimator(@NotNull View view, float startRotation, float endRotation, long duration, ValueAnimator.AnimatorUpdateListener listener);
}
