package com.expedia.android.maps.clustering.animation;

import android.graphics.Bitmap;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.Marker;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleMapMarkerAnimator.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b`\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&J\"\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0001H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0016\u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018H&¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/GoogleMapMarkerAnimatorDelegate;", "", "addMarker", "Lcom/google/android/gms/maps/model/Marker;", "egMarker", "Lcom/expedia/android/maps/api/EGMarker;", "anchorPoint", "Lkotlin/Pair;", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroid/graphics/Bitmap;", "addCircle", "Lcom/google/android/gms/maps/model/Circle;", "radius", "", "color", "", "updateLocalHashMap", "", "item", "getMarker", "getCircle", "removeFeatures", "egMarkers", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface GoogleMapMarkerAnimatorDelegate {
    Circle addCircle(@NotNull EGMarker egMarker, double radius, int color);

    Marker addMarker(@NotNull EGMarker egMarker, @NotNull Pair<Float, Float> anchorPoint, @NotNull Bitmap image);

    Circle getCircle(@NotNull EGMarker egMarker);

    Marker getMarker(@NotNull EGMarker egMarker);

    void removeFeatures(@NotNull List<? extends EGMarker> egMarkers);

    void updateLocalHashMap(@NotNull EGMarker egMarker, @NotNull Object item);
}
