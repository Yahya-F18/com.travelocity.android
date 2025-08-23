package com.expedia.android.maps.clustering.animation;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.animation.LatLngInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationTask.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b!\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/AnimationTask;", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "<init>", "()V", "latLngInterpolator", "Lcom/expedia/android/maps/clustering/animation/LatLngInterpolator$Linear;", "getLatLngInterpolator$com_expedia_android_maps", "()Lcom/expedia/android/maps/clustering/animation/LatLngInterpolator$Linear;", "perform", "", "OnAnimationFinish", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AnimationTask extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    public static final int $stable = 0;

    @NotNull
    private final LatLngInterpolator.Linear latLngInterpolator = new LatLngInterpolator.Linear();

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final DecelerateInterpolator ANIMATION_INTERPOLATOR = new DecelerateInterpolator();

    /* compiled from: AnimationTask.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/AnimationTask$Companion;", "", "<init>", "()V", "ANIMATION_INTERPOLATOR", "Landroid/view/animation/DecelerateInterpolator;", "getANIMATION_INTERPOLATOR", "()Landroid/view/animation/DecelerateInterpolator;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DecelerateInterpolator getANIMATION_INTERPOLATOR() {
            return AnimationTask.ANIMATION_INTERPOLATOR;
        }

        private Companion() {
        }
    }

    /* compiled from: AnimationTask.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/AnimationTask$OnAnimationFinish;", "", "onFinish", "", "item", "markerAnimation", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface OnAnimationFinish {
        void onFinish(@NotNull Object item, @NotNull MarkerAnimation markerAnimation);
    }

    @NotNull
    /* renamed from: getLatLngInterpolator$com_expedia_android_maps, reason: from getter */
    public final LatLngInterpolator.Linear getLatLngInterpolator() {
        return this.latLngInterpolator;
    }

    public final void perform() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(ANIMATION_INTERPOLATOR);
        valueAnimatorOfFloat.addUpdateListener(this);
        valueAnimatorOfFloat.addListener(this);
        valueAnimatorOfFloat.start();
    }
}
