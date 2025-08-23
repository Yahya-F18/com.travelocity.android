package com.expedia.flights.search.params;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSortOptionTypeInput;
import md0.InsuranceCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.i91;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;

/* compiled from: FlightSearchQueryParams.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b,\u0010-J\u008a\u0001\u0010.\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b0\u0010-J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u001bJ\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b7\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010<\u001a\u0004\b=\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bA\u0010%R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bC\u0010'R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010D\u001a\u0004\bE\u0010)R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010F\u001a\u0004\bG\u0010+R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010-¨\u0006J"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "Lmd0/i91;", "queryState", "Lmd0/m91;", "searchComponentCriteria", "Llq/aa;", "flightsJourneySearchCriteria", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lmd0/dc1;", ShareLogConstants.SORT_TYPE, "", "Lmd0/r91;", "filtersList", "Lmd0/hq1;", "insuranceCriteriaInput", "", UrlParamsAndKeys.obidParam, "<init>", "(ILcom/expedia/bookings/data/flights/FlightSearchParams;Lmd0/i91;Lmd0/m91;Llq/aa;Lmd0/ge3;Lmd0/dc1;Ljava/util/List;Lmd0/hq1;Ljava/lang/String;)V", "component1", "()I", "component2", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "component3", "()Lmd0/i91;", "component4", "()Lmd0/m91;", "component5", "()Llq/aa;", "component6", "()Lmd0/ge3;", "component7", "()Lmd0/dc1;", "component8", "()Ljava/util/List;", "component9", "()Lmd0/hq1;", "component10", "()Ljava/lang/String;", "copy", "(ILcom/expedia/bookings/data/flights/FlightSearchParams;Lmd0/i91;Lmd0/m91;Llq/aa;Lmd0/ge3;Lmd0/dc1;Ljava/util/List;Lmd0/hq1;Ljava/lang/String;)Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getLegNumber", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getSearchParams", "Lmd0/i91;", "getQueryState", "Lmd0/m91;", "getSearchComponentCriteria", "Llq/aa;", "getFlightsJourneySearchCriteria", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "Lmd0/dc1;", "getSortType", "Ljava/util/List;", "getFiltersList", "Lmd0/hq1;", "getInsuranceCriteriaInput", "Ljava/lang/String;", "getOriginalBookingId", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final List<FlightsSearchFilterValuesInput> filtersList;
    private final FlightsJourneySearchCriteria flightsJourneySearchCriteria;
    private final InsuranceCriteriaInput insuranceCriteriaInput;
    private final int legNumber;
    private final String originalBookingId;

    @NotNull
    private final i91 queryState;
    private final FlightsSearchComponentCriteriaInput searchComponentCriteria;

    @NotNull
    private final com.expedia.bookings.data.flights.FlightSearchParams searchParams;
    private final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
    private final FlightsSortOptionTypeInput sortType;

    public FlightSearchQueryParams(int i14, @NotNull com.expedia.bookings.data.flights.FlightSearchParams searchParams, @NotNull i91 queryState, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, FlightsJourneySearchCriteria flightsJourneySearchCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightsSortOptionTypeInput dc1Var, @NotNull List<FlightsSearchFilterValuesInput> filtersList, InsuranceCriteriaInput insuranceCriteriaInput, String str) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(filtersList, "filtersList");
        this.legNumber = i14;
        this.searchParams = searchParams;
        this.queryState = queryState;
        this.searchComponentCriteria = flightsSearchComponentCriteriaInput;
        this.flightsJourneySearchCriteria = flightsJourneySearchCriteria;
        this.shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        this.sortType = dc1Var;
        this.filtersList = filtersList;
        this.insuranceCriteriaInput = insuranceCriteriaInput;
        this.originalBookingId = str;
    }

    public static /* synthetic */ FlightSearchQueryParams copy$default(FlightSearchQueryParams flightSearchQueryParams, int i14, com.expedia.bookings.data.flights.FlightSearchParams flightSearchParams, i91 i91Var, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, FlightsJourneySearchCriteria flightsJourneySearchCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightsSortOptionTypeInput dc1Var, List list, InsuranceCriteriaInput insuranceCriteriaInput, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = flightSearchQueryParams.legNumber;
        }
        if ((i15 & 2) != 0) {
            flightSearchParams = flightSearchQueryParams.searchParams;
        }
        if ((i15 & 4) != 0) {
            i91Var = flightSearchQueryParams.queryState;
        }
        if ((i15 & 8) != 0) {
            flightsSearchComponentCriteriaInput = flightSearchQueryParams.searchComponentCriteria;
        }
        if ((i15 & 16) != 0) {
            flightsJourneySearchCriteria = flightSearchQueryParams.flightsJourneySearchCriteria;
        }
        if ((i15 & 32) != 0) {
            shoppingSearchCriteriaInput = flightSearchQueryParams.shoppingSearchCriteriaInput;
        }
        if ((i15 & 64) != 0) {
            dc1Var = flightSearchQueryParams.sortType;
        }
        if ((i15 & 128) != 0) {
            list = flightSearchQueryParams.filtersList;
        }
        if ((i15 & 256) != 0) {
            insuranceCriteriaInput = flightSearchQueryParams.insuranceCriteriaInput;
        }
        if ((i15 & 512) != 0) {
            str = flightSearchQueryParams.originalBookingId;
        }
        InsuranceCriteriaInput insuranceCriteriaInput2 = insuranceCriteriaInput;
        String str2 = str;
        FlightsSortOptionTypeInput dc1Var2 = dc1Var;
        List list2 = list;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria2 = flightsJourneySearchCriteria;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = shoppingSearchCriteriaInput;
        return flightSearchQueryParams.copy(i14, flightSearchParams, i91Var, flightsSearchComponentCriteriaInput, flightsJourneySearchCriteria2, shoppingSearchCriteriaInput2, dc1Var2, list2, insuranceCriteriaInput2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLegNumber() {
        return this.legNumber;
    }

    /* renamed from: component10, reason: from getter */
    public final String getOriginalBookingId() {
        return this.originalBookingId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final com.expedia.bookings.data.flights.FlightSearchParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final i91 getQueryState() {
        return this.queryState;
    }

    /* renamed from: component4, reason: from getter */
    public final FlightsSearchComponentCriteriaInput getSearchComponentCriteria() {
        return this.searchComponentCriteria;
    }

    /* renamed from: component5, reason: from getter */
    public final FlightsJourneySearchCriteria getFlightsJourneySearchCriteria() {
        return this.flightsJourneySearchCriteria;
    }

    /* renamed from: component6, reason: from getter */
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    /* renamed from: component7, reason: from getter */
    public final FlightsSortOptionTypeInput getSortType() {
        return this.sortType;
    }

    @NotNull
    public final List<FlightsSearchFilterValuesInput> component8() {
        return this.filtersList;
    }

    /* renamed from: component9, reason: from getter */
    public final InsuranceCriteriaInput getInsuranceCriteriaInput() {
        return this.insuranceCriteriaInput;
    }

    @NotNull
    public final FlightSearchQueryParams copy(int legNumber, @NotNull com.expedia.bookings.data.flights.FlightSearchParams searchParams, @NotNull i91 queryState, FlightsSearchComponentCriteriaInput searchComponentCriteria, FlightsJourneySearchCriteria flightsJourneySearchCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightsSortOptionTypeInput sortType, @NotNull List<FlightsSearchFilterValuesInput> filtersList, InsuranceCriteriaInput insuranceCriteriaInput, String originalBookingId) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(filtersList, "filtersList");
        return new FlightSearchQueryParams(legNumber, searchParams, queryState, searchComponentCriteria, flightsJourneySearchCriteria, shoppingSearchCriteriaInput, sortType, filtersList, insuranceCriteriaInput, originalBookingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchQueryParams)) {
            return false;
        }
        FlightSearchQueryParams flightSearchQueryParams = (FlightSearchQueryParams) other;
        return this.legNumber == flightSearchQueryParams.legNumber && Intrinsics.m123810e(this.searchParams, flightSearchQueryParams.searchParams) && this.queryState == flightSearchQueryParams.queryState && Intrinsics.m123810e(this.searchComponentCriteria, flightSearchQueryParams.searchComponentCriteria) && Intrinsics.m123810e(this.flightsJourneySearchCriteria, flightSearchQueryParams.flightsJourneySearchCriteria) && Intrinsics.m123810e(this.shoppingSearchCriteriaInput, flightSearchQueryParams.shoppingSearchCriteriaInput) && Intrinsics.m123810e(this.sortType, flightSearchQueryParams.sortType) && Intrinsics.m123810e(this.filtersList, flightSearchQueryParams.filtersList) && Intrinsics.m123810e(this.insuranceCriteriaInput, flightSearchQueryParams.insuranceCriteriaInput) && Intrinsics.m123810e(this.originalBookingId, flightSearchQueryParams.originalBookingId);
    }

    @NotNull
    public final List<FlightsSearchFilterValuesInput> getFiltersList() {
        return this.filtersList;
    }

    public final FlightsJourneySearchCriteria getFlightsJourneySearchCriteria() {
        return this.flightsJourneySearchCriteria;
    }

    public final InsuranceCriteriaInput getInsuranceCriteriaInput() {
        return this.insuranceCriteriaInput;
    }

    public final int getLegNumber() {
        return this.legNumber;
    }

    public final String getOriginalBookingId() {
        return this.originalBookingId;
    }

    @NotNull
    public final i91 getQueryState() {
        return this.queryState;
    }

    public final FlightsSearchComponentCriteriaInput getSearchComponentCriteria() {
        return this.searchComponentCriteria;
    }

    @NotNull
    public final com.expedia.bookings.data.flights.FlightSearchParams getSearchParams() {
        return this.searchParams;
    }

    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        return this.shoppingSearchCriteriaInput;
    }

    public final FlightsSortOptionTypeInput getSortType() {
        return this.sortType;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.legNumber) * 31) + this.searchParams.hashCode()) * 31) + this.queryState.hashCode()) * 31;
        FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput = this.searchComponentCriteria;
        int iHashCode2 = (iHashCode + (flightsSearchComponentCriteriaInput == null ? 0 : flightsSearchComponentCriteriaInput.hashCode())) * 31;
        FlightsJourneySearchCriteria flightsJourneySearchCriteria = this.flightsJourneySearchCriteria;
        int iHashCode3 = (iHashCode2 + (flightsJourneySearchCriteria == null ? 0 : flightsJourneySearchCriteria.hashCode())) * 31;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.shoppingSearchCriteriaInput;
        int iHashCode4 = (iHashCode3 + (shoppingSearchCriteriaInput == null ? 0 : shoppingSearchCriteriaInput.hashCode())) * 31;
        FlightsSortOptionTypeInput dc1Var = this.sortType;
        int iHashCode5 = (((iHashCode4 + (dc1Var == null ? 0 : dc1Var.hashCode())) * 31) + this.filtersList.hashCode()) * 31;
        InsuranceCriteriaInput insuranceCriteriaInput = this.insuranceCriteriaInput;
        int iHashCode6 = (iHashCode5 + (insuranceCriteriaInput == null ? 0 : insuranceCriteriaInput.hashCode())) * 31;
        String str = this.originalBookingId;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightSearchQueryParams(legNumber=" + this.legNumber + ", searchParams=" + this.searchParams + ", queryState=" + this.queryState + ", searchComponentCriteria=" + this.searchComponentCriteria + ", flightsJourneySearchCriteria=" + this.flightsJourneySearchCriteria + ", shoppingSearchCriteriaInput=" + this.shoppingSearchCriteriaInput + ", sortType=" + this.sortType + ", filtersList=" + this.filtersList + ", insuranceCriteriaInput=" + this.insuranceCriteriaInput + ", originalBookingId=" + this.originalBookingId + ")";
    }

    public /* synthetic */ FlightSearchQueryParams(int i14, com.expedia.bookings.data.flights.FlightSearchParams flightSearchParams, i91 i91Var, FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput, FlightsJourneySearchCriteria flightsJourneySearchCriteria, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightsSortOptionTypeInput dc1Var, List list, InsuranceCriteriaInput insuranceCriteriaInput, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, flightSearchParams, i91Var, (i15 & 8) != 0 ? null : flightsSearchComponentCriteriaInput, (i15 & 16) != 0 ? null : flightsJourneySearchCriteria, (i15 & 32) != 0 ? null : shoppingSearchCriteriaInput, (i15 & 64) != 0 ? null : dc1Var, (i15 & 128) != 0 ? C41063f.m123527n() : list, (i15 & 256) != 0 ? null : insuranceCriteriaInput, (i15 & 512) != 0 ? null : str);
    }
}
