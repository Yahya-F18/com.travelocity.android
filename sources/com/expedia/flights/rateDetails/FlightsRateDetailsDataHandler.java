package com.expedia.flights.rateDetails;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import kotlin.Metadata;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.MultiItemSelectProducts;

/* compiled from: FlightsRateDetailsDataHandler.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\f\u0010\u0010J+\u0010\f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\f\u0010\u0015J#\u0010\u001a\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H&¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H&¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b'\u0010\rR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00168&@&X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u00100\u001a\u0004\u0018\u00010\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00106\u001a\u0002018&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010<\u001a\u0004\u0018\u0001078&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010?\u001a\u0004\u0018\u0001078&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u001e\u0010C\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010BR\u001e\u0010I\u001a\u0004\u0018\u00010D8&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001e\u0010L\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010BR\u001e\u0010N\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001d\"\u0004\b'\u0010B¨\u0006O"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "getFlightRateDetailsCachedData", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "cachedData", "", "setFlightsRateDetailsCachedData", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;)V", "", FlightsConstants.LEG_NUMBER, "selectedFare", "setSelectedFare", "(II)V", "Llq/eg;", "multiItemSelectProducts", "(Llq/eg;)V", "", "jcid", "stepIndicatorJcid", CancelUrlParams.obid, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaSearchParams", "setFlightsSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "getDetailsJourneyContinuationId", "()Ljava/lang/String;", "getStepIndicatorJourneyContinuationId", "getNumberOfLegs", "()I", "", "isMetaDeepLink", "()Z", "restoreInsuranceCriteria", "()V", "clearInsuranceCriteria", "setPackageOfferId", "getFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "setFlightSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "getFlightMetaParams", "()Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "setFlightMetaParams", "(Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "flightMetaParams", "Lcom/expedia/flights/shared/OfferType;", "getOfferType", "()Lcom/expedia/flights/shared/OfferType;", "setOfferType", "(Lcom/expedia/flights/shared/OfferType;)V", "offerType", "Lmd0/hq1;", "getInsuranceCriteria", "()Lmd0/hq1;", "setInsuranceCriteria", "(Lmd0/hq1;)V", "insuranceCriteria", "getPreviousInsuranceCriteria", "setPreviousInsuranceCriteria", "previousInsuranceCriteria", "getUpsellOfferToken", "setUpsellOfferToken", "(Ljava/lang/String;)V", FlightsConstants.UPSELL_OFFER_TOKEN, "Lmd0/c81;", "getLastSelectedOfferToken", "()Lmd0/c81;", "setLastSelectedOfferToken", "(Lmd0/c81;)V", "lastSelectedOfferToken", "getOriginalBookingId", "setOriginalBookingId", UrlParamsAndKeys.obidParam, "getPackageOfferId", "packageOfferId", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsRateDetailsDataHandler {

    /* compiled from: FlightsRateDetailsDataHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void setSelectedFare$default(FlightsRateDetailsDataHandler flightsRateDetailsDataHandler, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedFare");
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            flightsRateDetailsDataHandler.setSelectedFare(str, str2, str3);
        }
    }

    void clearInsuranceCriteria();

    @NotNull
    String getDetailsJourneyContinuationId();

    FlightsRateDetailsMetaParams getFlightMetaParams();

    @NotNull
    FlightsRateDetailsCachedData getFlightRateDetailsCachedData();

    FlightSearchParams getFlightSearchParams();

    InsuranceCriteriaInput getInsuranceCriteria();

    FlightsOneClickFareLastSelectedTokensInput getLastSelectedOfferToken();

    int getNumberOfLegs();

    @NotNull
    OfferType getOfferType();

    String getOriginalBookingId();

    String getPackageOfferId();

    InsuranceCriteriaInput getPreviousInsuranceCriteria();

    @NotNull
    String getStepIndicatorJourneyContinuationId();

    String getUpsellOfferToken();

    boolean isMetaDeepLink();

    void restoreInsuranceCriteria();

    void setFlightMetaParams(FlightsRateDetailsMetaParams flightsRateDetailsMetaParams);

    void setFlightSearchParams(FlightSearchParams flightSearchParams);

    void setFlightsRateDetailsCachedData(@NotNull FlightsRateDetailsCachedData cachedData);

    void setFlightsSearchParams(FlightSearchParams flightSearchParams, FlightsRateDetailsMetaParams metaSearchParams);

    void setInsuranceCriteria(InsuranceCriteriaInput insuranceCriteriaInput);

    void setLastSelectedOfferToken(FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput);

    void setOfferType(@NotNull OfferType offerType);

    void setOriginalBookingId(String str);

    void setPackageOfferId(int legNumber, int selectedFare);

    void setPackageOfferId(String str);

    void setPreviousInsuranceCriteria(InsuranceCriteriaInput insuranceCriteriaInput);

    void setSelectedFare(int legNumber, int selectedFare);

    void setSelectedFare(@NotNull String jcid, @NotNull String stepIndicatorJcid, String obid);

    void setSelectedFare(MultiItemSelectProducts multiItemSelectProducts);

    void setUpsellOfferToken(String str);
}
