package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.CircularBounds;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"circularBounds", "Lcom/google/android/libraries/places/api/model/CircularBounds;", "center", "Lcom/google/android/gms/maps/model/LatLng;", "radius", "", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class CircularBoundsKt {
    @NotNull
    public static final CircularBounds circularBounds(@RecentlyNonNull LatLng center, double d14) {
        Intrinsics.checkNotNullParameter(center, "center");
        CircularBounds circularBoundsNewInstance = CircularBounds.newInstance(center, d14);
        Intrinsics.checkNotNullExpressionValue(circularBoundsNewInstance, "newInstance(...)");
        return circularBoundsNewInstance;
    }
}
