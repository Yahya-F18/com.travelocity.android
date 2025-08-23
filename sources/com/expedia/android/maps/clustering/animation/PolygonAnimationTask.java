package com.expedia.android.maps.clustering.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.mapbox.EGMapBoxExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapboxMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/PolygonAnimationTask;", "Lcom/expedia/android/maps/clustering/animation/AnimationTask;", "markerAnimation", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "circle", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotation;", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "polygonAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationManager;", "markerAnimatorDelegate", "Lcom/expedia/android/maps/clustering/animation/MapBoxMarkerAnimatorDelegate;", "<init>", "(Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotation;Lcom/expedia/android/maps/clustering/animation/ZoomType;Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationManager;Lcom/expedia/android/maps/clustering/animation/MapBoxMarkerAnimatorDelegate;)V", "onAnimationUpdate", "", DialogElement.JSON_PROPERTY_ANIMATION, "Landroid/animation/ValueAnimator;", "onAnimationEnd", "Landroid/animation/Animator;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PolygonAnimationTask extends AnimationTask {
    public static final int $stable = 8;

    @NotNull
    private final PolygonAnnotation circle;

    @NotNull
    private final MarkerAnimation markerAnimation;

    @NotNull
    private final MapBoxMarkerAnimatorDelegate markerAnimatorDelegate;

    @NotNull
    private final PolygonAnnotationManager polygonAnnotationManager;

    @NotNull
    private final ZoomType zoomType;

    public PolygonAnimationTask(@NotNull MarkerAnimation markerAnimation, @NotNull PolygonAnnotation circle, @NotNull ZoomType zoomType, @NotNull PolygonAnnotationManager polygonAnnotationManager, @NotNull MapBoxMarkerAnimatorDelegate markerAnimatorDelegate) {
        Intrinsics.checkNotNullParameter(markerAnimation, "markerAnimation");
        Intrinsics.checkNotNullParameter(circle, "circle");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        Intrinsics.checkNotNullParameter(polygonAnnotationManager, "polygonAnnotationManager");
        Intrinsics.checkNotNullParameter(markerAnimatorDelegate, "markerAnimatorDelegate");
        this.markerAnimation = markerAnimation;
        this.circle = circle;
        this.zoomType = zoomType;
        this.polygonAnnotationManager = polygonAnnotationManager;
        this.markerAnimatorDelegate = markerAnimatorDelegate;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationEnd(animation);
        if (this.markerAnimation.getEgMarker() instanceof EGMarker.ObfuscateMarker) {
            if (this.markerAnimation.getRemove()) {
                this.markerAnimatorDelegate.removeFeatures(C41062e.m123518e(this.markerAnimation.getEgMarker()));
            } else {
                this.circle.setPoints(EGMapBoxExtensionsKt.getTurfCircle(EGMapBoxExtensionsKt.toPoint$default(this.markerAnimation.getTo(), false, 1, null), ((EGMarker.ObfuscateMarker) this.markerAnimation.getEgMarker()).getRadius()).coordinates());
                this.polygonAnnotationManager.update(this.circle);
            }
            if (this.zoomType == ZoomType.ZOOM_IN) {
                this.markerAnimatorDelegate.updateLocalHashMap(this.markerAnimation.getEgMarker(), this.circle);
            }
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.markerAnimation.getEgMarker() instanceof EGMarker.ObfuscateMarker) {
            this.circle.setPoints(EGMapBoxExtensionsKt.getTurfCircle(EGMapBoxExtensionsKt.toPoint$default(getLatLngInterpolator().interpolate(animation.getAnimatedFraction(), this.markerAnimation.getFrom(), this.markerAnimation.getTo()), false, 1, null), ((EGMarker.ObfuscateMarker) this.markerAnimation.getEgMarker()).getRadius()).coordinates());
            this.polygonAnnotationManager.update(this.circle);
        }
    }
}
