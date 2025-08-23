package com.expedia.hotels.searchresults.helpers;

import com.expedia.android.maps.api.Bounds;
import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapBoundsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/EGMapBoundsMapper;", "", "<init>", "()V", "toBounds", "Lcom/expedia/bookings/data/SuggestionV4$Bounds;", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EGMapBoundsMapper {
    public static final int $stable = 0;

    @NotNull
    public static final EGMapBoundsMapper INSTANCE = new EGMapBoundsMapper();

    private EGMapBoundsMapper() {
    }

    public final SuggestionV4.Bounds toBounds(Bounds bounds) {
        if (bounds == null) {
            return null;
        }
        SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
        latLng.lat = bounds.getSouthwest().getLatitude();
        latLng.lng = bounds.getSouthwest().getLongitude();
        SuggestionV4.LatLng latLng2 = new SuggestionV4.LatLng();
        latLng2.lat = bounds.getNortheast().getLatitude();
        latLng2.lng = bounds.getNortheast().getLongitude();
        SuggestionV4.Bounds bounds2 = new SuggestionV4.Bounds();
        bounds2.southwest = latLng;
        bounds2.northeast = latLng2;
        return bounds2;
    }
}
