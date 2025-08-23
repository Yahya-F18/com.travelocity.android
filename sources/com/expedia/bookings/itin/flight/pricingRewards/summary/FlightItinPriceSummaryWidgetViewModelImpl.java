package com.expedia.bookings.itin.flight.pricingRewards.summary;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.common.TaxesLabelProvider;
import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel;
import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModelImpl;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.FareTotal;
import com.expedia.bookings.itin.tripstore.data.Insurance;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.SplitTicket;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPriceSummaryWidgetViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b#\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*R(\u0010.\u001a\u0010\u0012\f\u0012\n -*\u0004\u0018\u00010,0,0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u00102\u001a\b\u0012\u0004\u0012\u00020\u00160+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModelImpl;", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "fontProvider", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "itinInsuranceUtil", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "taxesLabelProvider", "<init>", "(Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;Lcom/expedia/bookings/itin/common/TaxesLabelProvider;)V", "itin", "", "isEligibleForInsurance", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Z", "it", "", "createFlightLevelPricingContainers", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "flights", "createMultipleFlightPricingContainersWithTitles", "(Ljava/util/List;)V", "createSingleFlightPricingContainerWithNoTitle", "createDiscountAndInsuranceContainerIfApplicable", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lcom/expedia/bookings/itin/utils/ItinInsuranceUtil;", "Lcom/expedia/bookings/itin/common/TaxesLabelProvider;", "Lvt3/b;", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "kotlin.jvm.PlatformType", "createFlightPricingContainerSubject", "Lvt3/b;", "getCreateFlightPricingContainerSubject", "()Lvt3/b;", "priceSummaryWidgetVisibilitySubject", "getPriceSummaryWidgetVisibilitySubject", "Lkotlin/Function0;", "clearFlightPricingContainerCompletion", "Lkotlin/jvm/functions/Function0;", "getClearFlightPricingContainerCompletion", "()Lkotlin/jvm/functions/Function0;", "setClearFlightPricingContainerCompletion", "(Lkotlin/jvm/functions/Function0;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPriceSummaryWidgetViewModelImpl implements FlightItinPriceSummaryWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private Function0<Unit> clearFlightPricingContainerCompletion;

    @NotNull
    private final C78332b<FlightItinPricingContainerViewModel> createFlightPricingContainerSubject;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final ItinInsuranceUtil itinInsuranceUtil;

    @NotNull
    private final C78332b<Boolean> priceSummaryWidgetVisibilitySubject;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final TaxesLabelProvider taxesLabelProvider;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    public FlightItinPriceSummaryWidgetViewModelImpl(@NotNull C78331a<Itin> itinSubject, @NotNull StringSource stringProvider, @NotNull FontProvider fontProvider, @NotNull ItinIdentifier identifier, @NotNull BrandNameSource brandNameSource, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, @NotNull ItinInsuranceUtil itinInsuranceUtil, @NotNull TaxesLabelProvider taxesLabelProvider) {
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        Intrinsics.checkNotNullParameter(itinInsuranceUtil, "itinInsuranceUtil");
        Intrinsics.checkNotNullParameter(taxesLabelProvider, "taxesLabelProvider");
        this.stringProvider = stringProvider;
        this.fontProvider = fontProvider;
        this.identifier = identifier;
        this.brandNameSource = brandNameSource;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        this.itinInsuranceUtil = itinInsuranceUtil;
        this.taxesLabelProvider = taxesLabelProvider;
        C78332b<FlightItinPricingContainerViewModel> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.createFlightPricingContainerSubject = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.priceSummaryWidgetVisibilitySubject = c78332bM246056c2;
        this.clearFlightPricingContainerCompletion = new Function0() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                FlightItinPriceSummaryWidgetViewModelImpl.this.getClearFlightPricingContainerCompletion().invoke();
                Intrinsics.m123812g(itin);
                boolean z14 = (TripExtensionsKt.isPackage(itin) || TripExtensionsKt.isMultiItemCheckout(itin)) ? false : true;
                FlightItinPriceSummaryWidgetViewModelImpl.this.getPriceSummaryWidgetVisibilitySubject().onNext(Boolean.valueOf(z14));
                if (z14) {
                    FlightItinPriceSummaryWidgetViewModelImpl.this.createFlightLevelPricingContainers(itin);
                    FlightItinPriceSummaryWidgetViewModelImpl.this.createDiscountAndInsuranceContainerIfApplicable(itin);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createFlightLevelPricingContainers(Itin it) {
        List<ItinFlight> allFlights = it.getAllFlights();
        if (allFlights.size() == 1) {
            createSingleFlightPricingContainerWithNoTitle(allFlights);
        } else if (allFlights.size() > 1) {
            createMultipleFlightPricingContainersWithTitles(allFlights);
        }
    }

    private final void createMultipleFlightPricingContainersWithTitles(List<ItinFlight> flights) {
        ItinLeg itinLeg;
        int i14 = 0;
        for (Object obj : flights) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ItinFlight itinFlight = (ItinFlight) obj;
            List<ItinLeg> legs = itinFlight.getLegs();
            if (legs != null && (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) != null) {
                AirportInfo departingAirport = itinLeg.getDepartingAirport();
                String code = departingAirport != null ? departingAirport.getCode() : null;
                AirportInfo arrivalAirport = itinLeg.getArrivalAirport();
                String code2 = arrivalAirport != null ? arrivalAirport.getCode() : null;
                if (code != null && code2 != null) {
                    String strFetchWithPhrase = this.stringProvider.fetchWithPhrase(C9867R.string.itin_flight_pricing_and_rewards_flight_title_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("number", String.valueOf(i15)), TuplesKt.m122991a("departure", code), TuplesKt.m122991a("arrival", code2)));
                    FlightItinPricingContainerViewModelImpl flightItinPricingContainerViewModelImpl = new FlightItinPricingContainerViewModelImpl(itinFlight, this.stringProvider, this.fontProvider, this.brandNameSource, this.taxesLabelProvider);
                    flightItinPricingContainerViewModelImpl.getTitleSubject().onNext(strFetchWithPhrase);
                    getCreateFlightPricingContainerSubject().onNext(flightItinPricingContainerViewModelImpl);
                }
            }
            i14 = i15;
        }
    }

    private final void createSingleFlightPricingContainerWithNoTitle(List<ItinFlight> flights) {
        getCreateFlightPricingContainerSubject().onNext(new FlightItinPricingContainerViewModelImpl((ItinFlight) CollectionsKt.m123361v0(flights), this.stringProvider, this.fontProvider, this.brandNameSource, this.taxesLabelProvider));
    }

    private final boolean isEligibleForInsurance(Itin itin) {
        Insurance insurance;
        if (!this.tripsFeatureEligibilityChecker.isEligibleForInsurancePlayback(itin, this.identifier.getUniqueId()) || (insurance = this.itinInsuranceUtil.getInsurance(itin, this.identifier.getUniqueId())) == null) {
            return false;
        }
        TotalTripPrice price = insurance.getPrice();
        String totalFormatted = price != null ? price.getTotalFormatted() : null;
        return !(totalFormatted == null || totalFormatted.length() == 0);
    }

    public final void createDiscountAndInsuranceContainerIfApplicable(@NotNull Itin itin) {
        String expediaDiscountFormatted;
        FareTotal fareTotal;
        FareTotal fareTotal2;
        Intrinsics.checkNotNullParameter(itin, "itin");
        SplitTicket splitTicketDetail = itin.getSplitTicketDetail();
        if (splitTicketDetail == null || (fareTotal2 = splitTicketDetail.getFareTotal()) == null || (expediaDiscountFormatted = fareTotal2.getExpediaDiscountFormatted()) == null) {
            ItinFlight flightMatchingUniqueIdOrFirstFlightIfPresent = TripExtensionsKt.getFlightMatchingUniqueIdOrFirstFlightIfPresent(itin, this.identifier.getUniqueId());
            expediaDiscountFormatted = (flightMatchingUniqueIdOrFirstFlightIfPresent == null || (fareTotal = flightMatchingUniqueIdOrFirstFlightIfPresent.getFareTotal()) == null) ? null : fareTotal.getExpediaDiscountFormatted();
        }
        if (isEligibleForInsurance(itin) || expediaDiscountFormatted != null) {
            getCreateFlightPricingContainerSubject().onNext(new FlightItinDiscountInsuranceContainerViewModelImpl(itin, this.fontProvider, this.stringProvider, this.identifier, this.brandNameSource, this.tripsFeatureEligibilityChecker, this.itinInsuranceUtil));
        }
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel
    @NotNull
    public Function0<Unit> getClearFlightPricingContainerCompletion() {
        return this.clearFlightPricingContainerCompletion;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel
    @NotNull
    public C78332b<FlightItinPricingContainerViewModel> getCreateFlightPricingContainerSubject() {
        return this.createFlightPricingContainerSubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel
    @NotNull
    public C78332b<Boolean> getPriceSummaryWidgetVisibilitySubject() {
        return this.priceSummaryWidgetVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidgetViewModel
    public void setClearFlightPricingContainerCompletion(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.clearFlightPricingContainerCompletion = function0;
    }
}
