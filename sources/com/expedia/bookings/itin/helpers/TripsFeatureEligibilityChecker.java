package com.expedia.bookings.itin.helpers;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFeatureEligibilityChecker.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u001a\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0011H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "", "isEligibleForHotelAttachCard", "", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "shouldShowWeatherWidget", "shouldShowCarsXSell", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "isEligibleForHotelCancelViaChatBot", "uniqueId", "", "shouldShowCancellationRefundWidget", "itinCar", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "isCouponIssuedForCancelledHotel", "itinHotel", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "isEligibleForInsurancePlayback", "shouldShowCarOnlineCheckin", "shouldShowCouponInfoFeature", "shouldShowEarnedMessaging", "shouldShowAddToWalletFeatureVariant1", "shouldShowAddToWalletFeatureVariant2", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripsFeatureEligibilityChecker {

    /* compiled from: TripsFeatureEligibilityChecker.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean isEligibleForHotelAttachCard$default(TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, TripFolder tripFolder, DateTimeSource dateTimeSource, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isEligibleForHotelAttachCard");
            }
            if ((i14 & 2) != 0) {
                dateTimeSource = new DateTimeSourceImpl();
            }
            return tripsFeatureEligibilityChecker.isEligibleForHotelAttachCard(tripFolder, dateTimeSource);
        }
    }

    boolean isCouponIssuedForCancelledHotel(@NotNull Itin itin, @NotNull ItinHotel itinHotel);

    boolean isEligibleForHotelAttachCard(@NotNull TripFolder folder, @NotNull DateTimeSource dateTimeSource);

    boolean isEligibleForHotelCancelViaChatBot(@NotNull Itin itin, @NotNull String uniqueId);

    boolean isEligibleForInsurancePlayback(@NotNull Itin itin, String uniqueId);

    boolean shouldShowAddToWalletFeatureVariant1();

    boolean shouldShowAddToWalletFeatureVariant2();

    boolean shouldShowCancellationRefundWidget(@NotNull ItinCar itinCar);

    boolean shouldShowCarOnlineCheckin(@NotNull ItinCar itin);

    boolean shouldShowCarsXSell(@NotNull Itin itin);

    boolean shouldShowCouponInfoFeature(Itin itin);

    boolean shouldShowEarnedMessaging(Itin itin);

    boolean shouldShowWeatherWidget(@NotNull TripFolder folder);
}
