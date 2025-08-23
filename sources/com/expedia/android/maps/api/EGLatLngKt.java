package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGLatLng.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0000¨\u0006\u0007"}, m122960d2 = {"orNullIsland", "Lcom/expedia/android/maps/api/EGLatLng;", "isWithinBounds", "", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "inclusive", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGLatLngKt {
    public static final boolean isWithinBounds(@NotNull EGLatLng eGLatLng, @NotNull Bounds bounds, boolean z14) {
        Intrinsics.checkNotNullParameter(eGLatLng, "<this>");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        boolean z15 = !z14 ? eGLatLng.getLongitude() >= bounds.getNortheast().getLongitude() : eGLatLng.getLongitude() > bounds.getNortheast().getLongitude();
        boolean z16 = !z14 ? eGLatLng.getLongitude() <= bounds.getSouthwest().getLongitude() : eGLatLng.getLongitude() < bounds.getSouthwest().getLongitude();
        boolean z17 = bounds.getNortheast().getLongitude() >= bounds.getSouthwest().getLongitude() ? z15 && z16 : z15 || z16;
        if (!z14 ? !(eGLatLng.getLatitude() <= bounds.getSouthwest().getLatitude() || eGLatLng.getLatitude() >= bounds.getNortheast().getLatitude()) : !(eGLatLng.getLatitude() < bounds.getSouthwest().getLatitude() || eGLatLng.getLatitude() > bounds.getNortheast().getLatitude())) {
            if (z17) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean isWithinBounds$default(EGLatLng eGLatLng, Bounds bounds, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return isWithinBounds(eGLatLng, bounds, z14);
    }

    @NotNull
    public static final EGLatLng orNullIsland(EGLatLng eGLatLng) {
        return eGLatLng == null ? EGLatLng.INSTANCE.nullIsland() : eGLatLng;
    }
}
