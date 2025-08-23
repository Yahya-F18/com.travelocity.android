package com.expedia.bookings.hotel.infosite.dagger;

import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import com.expedia.hotels.reviews.dagger.scopes.PriceBreakDownScope;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.tracking.HotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceBreakDownTrackingModule.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/hotel/infosite/dagger/PriceBreakDownTrackingModule;", "", "<init>", "()V", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "Lcom/expedia/hotels/tracking/HotelTracking;", "provideHotelsTrackingConstants", "Lcom/expedia/hotels/constants/HotelsSharedTrackingConstants;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PriceBreakDownTrackingModule {
    public static final int $stable = 0;

    @PriceBreakDownScope
    @NotNull
    public final IHotelTracking hotelTracking(@NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        return hotelTracking;
    }

    @PriceBreakDownScope
    @NotNull
    public final HotelsSharedTrackingConstants provideHotelsTrackingConstants() {
        return new HotelsSharedTrackingConstants(true, null, 2, null);
    }
}
