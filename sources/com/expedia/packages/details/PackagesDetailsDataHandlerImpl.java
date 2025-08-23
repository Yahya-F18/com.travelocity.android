package com.expedia.packages.details;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.rateDetails.FlightsRateDetailsCachedData;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.shared.data.SelectedProducts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.MultiItemSelectProducts;
import p714wr.FlightsJourneyAvailableFares;

/* compiled from: PackagesDetailsDataHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J#\u0010\u001f\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010#J\u0019\u0010\u0010\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b\u0010\u0010&J)\u0010\u0010\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010#R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010D\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR$\u0010M\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010\r\"\u0004\bP\u0010\u0011R$\u0010Q\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010N\u001a\u0004\bR\u0010\r\"\u0004\bS\u0010\u0011R$\u0010T\u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010\r\"\u0004\b.\u0010\u0011R\u0018\u0010V\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010NR\u0018\u0010W\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010Z\u001a\u0004\u0018\u00010Y8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006`"}, m122960d2 = {"Lcom/expedia/packages/details/PackagesDetailsDataHandlerImpl;", "Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "<init>", "()V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "getFlightRateDetailsCachedData", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "cachedData", "", "setFlightsRateDetailsCachedData", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;)V", "", "getDetailsJourneyContinuationId", "()Ljava/lang/String;", "getFlightsPriceToken", "multiItemPriceToken", "setSelectedFare", "(Ljava/lang/String;)V", "", "getNumberOfLegs", "()I", "getStepIndicatorJourneyContinuationId", "", "isMetaDeepLink", "()Z", "restoreInsuranceCriteria", "clearInsuranceCriteria", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaSearchParams", "setFlightsSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", FlightsConstants.LEG_NUMBER, "selectedFare", "(II)V", "Llq/eg;", "multiItemSelectProducts", "(Llq/eg;)V", "jcid", "stepIndicatorJcid", CancelUrlParams.obid, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/packages/shared/data/SelectedProducts;", "getSelectedProducts", "()Lcom/expedia/packages/shared/data/SelectedProducts;", "setPackageOfferId", "flightsRateDetailsCachedData", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "setFlightSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "flightMetaParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "getFlightMetaParams", "()Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "setFlightMetaParams", "(Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "Lcom/expedia/flights/shared/OfferType;", "offerType", "Lcom/expedia/flights/shared/OfferType;", "getOfferType", "()Lcom/expedia/flights/shared/OfferType;", "setOfferType", "(Lcom/expedia/flights/shared/OfferType;)V", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/hq1;", "getInsuranceCriteria", "()Lmd0/hq1;", "setInsuranceCriteria", "(Lmd0/hq1;)V", "previousInsuranceCriteria", "getPreviousInsuranceCriteria", "setPreviousInsuranceCriteria", FlightsConstants.UPSELL_OFFER_TOKEN, "Ljava/lang/String;", "getUpsellOfferToken", "setUpsellOfferToken", UrlParamsAndKeys.obidParam, "getOriginalBookingId", "setOriginalBookingId", "packageOfferId", "getPackageOfferId", "priceToken", "selectedProducts", "Lcom/expedia/packages/shared/data/SelectedProducts;", "Lmd0/c81;", "lastSelectedOfferToken", "Lmd0/c81;", "getLastSelectedOfferToken", "()Lmd0/c81;", "setLastSelectedOfferToken", "(Lmd0/c81;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesDetailsDataHandlerImpl implements PackagesDetailsDataHandler {
    public static final int $stable = 8;
    private FlightsRateDetailsMetaParams flightMetaParams;
    private FlightSearchParams flightSearchParams;
    private FlightsRateDetailsCachedData flightsRateDetailsCachedData;
    private InsuranceCriteriaInput insuranceCriteria;
    private FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken;

    @NotNull
    private OfferType offerType = OfferType.STANDARD_OFFER;
    private String originalBookingId;
    private String packageOfferId;
    private InsuranceCriteriaInput previousInsuranceCriteria;
    private String priceToken;
    private SelectedProducts selectedProducts;
    private String upsellOfferToken;

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public String getDetailsJourneyContinuationId() {
        return "";
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public FlightsRateDetailsMetaParams getFlightMetaParams() {
        return this.flightMetaParams;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public FlightsRateDetailsCachedData getFlightRateDetailsCachedData() {
        FlightsRateDetailsCachedData flightsRateDetailsCachedData = this.flightsRateDetailsCachedData;
        if (flightsRateDetailsCachedData != null) {
            return flightsRateDetailsCachedData;
        }
        FlightSearchParams flightSearchParams = getFlightSearchParams();
        FlightsJourneyAvailableFares[] flightsJourneyAvailableFaresArr = new FlightsJourneyAvailableFares[0];
        FlightSearchParams flightSearchParams2 = getFlightSearchParams();
        return new FlightsRateDetailsCachedData(flightSearchParams, flightsJourneyAvailableFaresArr, flightSearchParams2 != null ? Integer.valueOf(flightSearchParams2.getNumberOfLegs()) : null, null, 8, null);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public FlightSearchParams getFlightSearchParams() {
        return this.flightSearchParams;
    }

    @Override // com.expedia.packages.details.PackagesDetailsDataHandler
    @NotNull
    public String getFlightsPriceToken() {
        String str = this.priceToken;
        return str == null ? "" : str;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public InsuranceCriteriaInput getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public int getNumberOfLegs() {
        return 2;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public OfferType getOfferType() {
        return this.offerType;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public String getOriginalBookingId() {
        return this.originalBookingId;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public String getPackageOfferId() {
        return this.packageOfferId;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public InsuranceCriteriaInput getPreviousInsuranceCriteria() {
        return this.previousInsuranceCriteria;
    }

    @Override // com.expedia.packages.details.PackagesDetailsDataHandler
    public SelectedProducts getSelectedProducts() {
        return this.selectedProducts;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public String getStepIndicatorJourneyContinuationId() {
        return "";
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public String getUpsellOfferToken() {
        return this.upsellOfferToken;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public boolean isMetaDeepLink() {
        return false;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setFlightMetaParams(FlightsRateDetailsMetaParams flightsRateDetailsMetaParams) {
        this.flightMetaParams = flightsRateDetailsMetaParams;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setFlightSearchParams(FlightSearchParams flightSearchParams) {
        this.flightSearchParams = flightSearchParams;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setFlightsRateDetailsCachedData(@NotNull FlightsRateDetailsCachedData cachedData) {
        Intrinsics.checkNotNullParameter(cachedData, "cachedData");
        this.flightsRateDetailsCachedData = cachedData;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setFlightsSearchParams(FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams metaSearchParams) {
        setFlightSearchParams(flightSearchParams);
        setFlightMetaParams(metaSearchParams);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setInsuranceCriteria(InsuranceCriteriaInput insuranceCriteriaInput) {
        this.insuranceCriteria = insuranceCriteriaInput;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setLastSelectedOfferToken(FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput) {
        this.lastSelectedOfferToken = flightsOneClickFareLastSelectedTokensInput;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setOfferType(@NotNull OfferType offerType) {
        Intrinsics.checkNotNullParameter(offerType, "<set-?>");
        this.offerType = offerType;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setOriginalBookingId(String str) {
        this.originalBookingId = str;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setPackageOfferId(String str) {
        this.packageOfferId = str;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setPreviousInsuranceCriteria(InsuranceCriteriaInput insuranceCriteriaInput) {
        this.previousInsuranceCriteria = insuranceCriteriaInput;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setSelectedFare(@NotNull String jcid, @NotNull String stepIndicatorJcid, String obid) {
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        Intrinsics.checkNotNullParameter(stepIndicatorJcid, "stepIndicatorJcid");
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setUpsellOfferToken(String str) {
        this.upsellOfferToken = str;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setPackageOfferId(int legNumber, int selectedFare) {
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray;
        FlightsJourneyAvailableFares flightsJourneyAvailableFares;
        FlightsRateDetailsCachedData flightsRateDetailsCachedData = this.flightsRateDetailsCachedData;
        if (flightsRateDetailsCachedData != null && (flightsDetailsAndFareInfoArray = flightsRateDetailsCachedData.getFlightsDetailsAndFareInfoArray()) != null && (flightsJourneyAvailableFares = flightsDetailsAndFareInfoArray[legNumber]) != null) {
            flightsJourneyAvailableFares.m254054b();
        }
        setPackageOfferId(null);
    }

    @Override // com.expedia.packages.details.PackagesDetailsDataHandler
    public void setSelectedFare(String multiItemPriceToken) {
        this.priceToken = multiItemPriceToken;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setSelectedFare(int legNumber, int selectedFare) {
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray;
        FlightsJourneyAvailableFares flightsJourneyAvailableFares;
        FlightsRateDetailsCachedData flightsRateDetailsCachedData = this.flightsRateDetailsCachedData;
        if (flightsRateDetailsCachedData != null && (flightsDetailsAndFareInfoArray = flightsRateDetailsCachedData.getFlightsDetailsAndFareInfoArray()) != null && (flightsJourneyAvailableFares = flightsDetailsAndFareInfoArray[legNumber]) != null) {
            flightsJourneyAvailableFares.m254054b();
        }
        this.priceToken = null;
        this.selectedProducts = new SelectedProducts(null, null, null);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setSelectedFare(MultiItemSelectProducts multiItemSelectProducts) {
        this.priceToken = multiItemSelectProducts != null ? multiItemSelectProducts.getMultiItemPriceToken() : null;
        this.selectedProducts = new SelectedProducts(multiItemSelectProducts != null ? PackagesGraphQLExtensions.INSTANCE.toPropertyNaturalKey(multiItemSelectProducts) : null, multiItemSelectProducts != null ? PackagesGraphQLExtensions.INSTANCE.toFlightNaturalKey(multiItemSelectProducts) : null, multiItemSelectProducts != null ? PackagesGraphQLExtensions.INSTANCE.toCarNaturalKey(multiItemSelectProducts) : null);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void clearInsuranceCriteria() {
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void restoreInsuranceCriteria() {
    }
}
