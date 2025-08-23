package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bounds.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002¨\u0006\u0007"}, m122960d2 = {"contains", "", "Lcom/expedia/android/maps/api/Bounds;", "point", "Lcom/expedia/android/maps/api/EGLatLng;", "toBoundsWithCenter", "Lcom/expedia/android/maps/api/BoundsWithCenter;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BoundsKt {
    public static final boolean contains(@NotNull Bounds bounds, @NotNull EGLatLng point) {
        Intrinsics.checkNotNullParameter(bounds, "<this>");
        Intrinsics.checkNotNullParameter(point, "point");
        return bounds.getSouthwest().getLatitude() <= point.getLatitude() && point.getLatitude() <= bounds.getNortheast().getLatitude() && ((bounds.getSouthwest().getLongitude() > bounds.getNortheast().getLongitude() ? 1 : (bounds.getSouthwest().getLongitude() == bounds.getNortheast().getLongitude() ? 0 : -1)) > 0 ? (bounds.getSouthwest().getLongitude() > point.getLongitude() ? 1 : (bounds.getSouthwest().getLongitude() == point.getLongitude() ? 0 : -1)) <= 0 || (point.getLongitude() > bounds.getNortheast().getLongitude() ? 1 : (point.getLongitude() == bounds.getNortheast().getLongitude() ? 0 : -1)) <= 0 : (bounds.getSouthwest().getLongitude() > point.getLongitude() ? 1 : (bounds.getSouthwest().getLongitude() == point.getLongitude() ? 0 : -1)) <= 0 && (point.getLongitude() > bounds.getNortheast().getLongitude() ? 1 : (point.getLongitude() == bounds.getNortheast().getLongitude() ? 0 : -1)) <= 0);
    }

    @NotNull
    public static final BoundsWithCenter toBoundsWithCenter(@NotNull Bounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "<this>");
        double d14 = 2;
        return new BoundsWithCenter(bounds, new EGLatLng((bounds.getSouthwest().getLatitude() + bounds.getNortheast().getLatitude()) / d14, (bounds.getSouthwest().getLongitude() + bounds.getNortheast().getLongitude()) / d14));
    }
}
