package com.expedia.flights.data;

import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDevicePermissionsInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsSortOptionTypeInput;
import md0.FlightsTravelerDetailsInput;
import md0.InsuranceCriteriaInput;
import md0.PaginationInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.i91;
import md0.n61;
import md0.q91;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchQueryParams.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u0004\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u0004\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0004\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0004\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0004\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0004\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0004\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0004\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0004\u0012\u0006\u0010)\u001a\u00020(\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u0004\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004HÆ\u0003¢\u0006\u0004\b0\u00101J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004HÆ\u0003¢\u0006\u0004\b4\u00101J\u001e\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u0004HÆ\u0003¢\u0006\u0004\b5\u00101J\u001e\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u0004HÆ\u0003¢\u0006\u0004\b6\u00101J\u0018\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004HÆ\u0003¢\u0006\u0004\b7\u00101J\u0018\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004HÆ\u0003¢\u0006\u0004\b8\u00101J\u0018\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0004HÆ\u0003¢\u0006\u0004\b9\u00101J\u0018\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004HÆ\u0003¢\u0006\u0004\b:\u00101J\u0018\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0004HÆ\u0003¢\u0006\u0004\b;\u00101J\u0018\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0004HÆ\u0003¢\u0006\u0004\b<\u00101J\u0018\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0004HÆ\u0003¢\u0006\u0004\b=\u00101J\u0018\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0004HÆ\u0003¢\u0006\u0004\b>\u00101J\u0018\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0004HÆ\u0003¢\u0006\u0004\b?\u00101J\u0018\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0004HÆ\u0003¢\u0006\u0004\b@\u00101J\u0018\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004HÆ\u0003¢\u0006\u0004\bA\u00101J\u0018\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0004HÆ\u0003¢\u0006\u0004\bB\u00101J\u0010\u0010C\u001a\u00020(HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020(0\u0004HÆ\u0003¢\u0006\u0004\bE\u00101J\u0010\u0010F\u001a\u00020(HÆ\u0003¢\u0006\u0004\bF\u0010DJú\u0002\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u00042\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00042\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00042\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00042\u0010\b\u0002\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00042\u0010\b\u0002\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00042\u0010\b\u0002\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00042\u0010\b\u0002\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00042\b\b\u0002\u0010)\u001a\u00020(2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00042\b\b\u0002\u0010+\u001a\u00020(HÆ\u0001¢\u0006\u0004\bG\u0010HJ\u0010\u0010J\u001a\u00020IHÖ\u0001¢\u0006\u0004\bJ\u0010KJ\u0010\u0010M\u001a\u00020LHÖ\u0001¢\u0006\u0004\bM\u0010NJ\u001a\u0010P\u001a\u00020(2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bP\u0010QR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010/R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010T\u001a\u0004\bU\u00101R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010V\u001a\u0004\bW\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010T\u001a\u0004\bX\u00101R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010T\u001a\u0004\bY\u00101R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010T\u001a\u0004\bZ\u00101R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010T\u001a\u0004\b[\u00101R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010T\u001a\u0004\b\\\u00101R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\b]\u00101R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010T\u001a\u0004\b^\u00101R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010T\u001a\u0004\b_\u00101R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010T\u001a\u0004\b`\u00101R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010T\u001a\u0004\ba\u00101R\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010T\u001a\u0004\bb\u00101R\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010T\u001a\u0004\bc\u00101R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00048\u0006¢\u0006\f\n\u0004\b#\u0010T\u001a\u0004\bd\u00101R\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010T\u001a\u0004\be\u00101R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00048\u0006¢\u0006\f\n\u0004\b'\u0010T\u001a\u0004\bf\u00101R\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010g\u001a\u0004\bh\u0010DR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b*\u0010T\u001a\u0004\bi\u00101R\u0017\u0010+\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b+\u0010g\u001a\u0004\bj\u0010D¨\u0006k"}, m122960d2 = {"Lcom/expedia/flights/data/FlightsSearchQueryParams;", "", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/m91;", "flightsSearchComponentCriteria", "", "Lmd0/j51;", "journeyCriteria", "Lmd0/dc1;", "sortOption", "Lmd0/r91;", "searchFiltersList", "Lmd0/qd1;", "travelerDetails", "Lmd0/o91;", "flightsSearchContext", "Lmd0/i91;", "queryState", "Lmd0/v91;", "searchPreferences", "Lmd0/ge3;", "shoppingSearchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/b41;", "faresSeparationType", "Lmd0/e31;", "flightsDevicePermissionsInput", "Lmd0/fm2;", "searchPagination", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/n61;", "flightsListingsViewType", "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "", "includeCarryOverFilter", "faresOnSearchResultsEnabled", "hideDetailsExpando", "<init>", "(Lmd0/u40;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZLma/w0;Z)V", "component1", "()Lmd0/u40;", "component2", "()Lma/w0;", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "()Z", "component20", "component21", "copy", "(Lmd0/u40;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZLma/w0;Z)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "getContext", "Lma/w0;", "getFlightsSearchComponentCriteria", "Ljava/util/List;", "getJourneyCriteria", "getSortOption", "getSearchFiltersList", "getTravelerDetails", "getFlightsSearchContext", "getQueryState", "getSearchPreferences", "getShoppingSearchCriteria", "getShoppingContext", "getFaresSeparationType", "getFlightsDevicePermissionsInput", "getSearchPagination", "getInsuranceCriteria", "getFlightsListingsViewType", "getSideSheetQueryContext", "getFlightsSearchExperienceType", "Z", "getIncludeCarryOverFilter", "getFaresOnSearchResultsEnabled", "getHideDetailsExpando", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightsSearchQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<Boolean> faresOnSearchResultsEnabled;

    @NotNull
    private final AbstractC46506w0<b41> faresSeparationType;

    @NotNull
    private final AbstractC46506w0<FlightsDevicePermissionsInput> flightsDevicePermissionsInput;

    @NotNull
    private final AbstractC46506w0<n61> flightsListingsViewType;

    @NotNull
    private final AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria;

    @NotNull
    private final AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext;

    @NotNull
    private final AbstractC46506w0<q91> flightsSearchExperienceType;
    private final boolean hideDetailsExpando;
    private final boolean includeCarryOverFilter;

    @NotNull
    private final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    @NotNull
    private final List<FlightsJourneyCriteriaInput> journeyCriteria;

    @NotNull
    private final AbstractC46506w0<i91> queryState;

    @NotNull
    private final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> searchFiltersList;

    @NotNull
    private final AbstractC46506w0<PaginationInput> searchPagination;

    @NotNull
    private final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    @NotNull
    private final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    @NotNull
    private final AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria;

    @NotNull
    private final AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext;

    @NotNull
    private final AbstractC46506w0<FlightsSortOptionTypeInput> sortOption;

    @NotNull
    private final AbstractC46506w0<List<FlightsTravelerDetailsInput>> travelerDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchQueryParams(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull AbstractC46506w0<FlightsSortOptionTypeInput> sortOption, @NotNull AbstractC46506w0<? extends List<FlightsSearchFilterValuesInput>> searchFiltersList, @NotNull AbstractC46506w0<? extends List<FlightsTravelerDetailsInput>> travelerDetails, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<FlightsDevicePermissionsInput> flightsDevicePermissionsInput, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, @NotNull AbstractC46506w0<? extends n61> flightsListingsViewType, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, boolean z14, @NotNull AbstractC46506w0<Boolean> faresOnSearchResultsEnabled, boolean z15) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsSearchComponentCriteria, "flightsSearchComponentCriteria");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(sortOption, "sortOption");
        Intrinsics.checkNotNullParameter(searchFiltersList, "searchFiltersList");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteria, "shoppingSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(flightsDevicePermissionsInput, "flightsDevicePermissionsInput");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        Intrinsics.checkNotNullParameter(flightsListingsViewType, "flightsListingsViewType");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        Intrinsics.checkNotNullParameter(faresOnSearchResultsEnabled, "faresOnSearchResultsEnabled");
        this.context = context;
        this.flightsSearchComponentCriteria = flightsSearchComponentCriteria;
        this.journeyCriteria = journeyCriteria;
        this.sortOption = sortOption;
        this.searchFiltersList = searchFiltersList;
        this.travelerDetails = travelerDetails;
        this.flightsSearchContext = flightsSearchContext;
        this.queryState = queryState;
        this.searchPreferences = searchPreferences;
        this.shoppingSearchCriteria = shoppingSearchCriteria;
        this.shoppingContext = shoppingContext;
        this.faresSeparationType = faresSeparationType;
        this.flightsDevicePermissionsInput = flightsDevicePermissionsInput;
        this.searchPagination = searchPagination;
        this.insuranceCriteria = insuranceCriteria;
        this.flightsListingsViewType = flightsListingsViewType;
        this.sideSheetQueryContext = sideSheetQueryContext;
        this.flightsSearchExperienceType = flightsSearchExperienceType;
        this.includeCarryOverFilter = z14;
        this.faresOnSearchResultsEnabled = faresOnSearchResultsEnabled;
        this.hideDetailsExpando = z15;
    }

    public static /* synthetic */ FlightsSearchQueryParams copy$default(FlightsSearchQueryParams flightsSearchQueryParams, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, List list, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, boolean z14, AbstractC46506w0 abstractC46506w017, boolean z15, int i14, Object obj) {
        boolean z16;
        AbstractC46506w0 abstractC46506w018;
        ContextInput contextInput2 = (i14 & 1) != 0 ? flightsSearchQueryParams.context : contextInput;
        AbstractC46506w0 abstractC46506w019 = (i14 & 2) != 0 ? flightsSearchQueryParams.flightsSearchComponentCriteria : abstractC46506w0;
        List list2 = (i14 & 4) != 0 ? flightsSearchQueryParams.journeyCriteria : list;
        AbstractC46506w0 abstractC46506w020 = (i14 & 8) != 0 ? flightsSearchQueryParams.sortOption : abstractC46506w02;
        AbstractC46506w0 abstractC46506w021 = (i14 & 16) != 0 ? flightsSearchQueryParams.searchFiltersList : abstractC46506w03;
        AbstractC46506w0 abstractC46506w022 = (i14 & 32) != 0 ? flightsSearchQueryParams.travelerDetails : abstractC46506w04;
        AbstractC46506w0 abstractC46506w023 = (i14 & 64) != 0 ? flightsSearchQueryParams.flightsSearchContext : abstractC46506w05;
        AbstractC46506w0 abstractC46506w024 = (i14 & 128) != 0 ? flightsSearchQueryParams.queryState : abstractC46506w06;
        AbstractC46506w0 abstractC46506w025 = (i14 & 256) != 0 ? flightsSearchQueryParams.searchPreferences : abstractC46506w07;
        AbstractC46506w0 abstractC46506w026 = (i14 & 512) != 0 ? flightsSearchQueryParams.shoppingSearchCriteria : abstractC46506w08;
        AbstractC46506w0 abstractC46506w027 = (i14 & 1024) != 0 ? flightsSearchQueryParams.shoppingContext : abstractC46506w09;
        AbstractC46506w0 abstractC46506w028 = (i14 & 2048) != 0 ? flightsSearchQueryParams.faresSeparationType : abstractC46506w010;
        AbstractC46506w0 abstractC46506w029 = (i14 & 4096) != 0 ? flightsSearchQueryParams.flightsDevicePermissionsInput : abstractC46506w011;
        AbstractC46506w0 abstractC46506w030 = (i14 & Segment.SIZE) != 0 ? flightsSearchQueryParams.searchPagination : abstractC46506w012;
        ContextInput contextInput3 = contextInput2;
        AbstractC46506w0 abstractC46506w031 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? flightsSearchQueryParams.insuranceCriteria : abstractC46506w013;
        AbstractC46506w0 abstractC46506w032 = (i14 & 32768) != 0 ? flightsSearchQueryParams.flightsListingsViewType : abstractC46506w014;
        AbstractC46506w0 abstractC46506w033 = (i14 & 65536) != 0 ? flightsSearchQueryParams.sideSheetQueryContext : abstractC46506w015;
        AbstractC46506w0 abstractC46506w034 = (i14 & 131072) != 0 ? flightsSearchQueryParams.flightsSearchExperienceType : abstractC46506w016;
        boolean z17 = (i14 & 262144) != 0 ? flightsSearchQueryParams.includeCarryOverFilter : z14;
        AbstractC46506w0 abstractC46506w035 = (i14 & 524288) != 0 ? flightsSearchQueryParams.faresOnSearchResultsEnabled : abstractC46506w017;
        if ((i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0) {
            abstractC46506w018 = abstractC46506w035;
            z16 = flightsSearchQueryParams.hideDetailsExpando;
        } else {
            z16 = z15;
            abstractC46506w018 = abstractC46506w035;
        }
        return flightsSearchQueryParams.copy(contextInput3, abstractC46506w019, list2, abstractC46506w020, abstractC46506w021, abstractC46506w022, abstractC46506w023, abstractC46506w024, abstractC46506w025, abstractC46506w026, abstractC46506w027, abstractC46506w028, abstractC46506w029, abstractC46506w030, abstractC46506w031, abstractC46506w032, abstractC46506w033, abstractC46506w034, z17, abstractC46506w018, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> component10() {
        return this.shoppingSearchCriteria;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> component11() {
        return this.shoppingContext;
    }

    @NotNull
    public final AbstractC46506w0<b41> component12() {
        return this.faresSeparationType;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDevicePermissionsInput> component13() {
        return this.flightsDevicePermissionsInput;
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> component14() {
        return this.searchPagination;
    }

    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> component15() {
        return this.insuranceCriteria;
    }

    @NotNull
    public final AbstractC46506w0<n61> component16() {
        return this.flightsListingsViewType;
    }

    @NotNull
    public final AbstractC46506w0<SideSheetQueryContextInput> component17() {
        return this.sideSheetQueryContext;
    }

    @NotNull
    public final AbstractC46506w0<q91> component18() {
        return this.flightsSearchExperienceType;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getIncludeCarryOverFilter() {
        return this.includeCarryOverFilter;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> component2() {
        return this.flightsSearchComponentCriteria;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> component20() {
        return this.faresOnSearchResultsEnabled;
    }

    /* renamed from: component21, reason: from getter */
    public final boolean getHideDetailsExpando() {
        return this.hideDetailsExpando;
    }

    @NotNull
    public final List<FlightsJourneyCriteriaInput> component3() {
        return this.journeyCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSortOptionTypeInput> component4() {
        return this.sortOption;
    }

    @NotNull
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> component5() {
        return this.searchFiltersList;
    }

    @NotNull
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> component6() {
        return this.travelerDetails;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchContextInput> component7() {
        return this.flightsSearchContext;
    }

    @NotNull
    public final AbstractC46506w0<i91> component8() {
        return this.queryState;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> component9() {
        return this.searchPreferences;
    }

    @NotNull
    public final FlightsSearchQueryParams copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightsSearchComponentCriteriaInput> flightsSearchComponentCriteria, @NotNull List<FlightsJourneyCriteriaInput> journeyCriteria, @NotNull AbstractC46506w0<FlightsSortOptionTypeInput> sortOption, @NotNull AbstractC46506w0<? extends List<FlightsSearchFilterValuesInput>> searchFiltersList, @NotNull AbstractC46506w0<? extends List<FlightsTravelerDetailsInput>> travelerDetails, @NotNull AbstractC46506w0<FlightsSearchContextInput> flightsSearchContext, @NotNull AbstractC46506w0<? extends i91> queryState, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> shoppingSearchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<FlightsDevicePermissionsInput> flightsDevicePermissionsInput, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, @NotNull AbstractC46506w0<? extends n61> flightsListingsViewType, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, boolean includeCarryOverFilter, @NotNull AbstractC46506w0<Boolean> faresOnSearchResultsEnabled, boolean hideDetailsExpando) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightsSearchComponentCriteria, "flightsSearchComponentCriteria");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(sortOption, "sortOption");
        Intrinsics.checkNotNullParameter(searchFiltersList, "searchFiltersList");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        Intrinsics.checkNotNullParameter(flightsSearchContext, "flightsSearchContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(shoppingSearchCriteria, "shoppingSearchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(faresSeparationType, "faresSeparationType");
        Intrinsics.checkNotNullParameter(flightsDevicePermissionsInput, "flightsDevicePermissionsInput");
        Intrinsics.checkNotNullParameter(searchPagination, "searchPagination");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        Intrinsics.checkNotNullParameter(flightsListingsViewType, "flightsListingsViewType");
        Intrinsics.checkNotNullParameter(sideSheetQueryContext, "sideSheetQueryContext");
        Intrinsics.checkNotNullParameter(flightsSearchExperienceType, "flightsSearchExperienceType");
        Intrinsics.checkNotNullParameter(faresOnSearchResultsEnabled, "faresOnSearchResultsEnabled");
        return new FlightsSearchQueryParams(context, flightsSearchComponentCriteria, journeyCriteria, sortOption, searchFiltersList, travelerDetails, flightsSearchContext, queryState, searchPreferences, shoppingSearchCriteria, shoppingContext, faresSeparationType, flightsDevicePermissionsInput, searchPagination, insuranceCriteria, flightsListingsViewType, sideSheetQueryContext, flightsSearchExperienceType, includeCarryOverFilter, faresOnSearchResultsEnabled, hideDetailsExpando);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchQueryParams)) {
            return false;
        }
        FlightsSearchQueryParams flightsSearchQueryParams = (FlightsSearchQueryParams) other;
        return Intrinsics.m123810e(this.context, flightsSearchQueryParams.context) && Intrinsics.m123810e(this.flightsSearchComponentCriteria, flightsSearchQueryParams.flightsSearchComponentCriteria) && Intrinsics.m123810e(this.journeyCriteria, flightsSearchQueryParams.journeyCriteria) && Intrinsics.m123810e(this.sortOption, flightsSearchQueryParams.sortOption) && Intrinsics.m123810e(this.searchFiltersList, flightsSearchQueryParams.searchFiltersList) && Intrinsics.m123810e(this.travelerDetails, flightsSearchQueryParams.travelerDetails) && Intrinsics.m123810e(this.flightsSearchContext, flightsSearchQueryParams.flightsSearchContext) && Intrinsics.m123810e(this.queryState, flightsSearchQueryParams.queryState) && Intrinsics.m123810e(this.searchPreferences, flightsSearchQueryParams.searchPreferences) && Intrinsics.m123810e(this.shoppingSearchCriteria, flightsSearchQueryParams.shoppingSearchCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsSearchQueryParams.shoppingContext) && Intrinsics.m123810e(this.faresSeparationType, flightsSearchQueryParams.faresSeparationType) && Intrinsics.m123810e(this.flightsDevicePermissionsInput, flightsSearchQueryParams.flightsDevicePermissionsInput) && Intrinsics.m123810e(this.searchPagination, flightsSearchQueryParams.searchPagination) && Intrinsics.m123810e(this.insuranceCriteria, flightsSearchQueryParams.insuranceCriteria) && Intrinsics.m123810e(this.flightsListingsViewType, flightsSearchQueryParams.flightsListingsViewType) && Intrinsics.m123810e(this.sideSheetQueryContext, flightsSearchQueryParams.sideSheetQueryContext) && Intrinsics.m123810e(this.flightsSearchExperienceType, flightsSearchQueryParams.flightsSearchExperienceType) && this.includeCarryOverFilter == flightsSearchQueryParams.includeCarryOverFilter && Intrinsics.m123810e(this.faresOnSearchResultsEnabled, flightsSearchQueryParams.faresOnSearchResultsEnabled) && this.hideDetailsExpando == flightsSearchQueryParams.hideDetailsExpando;
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<Boolean> getFaresOnSearchResultsEnabled() {
        return this.faresOnSearchResultsEnabled;
    }

    @NotNull
    public final AbstractC46506w0<b41> getFaresSeparationType() {
        return this.faresSeparationType;
    }

    @NotNull
    public final AbstractC46506w0<FlightsDevicePermissionsInput> getFlightsDevicePermissionsInput() {
        return this.flightsDevicePermissionsInput;
    }

    @NotNull
    public final AbstractC46506w0<n61> getFlightsListingsViewType() {
        return this.flightsListingsViewType;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchComponentCriteriaInput> getFlightsSearchComponentCriteria() {
        return this.flightsSearchComponentCriteria;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchContextInput> getFlightsSearchContext() {
        return this.flightsSearchContext;
    }

    @NotNull
    public final AbstractC46506w0<q91> getFlightsSearchExperienceType() {
        return this.flightsSearchExperienceType;
    }

    public final boolean getHideDetailsExpando() {
        return this.hideDetailsExpando;
    }

    public final boolean getIncludeCarryOverFilter() {
        return this.includeCarryOverFilter;
    }

    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> getInsuranceCriteria() {
        return this.insuranceCriteria;
    }

    @NotNull
    public final List<FlightsJourneyCriteriaInput> getJourneyCriteria() {
        return this.journeyCriteria;
    }

    @NotNull
    public final AbstractC46506w0<i91> getQueryState() {
        return this.queryState;
    }

    @NotNull
    public final AbstractC46506w0<List<FlightsSearchFilterValuesInput>> getSearchFiltersList() {
        return this.searchFiltersList;
    }

    @NotNull
    public final AbstractC46506w0<PaginationInput> getSearchPagination() {
        return this.searchPagination;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> getShoppingContext() {
        return this.shoppingContext;
    }

    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> getShoppingSearchCriteria() {
        return this.shoppingSearchCriteria;
    }

    @NotNull
    public final AbstractC46506w0<SideSheetQueryContextInput> getSideSheetQueryContext() {
        return this.sideSheetQueryContext;
    }

    @NotNull
    public final AbstractC46506w0<FlightsSortOptionTypeInput> getSortOption() {
        return this.sortOption;
    }

    @NotNull
    public final AbstractC46506w0<List<FlightsTravelerDetailsInput>> getTravelerDetails() {
        return this.travelerDetails;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((this.context.hashCode() * 31) + this.flightsSearchComponentCriteria.hashCode()) * 31) + this.journeyCriteria.hashCode()) * 31) + this.sortOption.hashCode()) * 31) + this.searchFiltersList.hashCode()) * 31) + this.travelerDetails.hashCode()) * 31) + this.flightsSearchContext.hashCode()) * 31) + this.queryState.hashCode()) * 31) + this.searchPreferences.hashCode()) * 31) + this.shoppingSearchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.faresSeparationType.hashCode()) * 31) + this.flightsDevicePermissionsInput.hashCode()) * 31) + this.searchPagination.hashCode()) * 31) + this.insuranceCriteria.hashCode()) * 31) + this.flightsListingsViewType.hashCode()) * 31) + this.sideSheetQueryContext.hashCode()) * 31) + this.flightsSearchExperienceType.hashCode()) * 31) + Boolean.hashCode(this.includeCarryOverFilter)) * 31) + this.faresOnSearchResultsEnabled.hashCode()) * 31) + Boolean.hashCode(this.hideDetailsExpando);
    }

    @NotNull
    public String toString() {
        return "FlightsSearchQueryParams(context=" + this.context + ", flightsSearchComponentCriteria=" + this.flightsSearchComponentCriteria + ", journeyCriteria=" + this.journeyCriteria + ", sortOption=" + this.sortOption + ", searchFiltersList=" + this.searchFiltersList + ", travelerDetails=" + this.travelerDetails + ", flightsSearchContext=" + this.flightsSearchContext + ", queryState=" + this.queryState + ", searchPreferences=" + this.searchPreferences + ", shoppingSearchCriteria=" + this.shoppingSearchCriteria + ", shoppingContext=" + this.shoppingContext + ", faresSeparationType=" + this.faresSeparationType + ", flightsDevicePermissionsInput=" + this.flightsDevicePermissionsInput + ", searchPagination=" + this.searchPagination + ", insuranceCriteria=" + this.insuranceCriteria + ", flightsListingsViewType=" + this.flightsListingsViewType + ", sideSheetQueryContext=" + this.sideSheetQueryContext + ", flightsSearchExperienceType=" + this.flightsSearchExperienceType + ", includeCarryOverFilter=" + this.includeCarryOverFilter + ", faresOnSearchResultsEnabled=" + this.faresOnSearchResultsEnabled + ", hideDetailsExpando=" + this.hideDetailsExpando + ")";
    }

    public /* synthetic */ FlightsSearchQueryParams(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, List list, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, boolean z14, AbstractC46506w0 abstractC46506w017, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, list, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (32768 & i14) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014, (65536 & i14) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w015, (131072 & i14) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w016, z14, (i14 & 524288) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w017, z15);
    }
}
