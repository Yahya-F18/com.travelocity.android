package com.expedia.android.maps.clustering.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.google.EGGoogleMapExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.google.android.gms.maps.model.Marker;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleMapMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/MarkerAnimationTask;", "Lcom/expedia/android/maps/clustering/animation/AnimationTask;", "markerAnimation", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "marker", "Lcom/google/android/gms/maps/model/Marker;", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "markerAnimatorDelegate", "Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;", "<init>", "(Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;Lcom/google/android/gms/maps/model/Marker;Lcom/expedia/android/maps/clustering/animation/ZoomType;Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;)V", "onAnimationUpdate", "", DialogElement.JSON_PROPERTY_ANIMATION, "Landroid/animation/ValueAnimator;", "onAnimationEnd", "Landroid/animation/Animator;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MarkerAnimationTask extends AnimationTask {
    public static final int $stable = 8;

    @NotNull
    private final Marker marker;

    @NotNull
    private final MarkerAnimation markerAnimation;

    @NotNull
    private final GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate;

    @NotNull
    private final ZoomType zoomType;

    public MarkerAnimationTask(@NotNull MarkerAnimation markerAnimation, @NotNull Marker marker, @NotNull ZoomType zoomType, @NotNull GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate) {
        Intrinsics.checkNotNullParameter(markerAnimation, "markerAnimation");
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        Intrinsics.checkNotNullParameter(markerAnimatorDelegate, "markerAnimatorDelegate");
        this.markerAnimation = markerAnimation;
        this.marker = marker;
        this.zoomType = zoomType;
        this.markerAnimatorDelegate = markerAnimatorDelegate;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationEnd(animation);
        if (this.markerAnimation.getRemove()) {
            this.markerAnimatorDelegate.removeFeatures(C41062e.m123518e(this.markerAnimation.getEgMarker()));
        } else {
            this.marker.setPosition(EGGoogleMapExtensionsKt.toLatLng(this.markerAnimation.getTo()));
        }
        if (this.zoomType == ZoomType.ZOOM_IN) {
            this.markerAnimatorDelegate.updateLocalHashMap(this.markerAnimation.getEgMarker(), this.marker);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.marker.setPosition(EGGoogleMapExtensionsKt.toLatLng(getLatLngInterpolator().interpolate(animation.getAnimatedFraction(), this.markerAnimation.getFrom(), this.markerAnimation.getTo())));
    }
}
