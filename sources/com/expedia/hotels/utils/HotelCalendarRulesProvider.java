package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.FetchCalendarRulesParameters;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelCalendarRulesProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelCalendarRulesProvider;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRulesProvider;", "postMidnightBookingSource", "Lcom/expedia/hotels/utils/PostMidnightBookingSource;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/hotels/utils/PostMidnightBookingSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "getProductFlavourFeatureConfig", "()Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "getRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "fetchCalendarRulesParameters", "Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelCalendarRulesProvider implements CalendarRulesProvider {
    public static final int $stable = 8;

    @NotNull
    private final PostMidnightBookingSource postMidnightBookingSource;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public HotelCalendarRulesProvider(@NotNull PostMidnightBookingSource postMidnightBookingSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(postMidnightBookingSource, "postMidnightBookingSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.postMidnightBookingSource = postMidnightBookingSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @NotNull
    public final ProductFlavourFeatureConfig getProductFlavourFeatureConfig() {
        return this.productFlavourFeatureConfig;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider
    @NotNull
    public CalendarRules getRules(FetchCalendarRulesParameters fetchCalendarRulesParameters) {
        int i14 = this.productFlavourFeatureConfig.enableLongTermStays() ? 330 : 28;
        LocalDate postMidnightFirstAvailableDate = this.postMidnightBookingSource.isCurrentlyPostMidnight() ? this.postMidnightBookingSource.getPostMidnightFirstAvailableDate() : null;
        if (this.productFlavourFeatureConfig.isVrBrand()) {
            postMidnightFirstAvailableDate = LocalDate.now();
        }
        return new CalendarRules(i14, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, false, false, true, postMidnightFirstAvailableDate);
    }
}
