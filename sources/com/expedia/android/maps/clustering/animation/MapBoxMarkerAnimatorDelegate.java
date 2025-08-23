package com.expedia.android.maps.clustering.animation;

import android.graphics.Bitmap;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.mapbox.maps.plugin.annotation.generated.PointAnnotation;
import com.mapbox.maps.plugin.annotation.generated.PolygonAnnotation;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapboxMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0001H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H&¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/MapBoxMarkerAnimatorDelegate;", "", "addMarker", "Lcom/mapbox/maps/plugin/annotation/generated/PointAnnotation;", "egMarker", "Lcom/expedia/android/maps/api/EGMarker;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/Bitmap;", "addCircle", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotation;", "color", "", "radius", "", "updateLocalHashMap", "", "item", "getMarker", "getCircle", "removeFeatures", "egMarkers", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MapBoxMarkerAnimatorDelegate {
    PolygonAnnotation addCircle(@NotNull EGMarker egMarker, int color, double radius);

    PointAnnotation addMarker(@NotNull EGMarker egMarker, @NotNull Bitmap image);

    PolygonAnnotation getCircle(@NotNull EGMarker egMarker);

    PointAnnotation getMarker(@NotNull EGMarker egMarker);

    void removeFeatures(@NotNull List<? extends EGMarker> egMarkers);

    void updateLocalHashMap(@NotNull EGMarker egMarker, @NotNull Object item);
}
