package com.expedia.hotels.searchresults.sortfilter.tracking;

import com.expedia.hotels.tracking.HotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelFilterTracker.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/sortfilter/tracking/HotelFilterTracker;", "Lcom/expedia/hotels/searchresults/sortfilter/tracking/FilterTracker;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "<init>", "(Lcom/expedia/hotels/tracking/HotelTracking;)V", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "trackMessageCardClicked", "", "messageType", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelFilterTracker implements FilterTracker {
    public static final int $stable = 8;

    @NotNull
    private final HotelTracking hotelTracking;

    public HotelFilterTracker(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.hotelTracking = hotelTracking;
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @Override // com.expedia.hotels.searchresults.sortfilter.tracking.FilterTracker
    public void trackMessageCardClicked(@NotNull String messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        this.hotelTracking.trackMessagingCardOnHSR(messageType, true);
    }
}
