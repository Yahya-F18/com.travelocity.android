package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.RectangularBounds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m122960d2 = {"rectangularBounds", "Lcom/google/android/libraries/places/api/model/RectangularBounds;", "bounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", "southwest", "Lcom/google/android/gms/maps/model/LatLng;", "northeast", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class RectangularBoundsKt {
    @NotNull
    public static final RectangularBounds rectangularBounds(@RecentlyNonNull LatLng southwest, @RecentlyNonNull LatLng northeast) {
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        RectangularBounds rectangularBoundsNewInstance = RectangularBounds.newInstance(southwest, northeast);
        Intrinsics.checkNotNullExpressionValue(rectangularBoundsNewInstance, "newInstance(...)");
        return rectangularBoundsNewInstance;
    }

    @NotNull
    public static final RectangularBounds rectangularBounds(@RecentlyNonNull LatLngBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        RectangularBounds rectangularBoundsNewInstance = RectangularBounds.newInstance(bounds);
        Intrinsics.checkNotNullExpressionValue(rectangularBoundsNewInstance, "newInstance(...)");
        return rectangularBoundsNewInstance;
    }
}
