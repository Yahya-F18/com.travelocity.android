package com.expedia.bookings.itin.flight.pricingRewards.summary.container;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.itin.tripstore.data.AncillaryFees;
import com.expedia.bookings.itin.tripstore.data.FarePerPassenger;
import com.expedia.bookings.itin.tripstore.data.FareTotal;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightItinPricingContainerViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", Constants.PRODUCT_FLIGHT, "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "fontProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "taxesLabelProvider", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "createLabels", "", "setCouponAppliedIfAvailable", "setBookingFeeIfAvailable", "setAirlineCardFeeIfAvailable", "setTravelerPriceBreakdown", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPricingContainerViewModelImpl extends FlightItinPricingContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final ItinFlight flight;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    public FlightItinPricingContainerViewModelImpl(@NotNull ItinFlight flight, @NotNull StringSource stringProvider, @NotNull FontProvider fontProvider, @NotNull BrandNameSource brandNameSource, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(flight, "flight");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.flight = flight;
        this.stringProvider = stringProvider;
        this.fontProvider = fontProvider;
        this.brandNameSource = brandNameSource;
        this.taxesLabelProvider = taxesLabelProvider;
    }

    private final void setAirlineCardFeeIfAvailable(ItinFlight flight) {
        String airlineCardFeeFormatted;
        FareTotal fareTotal = flight.getFareTotal();
        if (fareTotal == null || (airlineCardFeeFormatted = fareTotal.getAirlineCardFeeFormatted()) == null) {
            return;
        }
        getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetch(C9867R.string.itin_flights_pricing_and_rewards_airline_card_fee_label), airlineCardFeeFormatted, C9867R.color.itin_flight_price_summary_label_neutral_900, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setBookingFeeIfAvailable(ItinFlight flight) {
        String expediaServiceFeeFormatted;
        FareTotal fareTotal = flight.getFareTotal();
        if (fareTotal == null || (expediaServiceFeeFormatted = fareTotal.getExpediaServiceFeeFormatted()) == null) {
            return;
        }
        getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetchWithPhrase(C9867R.string.flight_itin_brand_booking_fee_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandNameSource.getBrandName()))), expediaServiceFeeFormatted, C9867R.color.itin_flight_price_summary_label_neutral_900, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setCouponAppliedIfAvailable(ItinFlight flight) {
        String couponDiscountFormatted;
        FareTotal fareTotal = flight.getFareTotal();
        if (fareTotal == null || (couponDiscountFormatted = fareTotal.getCouponDiscountFormatted()) == null) {
            return;
        }
        getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetch(C9867R.string.itin_flights_pricing_and_rewards_coupon_applied_label), couponDiscountFormatted, C9867R.color.flight_itin_pricing_rewards_discount_text_color, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
    }

    private final void setTravelerPriceBreakdown(ItinFlight flight) {
        AncillaryFees ancillaryFees;
        AncillaryFees ancillaryFees2;
        List<FarePerPassenger> farePerPassenger = flight.getFarePerPassenger();
        if (farePerPassenger != null) {
            int i14 = 0;
            for (Object obj : farePerPassenger) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                FarePerPassenger farePerPassenger2 = (FarePerPassenger) obj;
                String strValueOf = String.valueOf(i15);
                String passengerTypeCodeLocalized = farePerPassenger2.getPassengerTypeCodeLocalized();
                String totalFormatted = farePerPassenger2.getTotalFormatted();
                if (totalFormatted != null && !StringsKt.m130339n0(totalFormatted) && passengerTypeCodeLocalized != null && !StringsKt.m130339n0(passengerTypeCodeLocalized)) {
                    getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_price_summary_traveler_title_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("number", strValueOf), TuplesKt.m122991a("traveler_type", passengerTypeCodeLocalized))), totalFormatted, C9867R.color.itin_flight_price_summary_label_neutral_900, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
                }
                String baseFormatted = farePerPassenger2.getBaseFormatted();
                if (baseFormatted != null && !StringsKt.m130339n0(baseFormatted)) {
                    getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetch(C9867R.string.Flight), baseFormatted, C9867R.color.flight_itin_pricing_rewards_grey, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
                }
                List<AncillaryFees> ancillaryFees3 = farePerPassenger2.getAncillaryFees();
                String amountFormatted = null;
                String seatNumber = (ancillaryFees3 == null || (ancillaryFees2 = (AncillaryFees) CollectionsKt.firstOrNull(ancillaryFees3)) == null) ? null : ancillaryFees2.getSeatNumber();
                List<AncillaryFees> ancillaryFees4 = farePerPassenger2.getAncillaryFees();
                if (ancillaryFees4 != null && (ancillaryFees = (AncillaryFees) CollectionsKt.firstOrNull(ancillaryFees4)) != null) {
                    amountFormatted = ancillaryFees.getAmountFormatted();
                }
                String str = amountFormatted;
                if (seatNumber != null && !StringsKt.m130339n0(seatNumber) && str != null && !StringsKt.m130339n0(str)) {
                    getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_price_summary_seat_price_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("seat_number", seatNumber))), str, C9867R.color.flight_itin_pricing_rewards_grey, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
                }
                String taxesFormatted = farePerPassenger2.getTaxesFormatted();
                if (taxesFormatted != null && !StringsKt.m130339n0(taxesFormatted)) {
                    getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(TaxesLabelProvider.DefaultImpls.getTaxesLabel$default(this.taxesLabelProvider, null, TripExtensionsKt.isSwissDomestic(flight), null, 5, null), taxesFormatted, C9867R.color.flight_itin_pricing_rewards_grey, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
                }
                i14 = i15;
            }
        }
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel
    public void createLabels() {
        setTravelerPriceBreakdown(this.flight);
        setAirlineCardFeeIfAvailable(this.flight);
        setBookingFeeIfAvailable(this.flight);
        setCouponAppliedIfAvailable(this.flight);
    }
}
