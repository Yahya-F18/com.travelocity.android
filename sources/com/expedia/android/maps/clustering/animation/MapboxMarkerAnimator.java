package com.expedia.android.maps.clustering.animation;

import android.graphics.Bitmap;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotationManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapboxMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u001e\u0010\u0011\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001e\u0010\u0012\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0002J(\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/MapboxMarkerAnimator;", "", "pointAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationManager;", "polygonAnnotationManager", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationManager;", "markerAnimatorDelegate", "Lcom/expedia/android/maps/clustering/animation/MapBoxMarkerAnimatorDelegate;", "<init>", "(Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotationManager;Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationManager;Lcom/expedia/android/maps/clustering/animation/MapBoxMarkerAnimatorDelegate;)V", "animateMarker", "", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "data", "", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "zoomInAnimateMarker", "zoomOutAnimateMarker", "addMarkerAndAnimate", "markerAnimation", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/Bitmap;", "addCircleAndAnimate", "radius", "", "color", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MapboxMarkerAnimator {
    public static final int $stable = 8;

    @NotNull
    private final MapBoxMarkerAnimatorDelegate markerAnimatorDelegate;

    @NotNull
    private final PointAnnotationManager pointAnnotationManager;

    @NotNull
    private final PolygonAnnotationManager polygonAnnotationManager;

    /* compiled from: MapboxMarkerAnimator.kt */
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

    public MapboxMarkerAnimator(@NotNull PointAnnotationManager pointAnnotationManager, @NotNull PolygonAnnotationManager polygonAnnotationManager, @NotNull MapBoxMarkerAnimatorDelegate markerAnimatorDelegate) {
        Intrinsics.checkNotNullParameter(pointAnnotationManager, "pointAnnotationManager");
        Intrinsics.checkNotNullParameter(polygonAnnotationManager, "polygonAnnotationManager");
        Intrinsics.checkNotNullParameter(markerAnimatorDelegate, "markerAnimatorDelegate");
        this.pointAnnotationManager = pointAnnotationManager;
        this.polygonAnnotationManager = polygonAnnotationManager;
        this.markerAnimatorDelegate = markerAnimatorDelegate;
    }

    private final void addCircleAndAnimate(MarkerAnimation markerAnimation, double radius, int color, ZoomType zoomType) {
        PolygonAnnotation polygonAnnotationAddCircle = this.markerAnimatorDelegate.addCircle(markerAnimation.getEgMarker().copy(markerAnimation.getFrom()), color, radius);
        if (polygonAnnotationAddCircle != null) {
            new PolygonAnimationTask(markerAnimation, polygonAnnotationAddCircle, zoomType, this.polygonAnnotationManager, this.markerAnimatorDelegate).perform();
        }
    }

    private final void addMarkerAndAnimate(MarkerAnimation markerAnimation, Bitmap image, ZoomType zoomType) {
        PointAnnotation pointAnnotationAddMarker = this.markerAnimatorDelegate.addMarker(markerAnimation.getEgMarker().copy(markerAnimation.getFrom()), image);
        if (pointAnnotationAddMarker != null) {
            new PointAnimationTask(markerAnimation, pointAnnotationAddMarker, zoomType, this.pointAnnotationManager, this.markerAnimatorDelegate).perform();
        }
    }

    private final void zoomInAnimateMarker(List<MarkerAnimation> data, ZoomType zoomType) {
        MapboxMarkerAnimator mapboxMarkerAnimator;
        ZoomType zoomType2;
        for (MarkerAnimation markerAnimation : data) {
            EGMarker egMarker = markerAnimation.getEgMarker();
            if (egMarker instanceof EGMarker.BitmapMarker) {
                this.addMarkerAndAnimate(markerAnimation, ((EGMarker.BitmapMarker) markerAnimation.getEgMarker()).getImage(), zoomType);
                mapboxMarkerAnimator = this;
                zoomType2 = zoomType;
            } else if (egMarker instanceof EGMarker.ObfuscateMarker) {
                mapboxMarkerAnimator = this;
                zoomType2 = zoomType;
                mapboxMarkerAnimator.addCircleAndAnimate(markerAnimation, ((EGMarker.ObfuscateMarker) markerAnimation.getEgMarker()).getRadius(), ((EGMarker.ObfuscateMarker) markerAnimation.getEgMarker()).getColor(), zoomType2);
            } else {
                mapboxMarkerAnimator = this;
                zoomType2 = zoomType;
                if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                    mapboxMarkerAnimator.addMarkerAndAnimate(markerAnimation, ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getImage(), zoomType2);
                    mapboxMarkerAnimator.addCircleAndAnimate(markerAnimation, ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getRadius(), ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getColor(), zoomType2);
                }
            }
            this = mapboxMarkerAnimator;
            zoomType = zoomType2;
        }
    }

    private final void zoomOutAnimateMarker(List<MarkerAnimation> data, ZoomType zoomType) {
        ZoomType zoomType2;
        for (MarkerAnimation markerAnimation : data) {
            EGMarker egMarker = markerAnimation.getEgMarker();
            if (egMarker instanceof EGMarker.BitmapMarker) {
                PointAnnotation marker = this.markerAnimatorDelegate.getMarker(markerAnimation.getEgMarker());
                if (marker != null) {
                    zoomType2 = zoomType;
                    new PointAnimationTask(markerAnimation, marker, zoomType2, this.pointAnnotationManager, this.markerAnimatorDelegate).perform();
                } else {
                    zoomType2 = zoomType;
                }
            } else {
                zoomType2 = zoomType;
                if (egMarker instanceof EGMarker.ObfuscateMarker) {
                    PolygonAnnotation circle = this.markerAnimatorDelegate.getCircle(markerAnimation.getEgMarker());
                    if (circle != null) {
                        new PolygonAnimationTask(markerAnimation, circle, zoomType2, this.polygonAnnotationManager, this.markerAnimatorDelegate).perform();
                    }
                } else if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                    PointAnnotation marker2 = this.markerAnimatorDelegate.getMarker(markerAnimation.getEgMarker());
                    if (marker2 != null) {
                        new PointAnimationTask(markerAnimation, marker2, zoomType2, this.pointAnnotationManager, this.markerAnimatorDelegate).perform();
                    }
                    PolygonAnnotation circle2 = this.markerAnimatorDelegate.getCircle(markerAnimation.getEgMarker());
                    if (circle2 != null) {
                        new PolygonAnimationTask(markerAnimation, circle2, zoomType2, this.polygonAnnotationManager, this.markerAnimatorDelegate).perform();
                    }
                }
            }
            zoomType = zoomType2;
        }
    }

    public final void animateMarker(@NotNull ZoomType zoomType, @NotNull List<MarkerAnimation> data) {
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        Intrinsics.checkNotNullParameter(data, "data");
        int i14 = WhenMappings.$EnumSwitchMapping$0[zoomType.ordinal()];
        if (i14 == 1) {
            zoomOutAnimateMarker(data, zoomType);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zoomInAnimateMarker(data, zoomType);
        }
    }
}
