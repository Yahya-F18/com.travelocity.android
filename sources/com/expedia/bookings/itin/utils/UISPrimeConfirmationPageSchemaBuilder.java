package com.expedia.bookings.itin.utils;

import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.itin.tripstore.data.AppliedCoupon;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: UISPrimeConfirmationPageSchemaBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u001e\u0010\u0005\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u001a\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\u0099\u0001\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00122\b\u0010%\u001a\u0004\u0018\u00010&H&J\u0010\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)H&J\u0018\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/H&J\u0016\u00100\u001a\u00020\u00002\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0007H&J\u0018\u00103\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6H&¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/UISPrimeConfirmationPageSchemaBuilder;", "", "buildWithAllHotelProducts", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "buildWithAllRooms", "itinHotel", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "checkoutHotelUpsellData", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "buildWithAllActivityProducts", "buildWithAllFlightProducts", "buildWithAllMultiItemProduct", "isAllPackageLoggingEnabled", "", "buildWithShoppingGlobalSchema", "regionId", "", "tripStartDate", "Lorg/joda/time/DateTime;", "tripEndDate", "destinationName", "numAdults", "", "numChildren", "numInfants", "gaia", "Lcom/expedia/analytics/tracking/data/UISPrimeData$Gaia;", "shoppingHotel", "Lcom/expedia/analytics/tracking/data/UISPrimeData$UISPrimeShoppingHotel;", "tripType", "originCode", "originName", "(Ljava/lang/String;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/expedia/analytics/tracking/data/UISPrimeData$Gaia;Lcom/expedia/analytics/tracking/data/UISPrimeData$UISPrimeShoppingHotel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/itin/utils/UISPrimeConfirmationPageSchemaBuilder;", "buildWithCheckoutGlobal", "tripId", "totalTripPrice", "Lcom/expedia/bookings/itin/tripstore/data/TotalTripPrice;", "buildWithEventsInfo", "event", "Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeEvents;", "buildWithTransactionStatusGlobal", "transactionStatus", "Lcom/expedia/analytics/legacy/uisprime/UISConstants$UISPrimeTransactionStatus;", "buildWithMarketing", "cescTrackingUtil", "Lcom/expedia/analytics/legacy/cesc/CESCTrackingUtil;", "buildWithCoupon", "itinCoupons", "Lcom/expedia/bookings/itin/tripstore/data/AppliedCoupon;", "build", "Ljava/util/ArrayList;", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "Lkotlin/collections/ArrayList;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UISPrimeConfirmationPageSchemaBuilder {

    /* compiled from: UISPrimeConfirmationPageSchemaBuilder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ UISPrimeConfirmationPageSchemaBuilder buildWithAllMultiItemProduct$default(UISPrimeConfirmationPageSchemaBuilder uISPrimeConfirmationPageSchemaBuilder, Itin itin, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildWithAllMultiItemProduct");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return uISPrimeConfirmationPageSchemaBuilder.buildWithAllMultiItemProduct(itin, z14);
        }

        public static /* synthetic */ UISPrimeConfirmationPageSchemaBuilder buildWithShoppingGlobalSchema$default(UISPrimeConfirmationPageSchemaBuilder uISPrimeConfirmationPageSchemaBuilder, String str, DateTime dateTime, DateTime dateTime2, String str2, Integer num, Integer num2, Integer num3, UISPrimeData.Gaia gaia, UISPrimeData.UISPrimeShoppingHotel uISPrimeShoppingHotel, String str3, String str4, String str5, int i14, Object obj) {
            if (obj == null) {
                return uISPrimeConfirmationPageSchemaBuilder.buildWithShoppingGlobalSchema((i14 & 1) != 0 ? null : str, dateTime, dateTime2, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? 0 : num, (i14 & 32) != 0 ? 0 : num2, (i14 & 64) != 0 ? 0 : num3, (i14 & 128) != 0 ? null : gaia, (i14 & 256) != 0 ? null : uISPrimeShoppingHotel, (i14 & 512) != 0 ? null : str3, (i14 & 1024) != 0 ? null : str4, (i14 & 2048) != 0 ? null : str5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildWithShoppingGlobalSchema");
        }
    }

    @NotNull
    ArrayList<AnalyticsMicroMessage> build();

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithAllActivityProducts(@NotNull Itin itin);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithAllFlightProducts(@NotNull Itin itin);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithAllHotelProducts(@NotNull Itin itin);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithAllMultiItemProduct(@NotNull Itin itin, boolean isAllPackageLoggingEnabled);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithAllRooms(@NotNull List<ItinHotel> itinHotel, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithCheckoutGlobal(String tripId, TotalTripPrice totalTripPrice);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithCoupon(@NotNull List<AppliedCoupon> itinCoupons);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithEventsInfo(@NotNull UISConstants.UISPrimeEvents event);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithMarketing(@NotNull CESCTrackingUtil cescTrackingUtil);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithShoppingGlobalSchema(String regionId, DateTime tripStartDate, DateTime tripEndDate, String destinationName, Integer numAdults, Integer numChildren, Integer numInfants, UISPrimeData.Gaia gaia, UISPrimeData.UISPrimeShoppingHotel shoppingHotel, String tripType, String originCode, String originName);

    @NotNull
    UISPrimeConfirmationPageSchemaBuilder buildWithTransactionStatusGlobal(@NotNull UISConstants.UISPrimeTransactionStatus transactionStatus, @NotNull Itin itin);
}
