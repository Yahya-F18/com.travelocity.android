package com.expedia.flights.rateDetails;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.search.params.FlightsRateDetailsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.OfferType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p415lq.MultiItemSelectProducts;
import p714wr.FlightsJourneyAvailableFares;

/* compiled from: FlightsRateDetailsDataHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u000e\u0010\u0017J#\u0010\u001c\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0003J\u001f\u0010(\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u000fR\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u0010.\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010J\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u001f\"\u0004\bM\u0010NR$\u0010O\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010K\u001a\u0004\bP\u0010\u001f\"\u0004\bQ\u0010NR$\u0010R\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010K\u001a\u0004\bS\u0010\u001f\"\u0004\b(\u0010NR$\u0010U\u001a\u0004\u0018\u00010T8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z¨\u0006["}, m122960d2 = {"Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandlerImpl;", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsDataHandler;", "<init>", "()V", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "getFlightRateDetailsCachedData", "()Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "cachedData", "", "setFlightsRateDetailsCachedData", "(Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;)V", "", FlightsConstants.LEG_NUMBER, "selectedFare", "setSelectedFare", "(II)V", "Llq/eg;", "multiItemSelectProducts", "(Llq/eg;)V", "", "jcid", "stepIndicatorJcid", CancelUrlParams.obid, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "metaSearchParams", "setFlightsSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "getStepIndicatorJourneyContinuationId", "()Ljava/lang/String;", "getDetailsJourneyContinuationId", "getNumberOfLegs", "()I", "", "isMetaDeepLink", "()Z", "restoreInsuranceCriteria", "clearInsuranceCriteria", "setPackageOfferId", "flightsRateDetailsCachedData", "Lcom/expedia/flights/rateDetails/FlightsRateDetailsCachedData;", "Lcom/expedia/flights/rateDetails/RateDetailsScreenJCIDHolder;", "journeyContinuationIds", "Lcom/expedia/flights/rateDetails/RateDetailsScreenJCIDHolder;", "flightMetaParams", "Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "getFlightMetaParams", "()Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "setFlightMetaParams", "(Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "setFlightSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "Lcom/expedia/flights/shared/OfferType;", "offerType", "Lcom/expedia/flights/shared/OfferType;", "getOfferType", "()Lcom/expedia/flights/shared/OfferType;", "setOfferType", "(Lcom/expedia/flights/shared/OfferType;)V", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/hq1;", "getInsuranceCriteria", "()Lmd0/hq1;", "setInsuranceCriteria", "(Lmd0/hq1;)V", "previousInsuranceCriteria", "getPreviousInsuranceCriteria", "setPreviousInsuranceCriteria", FlightsConstants.UPSELL_OFFER_TOKEN, "Ljava/lang/String;", "getUpsellOfferToken", "setUpsellOfferToken", "(Ljava/lang/String;)V", UrlParamsAndKeys.obidParam, "getOriginalBookingId", "setOriginalBookingId", "packageOfferId", "getPackageOfferId", "Lmd0/c81;", "lastSelectedOfferToken", "Lmd0/c81;", "getLastSelectedOfferToken", "()Lmd0/c81;", "setLastSelectedOfferToken", "(Lmd0/c81;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsDataHandlerImpl implements FlightsRateDetailsDataHandler {
    public static final int $stable = 8;
    private FlightsRateDetailsMetaParams flightMetaParams;
    private FlightSearchParams flightSearchParams;
    private FlightsRateDetailsCachedData flightsRateDetailsCachedData;
    private InsuranceCriteriaInput insuranceCriteria;
    private RateDetailsScreenJCIDHolder journeyContinuationIds;
    private FlightsOneClickFareLastSelectedTokensInput lastSelectedOfferToken;

    @NotNull
    private OfferType offerType = OfferType.STANDARD_OFFER;
    private String originalBookingId;
    private String packageOfferId;
    private InsuranceCriteriaInput previousInsuranceCriteria;
    private String upsellOfferToken;

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void clearInsuranceCriteria() {
        setInsuranceCriteria(null);
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public String getDetailsJourneyContinuationId() {
        String detailsJCID;
        RateDetailsScreenJCIDHolder rateDetailsScreenJCIDHolder = this.journeyContinuationIds;
        if (rateDetailsScreenJCIDHolder != null && (detailsJCID = rateDetailsScreenJCIDHolder.getDetailsJCID()) != null) {
            return detailsJCID;
        }
        FlightsRateDetailsMetaParams flightMetaParams = getFlightMetaParams();
        String journeyIdentifier = flightMetaParams != null ? flightMetaParams.getJourneyIdentifier() : null;
        return journeyIdentifier == null ? "" : journeyIdentifier;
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
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray;
        Integer numberOfLegs;
        FlightsRateDetailsCachedData flightsRateDetailsCachedData = this.flightsRateDetailsCachedData;
        if (flightsRateDetailsCachedData != null && (numberOfLegs = flightsRateDetailsCachedData.getNumberOfLegs()) != null) {
            return numberOfLegs.intValue();
        }
        FlightsRateDetailsCachedData flightsRateDetailsCachedData2 = this.flightsRateDetailsCachedData;
        if (flightsRateDetailsCachedData2 == null) {
            FlightSearchParams flightSearchParams = getFlightSearchParams();
            Intrinsics.m123812g(flightSearchParams);
            return flightSearchParams.getNumberOfLegs();
        }
        int i14 = 0;
        if (flightsRateDetailsCachedData2 != null && (flightsDetailsAndFareInfoArray = flightsRateDetailsCachedData2.getFlightsDetailsAndFareInfoArray()) != null) {
            int length = flightsDetailsAndFareInfoArray.length;
            int i15 = 0;
            int i16 = 0;
            while (i14 < length) {
                int i17 = i16 + 1;
                if (flightsDetailsAndFareInfoArray[i14] != null) {
                    i15 = i16;
                }
                i14++;
                i16 = i17;
            }
            i14 = i15;
        }
        return i14 + 1;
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

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    @NotNull
    public String getStepIndicatorJourneyContinuationId() {
        String stepIndicatorJCID;
        RateDetailsScreenJCIDHolder rateDetailsScreenJCIDHolder = this.journeyContinuationIds;
        return (rateDetailsScreenJCIDHolder == null || (stepIndicatorJCID = rateDetailsScreenJCIDHolder.getStepIndicatorJCID()) == null) ? "" : stepIndicatorJCID;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public String getUpsellOfferToken() {
        return this.upsellOfferToken;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public boolean isMetaDeepLink() {
        return getFlightMetaParams() != null;
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void restoreInsuranceCriteria() {
        setInsuranceCriteria(getPreviousInsuranceCriteria());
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
    public void setSelectedFare(int legNumber, int selectedFare) {
        RateDetailsScreenJCIDHolder rateDetailsScreenJCIDHolder;
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray;
        FlightsJourneyAvailableFares flightsJourneyAvailableFares;
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray2;
        FlightsJourneyAvailableFares flightsJourneyAvailableFares2;
        FlightsJourneyAvailableFares[] flightsDetailsAndFareInfoArray3;
        FlightsJourneyAvailableFares flightsJourneyAvailableFares3;
        if (getOfferType() == OfferType.STANDARD_OFFER) {
            FlightsRateDetailsCachedData flightsRateDetailsCachedData = this.flightsRateDetailsCachedData;
            if (flightsRateDetailsCachedData != null && (flightsDetailsAndFareInfoArray3 = flightsRateDetailsCachedData.getFlightsDetailsAndFareInfoArray()) != null && (flightsJourneyAvailableFares3 = flightsDetailsAndFareInfoArray3[legNumber]) != null) {
                flightsJourneyAvailableFares3.m254054b();
            }
            rateDetailsScreenJCIDHolder = new RateDetailsScreenJCIDHolder("", "");
        } else {
            FlightsRateDetailsCachedData flightsRateDetailsCachedData2 = this.flightsRateDetailsCachedData;
            if (flightsRateDetailsCachedData2 != null && (flightsDetailsAndFareInfoArray2 = flightsRateDetailsCachedData2.getFlightsDetailsAndFareInfoArray()) != null && (flightsJourneyAvailableFares2 = flightsDetailsAndFareInfoArray2[legNumber]) != null) {
                flightsJourneyAvailableFares2.m254053a();
            }
            FlightsRateDetailsCachedData flightsRateDetailsCachedData3 = this.flightsRateDetailsCachedData;
            if (flightsRateDetailsCachedData3 != null && (flightsDetailsAndFareInfoArray = flightsRateDetailsCachedData3.getFlightsDetailsAndFareInfoArray()) != null && (flightsJourneyAvailableFares = flightsDetailsAndFareInfoArray[legNumber]) != null) {
                flightsJourneyAvailableFares.m254053a();
            }
            rateDetailsScreenJCIDHolder = new RateDetailsScreenJCIDHolder("", "");
        }
        this.journeyContinuationIds = rateDetailsScreenJCIDHolder;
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

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setSelectedFare(MultiItemSelectProducts multiItemSelectProducts) {
    }

    @Override // com.expedia.flights.rateDetails.FlightsRateDetailsDataHandler
    public void setSelectedFare(@NotNull String jcid, @NotNull String stepIndicatorJcid, String obid) {
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        Intrinsics.checkNotNullParameter(stepIndicatorJcid, "stepIndicatorJcid");
        this.journeyContinuationIds = new RateDetailsScreenJCIDHolder(jcid, stepIndicatorJcid);
        setOriginalBookingId(obid);
    }
}
