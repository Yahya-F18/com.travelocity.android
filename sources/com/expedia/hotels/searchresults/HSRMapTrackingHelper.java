package com.expedia.hotels.searchresults;

import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.tracking.HotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HSRMapTrackingHelper.kt */
@HotelScope
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/HSRMapTrackingHelper;", "", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "<init>", "(Lcom/expedia/hotels/tracking/HotelTracking;)V", "trackHotelMapLoad", "", "swpEnabled", "", "trackHotelMapOpenPill", "trackHotelMapOpenSwipe", "trackHotelMapOpenWidget", "trackHotelMapToList", "trackChangeDateClick", "isMap", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HSRMapTrackingHelper {
    public static final int $stable = 8;

    @NotNull
    private final HotelTracking hotelTracking;

    public HSRMapTrackingHelper(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.hotelTracking = hotelTracking;
    }

    public final void trackChangeDateClick(boolean isMap) {
        this.hotelTracking.trackChangeDateClick(isMap);
    }

    public final void trackHotelMapLoad(boolean swpEnabled) {
        this.hotelTracking.trackHotelMapLoad(swpEnabled);
    }

    public final void trackHotelMapOpenPill() {
        this.hotelTracking.trackHotelMapOpenPill();
    }

    public final void trackHotelMapOpenSwipe() {
        this.hotelTracking.trackHotelMapOpenSwipe();
    }

    public final void trackHotelMapOpenWidget() {
        this.hotelTracking.trackHotelMapOpenWidget();
    }

    public final void trackHotelMapToList(boolean swpEnabled) {
        this.hotelTracking.trackHotelMapToList(swpEnabled);
    }
}
