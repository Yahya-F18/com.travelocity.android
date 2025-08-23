package com.expedia.android.maps.clustering.animation;

import android.graphics.Bitmap;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.Marker;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleMapMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001e\u0010\r\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u000e\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J4\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0002J(\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimator;", "", "markerAnimatorDelegate", "Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;", "<init>", "(Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;)V", "animateMarker", "", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "data", "", "Lcom/expedia/android/maps/clustering/animation/MarkerAnimation;", "zoomInAnimateMarker", "zoomOutAnimateMarker", "addMarkerAndAnimate", "markerAnimation", "anchorPoint", "Lkotlin/Pair;", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/Bitmap;", "addCircleAndAnimate", "radius", "", "color", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GoogleMapMarkerAnimator {
    public static final int $stable = 8;

    @NotNull
    private final GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate;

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

    public GoogleMapMarkerAnimator(@NotNull GoogleMapMarkerAnimatorDelegate markerAnimatorDelegate) {
        Intrinsics.checkNotNullParameter(markerAnimatorDelegate, "markerAnimatorDelegate");
        this.markerAnimatorDelegate = markerAnimatorDelegate;
    }

    private final void addCircleAndAnimate(MarkerAnimation markerAnimation, double radius, int color, ZoomType zoomType) {
        Circle circleAddCircle = this.markerAnimatorDelegate.addCircle(markerAnimation.getEgMarker().copy(markerAnimation.getFrom()), radius, color);
        if (circleAddCircle != null) {
            new CircleAnimationTask(markerAnimation, circleAddCircle, zoomType, this.markerAnimatorDelegate).perform();
        }
    }

    private final void addMarkerAndAnimate(MarkerAnimation markerAnimation, Pair<Float, Float> anchorPoint, Bitmap image, ZoomType zoomType) {
        Marker markerAddMarker = this.markerAnimatorDelegate.addMarker(markerAnimation.getEgMarker().copy(markerAnimation.getFrom()), anchorPoint, image);
        if (markerAddMarker != null) {
            new MarkerAnimationTask(markerAnimation, markerAddMarker, zoomType, this.markerAnimatorDelegate).perform();
        }
    }

    private final void zoomInAnimateMarker(List<MarkerAnimation> data, ZoomType zoomType) {
        GoogleMapMarkerAnimator googleMapMarkerAnimator;
        ZoomType zoomType2;
        for (MarkerAnimation markerAnimation : data) {
            EGMarker egMarker = markerAnimation.getEgMarker();
            if (egMarker instanceof EGMarker.BitmapMarker) {
                this.addMarkerAndAnimate(markerAnimation, ((EGMarker.BitmapMarker) markerAnimation.getEgMarker()).getAnchorPoint(), ((EGMarker.BitmapMarker) markerAnimation.getEgMarker()).getImage(), zoomType);
                googleMapMarkerAnimator = this;
                zoomType2 = zoomType;
            } else if (egMarker instanceof EGMarker.ObfuscateMarker) {
                googleMapMarkerAnimator = this;
                zoomType2 = zoomType;
                googleMapMarkerAnimator.addCircleAndAnimate(markerAnimation, ((EGMarker.ObfuscateMarker) markerAnimation.getEgMarker()).getRadius(), ((EGMarker.ObfuscateMarker) markerAnimation.getEgMarker()).getColor(), zoomType2);
            } else {
                googleMapMarkerAnimator = this;
                zoomType2 = zoomType;
                if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                    googleMapMarkerAnimator.addMarkerAndAnimate(markerAnimation, ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getAnchorPoint(), ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getImage(), zoomType2);
                    googleMapMarkerAnimator.addCircleAndAnimate(markerAnimation, ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getRadius(), ((EGMarker.BitmapObfuscateMarker) markerAnimation.getEgMarker()).getColor(), zoomType2);
                }
            }
            this = googleMapMarkerAnimator;
            zoomType = zoomType2;
        }
    }

    private final void zoomOutAnimateMarker(List<MarkerAnimation> data, ZoomType zoomType) {
        for (MarkerAnimation markerAnimation : data) {
            EGMarker egMarker = markerAnimation.getEgMarker();
            if (egMarker instanceof EGMarker.BitmapMarker) {
                Marker marker = this.markerAnimatorDelegate.getMarker(markerAnimation.getEgMarker());
                if (marker != null) {
                    new MarkerAnimationTask(markerAnimation, marker, zoomType, this.markerAnimatorDelegate).perform();
                }
            } else if (egMarker instanceof EGMarker.ObfuscateMarker) {
                Circle circle = this.markerAnimatorDelegate.getCircle(markerAnimation.getEgMarker());
                if (circle != null) {
                    new CircleAnimationTask(markerAnimation, circle, zoomType, this.markerAnimatorDelegate).perform();
                }
            } else if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                Marker marker2 = this.markerAnimatorDelegate.getMarker(markerAnimation.getEgMarker());
                if (marker2 != null) {
                    new MarkerAnimationTask(markerAnimation, marker2, zoomType, this.markerAnimatorDelegate).perform();
                }
                Circle circle2 = this.markerAnimatorDelegate.getCircle(markerAnimation.getEgMarker());
                if (circle2 != null) {
                    new CircleAnimationTask(markerAnimation, circle2, zoomType, this.markerAnimatorDelegate).perform();
                }
            }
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
