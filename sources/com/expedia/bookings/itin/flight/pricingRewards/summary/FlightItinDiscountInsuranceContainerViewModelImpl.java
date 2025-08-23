package com.expedia.bookings.itin.flight.pricingRewards.summary;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.FareTotal;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.SplitTicket;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Deprecated;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightItinDiscountInsuranceContainerViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinDiscountInsuranceContainerViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "fontProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "itinInsuranceUtil", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;)V", "createLabels", "", "setDiscountIfAvailable", "setInsuranceIfAvailable", "createInsuranceItem", "insurance", "Lcom/expedia/bookings/itin/tripstore/data/Insurance;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightItinDiscountInsuranceContainerViewModelImpl extends FlightItinPricingContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final Itin itin;

    @NotNull
    private final ItinInsuranceUtil itinInsuranceUtil;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    public FlightItinDiscountInsuranceContainerViewModelImpl(@NotNull Itin itin, @NotNull FontProvider fontProvider, @NotNull StringSource stringProvider, @NotNull ItinIdentifier identifier, @NotNull BrandNameSource brandNameSource, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinInsuranceUtil itinInsuranceUtil) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinInsuranceUtil, "itinInsuranceUtil");
        this.itin = itin;
        this.fontProvider = fontProvider;
        this.stringProvider = stringProvider;
        this.identifier = identifier;
        this.brandNameSource = brandNameSource;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinInsuranceUtil = itinInsuranceUtil;
    }

    private final void createInsuranceItem(Insurance insurance) {
        String displayName = insurance.getDisplayName();
        TotalTripPrice price = insurance.getPrice();
        String totalFormatted = price != null ? price.getTotalFormatted() : null;
        String displayName2 = insurance.getDisplayName();
        if (displayName == null || displayName.length() == 0 || totalFormatted == null) {
            return;
        }
        if (insurance.getBookingStatus() == BookingStatus.CANCELLED) {
            displayName2 = this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_insurance_cancelled_label_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("displayname", displayName)));
        }
        String str = displayName2;
        if (str != null) {
            getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(str, totalFormatted, C9867R.color.itin_price_summary_label_gray_dark, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
        }
    }

    private final void setDiscountIfAvailable(Itin itin) {
        String expediaDiscountFormatted;
        FareTotal fareTotal;
        FareTotal fareTotal2;
        SplitTicket splitTicketDetail = itin.getSplitTicketDetail();
        if (splitTicketDetail == null || (fareTotal2 = splitTicketDetail.getFareTotal()) == null || (expediaDiscountFormatted = fareTotal2.getExpediaDiscountFormatted()) == null) {
            ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent = TripExtensionsKt.getFlightMatchingUniqueIdOrFirstFlightIfPresent(itin, this.identifier.getUniqueId());
            expediaDiscountFormatted = (flightMatchingUniqueIdOrFirstFlightIfPresent == null || (fareTotal = flightMatchingUniqueIdOrFirstFlightIfPresent.getFareTotal()) == null) ? null : fareTotal.getExpediaDiscountFormatted();
        }
        String str = expediaDiscountFormatted;
        if (str != null) {
            getCreatePricingLabelSubject().onNext(new ItinPricingRewardsPriceLineItem(this.stringProvider.fetchWithPhrase(C9867R.string.itin_flights_pricing_and_rewards_discount_label_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("brand", this.brandNameSource.getBrandName()))), str, C9867R.color.flight_itin_pricing_rewards_discount_text_color, 0.0f, this.fontProvider.getFont(EnumC72525i.f292902e), 8, null));
        }
    }

    private final void setInsuranceIfAvailable(Itin itin) {
        Insurance insurance;
        if (!this.tripsFeatureEligibilityChecker.isEligibleForInsurancePlayback(itin, this.identifier.getUniqueId()) || (insurance = this.itinInsuranceUtil.getInsurance(itin, this.identifier.getUniqueId())) == null) {
            return;
        }
        createInsuranceItem(insurance);
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel
    public void createLabels() {
        setDiscountIfAvailable(this.itin);
        setInsuranceIfAvailable(this.itin);
    }
}
