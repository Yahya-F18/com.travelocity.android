package com.expedia.android.maps.clustering.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.google.EGGoogleMapExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.google.android.gms.maps.model.Circle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleMapMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/CircleAnimationTask;", "Lcom/expedia/android/maps/clustering/animation/AnimationTask;", "markerAnimation", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "circle", "Lcom/google/android/gms/maps/model/Circle;", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "markerAnimatorDelegate", "Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;", "<init>", "(Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;Lcom/google/android/gms/maps/model/Circle;Lcom/expedia/android/maps/clustering/animation/ZoomType;Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;)V", "originalRadius", "", "getOriginalRadius", "()D", "setOriginalRadius", "(D)V", "onAnimationStart", "", DialogElement.JSON_PROPERTY_ANIMATION, "Landroid/animation/Animator;", "onAnimationUpdate", "Landroid/animation/ValueAnimator;", "onAnimationEnd", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CircleAnimationTask extends AnimationTask {
    public static final int $stable = 8;

    @NotNull
    private final Circle circle;

    @NotNull
    private final MarkerAnimation markerAnimation;

    @NotNull
    private final GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate;
    private double originalRadius;

    @NotNull
    private final ZoomType zoomType;

    /* compiled from: GoogleMapMarkerAnimator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ZoomType.values().length];
            try {
                iArr[ZoomType.ZOOM_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ZoomType.ZOOM_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CircleAnimationTask(@NotNull MarkerAnimation markerAnimation, @NotNull Circle circle, @NotNull ZoomType zoomType, @NotNull GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate) {
        Intrinsics.checkNotNullParameter(markerAnimation, "markerAnimation");
        Intrinsics.checkNotNullParameter(circle, "circle");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        Intrinsics.checkNotNullParameter(markerAnimatorDelegate, "markerAnimatorDelegate");
        this.markerAnimation = markerAnimation;
        this.circle = circle;
        this.zoomType = zoomType;
        this.markerAnimatorDelegate = markerAnimatorDelegate;
    }

    public final double getOriginalRadius() {
        return this.originalRadius;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationEnd(animation);
        if (this.markerAnimation.getRemove()) {
            this.markerAnimatorDelegate.removeFeatures(C41062e.m123518e(this.markerAnimation.getEgMarker()));
        } else {
            this.circle.setCenter(EGGoogleMapExtensionsKt.toLatLng(this.markerAnimation.getTo()));
        }
        if (this.zoomType == ZoomType.ZOOM_IN) {
            this.markerAnimatorDelegate.updateLocalHashMap(this.markerAnimation.getEgMarker(), this.circle);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationStart(animation);
        this.originalRadius = this.circle.getRadius();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator animation) {
        double animatedFraction;
        Intrinsics.checkNotNullParameter(animation, "animation");
        EGLatLng eGLatLngInterpolate = getLatLngInterpolator().interpolate(animation.getAnimatedFraction(), this.markerAnimation.getFrom(), this.markerAnimation.getTo());
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.zoomType.ordinal()];
        if (i14 == 1) {
            animatedFraction = this.originalRadius - (((float) r1) * animation.getAnimatedFraction());
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            animatedFraction = ((float) this.originalRadius) * animation.getAnimatedFraction();
        }
        this.circle.setRadius(animatedFraction);
        this.circle.setCenter(EGGoogleMapExtensionsKt.toLatLng(eGLatLngInterpolate));
    }

    public final void setOriginalRadius(double d14) {
        this.originalRadius = d14;
    }
}
