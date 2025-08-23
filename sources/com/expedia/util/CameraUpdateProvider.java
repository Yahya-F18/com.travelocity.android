package com.expedia.util;

import com.expedia.hotels.utils.CameraUpdateSource;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CameraUpdateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/util/CameraUpdateProvider;", "Lcom/expedia/hotels/utils/CameraUpdateSource;", "<init>", "()V", "newLatLngZoom", "Lcom/google/android/gms/maps/CameraUpdate;", "latLng", "Lcom/google/android/gms/maps/model/LatLng;", "zoom", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CameraUpdateProvider implements CameraUpdateSource {
    public static final int $stable = 0;

    @Override // com.expedia.hotels.utils.CameraUpdateSource
    @NotNull
    public CameraUpdate newLatLngZoom(@NotNull LatLng latLng, float zoom) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        CameraUpdate cameraUpdateNewLatLngZoom = CameraUpdateFactory.newLatLngZoom(latLng, zoom);
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngZoom, "newLatLngZoom(...)");
        return cameraUpdateNewLatLngZoom;
    }
}
