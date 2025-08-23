package com.expedia.flights.network.search;

import aw3.InterfaceC5604i;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.data.FlightsSearchQueryParamsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fw3.C28469j;
import fw3.C28472m;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import md0.PaginationInput;
import md0.b41;
import md0.i91;
import md0.n61;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p573rf.AndroidPriceAlertsOptInMutation;
import p749xq.PackagesNearbyAirportsQuery;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import ro.AndroidFlightsSearchResultsLoadingQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88525o;

/* compiled from: FlightSearchNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u00016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d0\u001c2\u0006\u0010\u0017\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001d0\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b)\u0010*J-\u00101\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0000¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lla/c;Lws3/y;Lws3/y;)V", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "queryParams", "Lws3/x;", "Lma/e;", "Lro/c$f;", "observer", "", "pageHeaderValue", "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "logMetadata", "Lxs3/c;", ClickstreamConstants.SEARCH_CATEGORY, "(Lcom/expedia/flights/data/FlightsSearchQueryParams;Lws3/x;Ljava/lang/String;Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;)Lxs3/c;", "Lro/d;", "query", "Lro/d$b;", "loadingSearch", "(Lro/d;Lws3/x;Ljava/lang/String;)Lxs3/c;", "Lxq/a;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lxq/a$c;", "packagesNearbyAirportsSearch", "(Lxq/a;)Lws3/q;", "Lrf/d;", "mutation", "pageHeaders", "Lrf/d$b;", "priceAlertsUpdate", "(Lrf/d;Ljava/lang/String;)Lws3/q;", "", "Lna/f;", "getRequestHeadersForSearch", "(Ljava/lang/String;Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;)Ljava/util/List;", "", "shouldLogNetworkCall", "", "sliceIndex", "getLogMetadataFromQuery$flights_release", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;ZLjava/lang/Integer;)Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "getLogMetadataFromQuery", "Lla/c;", "Lws3/y;", "loadingSubscription", "Lxs3/c;", "LogMetadata", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;
    private InterfaceC83962c loadingSubscription;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    /* compiled from: FlightSearchNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jb\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0019¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "", "", "queryName", "queryState", "flightsListingsViewType", "flightsFaresSeparationType", "Lmd0/fm2;", "pagination", "", "sliceIndex", "", "shouldLogNetworkCall", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/fm2;Ljava/lang/Integer;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lmd0/fm2;", "component6", "()Ljava/lang/Integer;", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/fm2;Ljava/lang/Integer;Z)Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getQueryName", "getQueryState", "getFlightsListingsViewType", "getFlightsFaresSeparationType", "Lmd0/fm2;", "getPagination", "Ljava/lang/Integer;", "getSliceIndex", "Z", "getShouldLogNetworkCall", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LogMetadata {
        public static final int $stable = 8;
        private final String flightsFaresSeparationType;
        private final String flightsListingsViewType;
        private final PaginationInput pagination;
        private final String queryName;
        private final String queryState;
        private final boolean shouldLogNetworkCall;
        private final Integer sliceIndex;

        public LogMetadata() {
            this(null, null, null, null, null, null, false, 127, null);
        }

        public static /* synthetic */ LogMetadata copy$default(LogMetadata logMetadata, String str, String str2, String str3, String str4, PaginationInput paginationInput, Integer num, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = logMetadata.queryName;
            }
            if ((i14 & 2) != 0) {
                str2 = logMetadata.queryState;
            }
            if ((i14 & 4) != 0) {
                str3 = logMetadata.flightsListingsViewType;
            }
            if ((i14 & 8) != 0) {
                str4 = logMetadata.flightsFaresSeparationType;
            }
            if ((i14 & 16) != 0) {
                paginationInput = logMetadata.pagination;
            }
            if ((i14 & 32) != 0) {
                num = logMetadata.sliceIndex;
            }
            if ((i14 & 64) != 0) {
                z14 = logMetadata.shouldLogNetworkCall;
            }
            Integer num2 = num;
            boolean z15 = z14;
            PaginationInput paginationInput2 = paginationInput;
            String str5 = str3;
            return logMetadata.copy(str, str2, str5, str4, paginationInput2, num2, z15);
        }

        /* renamed from: component1, reason: from getter */
        public final String getQueryName() {
            return this.queryName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getQueryState() {
            return this.queryState;
        }

        /* renamed from: component3, reason: from getter */
        public final String getFlightsListingsViewType() {
            return this.flightsListingsViewType;
        }

        /* renamed from: component4, reason: from getter */
        public final String getFlightsFaresSeparationType() {
            return this.flightsFaresSeparationType;
        }

        /* renamed from: component5, reason: from getter */
        public final PaginationInput getPagination() {
            return this.pagination;
        }

        /* renamed from: component6, reason: from getter */
        public final Integer getSliceIndex() {
            return this.sliceIndex;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getShouldLogNetworkCall() {
            return this.shouldLogNetworkCall;
        }

        @NotNull
        public final LogMetadata copy(String queryName, String queryState, String flightsListingsViewType, String flightsFaresSeparationType, PaginationInput pagination, Integer sliceIndex, boolean shouldLogNetworkCall) {
            return new LogMetadata(queryName, queryState, flightsListingsViewType, flightsFaresSeparationType, pagination, sliceIndex, shouldLogNetworkCall);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogMetadata)) {
                return false;
            }
            LogMetadata logMetadata = (LogMetadata) other;
            return Intrinsics.m123810e(this.queryName, logMetadata.queryName) && Intrinsics.m123810e(this.queryState, logMetadata.queryState) && Intrinsics.m123810e(this.flightsListingsViewType, logMetadata.flightsListingsViewType) && Intrinsics.m123810e(this.flightsFaresSeparationType, logMetadata.flightsFaresSeparationType) && Intrinsics.m123810e(this.pagination, logMetadata.pagination) && Intrinsics.m123810e(this.sliceIndex, logMetadata.sliceIndex) && this.shouldLogNetworkCall == logMetadata.shouldLogNetworkCall;
        }

        public final String getFlightsFaresSeparationType() {
            return this.flightsFaresSeparationType;
        }

        public final String getFlightsListingsViewType() {
            return this.flightsListingsViewType;
        }

        public final PaginationInput getPagination() {
            return this.pagination;
        }

        public final String getQueryName() {
            return this.queryName;
        }

        public final String getQueryState() {
            return this.queryState;
        }

        public final boolean getShouldLogNetworkCall() {
            return this.shouldLogNetworkCall;
        }

        public final Integer getSliceIndex() {
            return this.sliceIndex;
        }

        public int hashCode() {
            String str = this.queryName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.queryState;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.flightsListingsViewType;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.flightsFaresSeparationType;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            PaginationInput paginationInput = this.pagination;
            int iHashCode5 = (iHashCode4 + (paginationInput == null ? 0 : paginationInput.hashCode())) * 31;
            Integer num = this.sliceIndex;
            return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldLogNetworkCall);
        }

        @NotNull
        public String toString() {
            return "LogMetadata(queryName=" + this.queryName + ", queryState=" + this.queryState + ", flightsListingsViewType=" + this.flightsListingsViewType + ", flightsFaresSeparationType=" + this.flightsFaresSeparationType + ", pagination=" + this.pagination + ", sliceIndex=" + this.sliceIndex + ", shouldLogNetworkCall=" + this.shouldLogNetworkCall + ")";
        }

        public LogMetadata(String str, String str2, String str3, String str4, PaginationInput paginationInput, Integer num, boolean z14) {
            this.queryName = str;
            this.queryState = str2;
            this.flightsListingsViewType = str3;
            this.flightsFaresSeparationType = str4;
            this.pagination = paginationInput;
            this.sliceIndex = num;
            this.shouldLogNetworkCall = z14;
        }

        public /* synthetic */ LogMetadata(String str, String str2, String str3, String str4, PaginationInput paginationInput, Integer num, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : paginationInput, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? true : z14);
        }
    }

    public FlightSearchNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    public static /* synthetic */ LogMetadata getLogMetadataFromQuery$flights_release$default(FlightSearchNetworkDataSource flightSearchNetworkDataSource, FlightsSearchQueryParams flightsSearchQueryParams, boolean z14, Integer num, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            num = null;
        }
        return flightSearchNetworkDataSource.getLogMetadataFromQuery$flights_release(flightsSearchQueryParams, z14, num);
    }

    public static /* synthetic */ List getRequestHeadersForSearch$default(FlightSearchNetworkDataSource flightSearchNetworkDataSource, String str, LogMetadata logMetadata, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            logMetadata = null;
        }
        return flightSearchNetworkDataSource.getRequestHeadersForSearch(str, logMetadata);
    }

    @NotNull
    public final LogMetadata getLogMetadataFromQuery$flights_release(@NotNull FlightsSearchQueryParams queryParams, boolean shouldLogNetworkCall, Integer sliceIndex) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        AndroidFlightsResultsFlightsSearchQuery androidFlightsResultsFlightsSearchQuery = FlightsSearchQueryParamsKt.toAndroidFlightsResultsFlightsSearchQuery(queryParams);
        String strName = androidFlightsResultsFlightsSearchQuery.name();
        i91 i91VarM146515a = androidFlightsResultsFlightsSearchQuery.m206150l().m146515a();
        String rawValue = i91VarM146515a != null ? i91VarM146515a.getRawValue() : null;
        n61 n61VarM146515a = androidFlightsResultsFlightsSearchQuery.m206143e().m146515a();
        String rawValue2 = n61VarM146515a != null ? n61VarM146515a.getRawValue() : null;
        b41 b41VarM146515a = androidFlightsResultsFlightsSearchQuery.m206141c().m146515a();
        return new LogMetadata(strName, rawValue, rawValue2, b41VarM146515a != null ? b41VarM146515a.getRawValue() : null, androidFlightsResultsFlightsSearchQuery.m206152n().m146515a(), sliceIndex, shouldLogNetworkCall);
    }

    @NotNull
    public final List<HttpHeader> getRequestHeadersForSearch(@NotNull String pageHeaderValue, LogMetadata logMetadata) throws JSONException {
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        List<HttpHeader> listM123533t = C41063f.m123533t(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"), new HttpHeader("x-page-id", pageHeaderValue));
        if (logMetadata != null && logMetadata.getShouldLogNetworkCall()) {
            String strG0 = StringsKt.m130283G0(pageHeaderValue, FlightsConstants.FLIGHTS_SEARCH_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestQueryName", logMetadata.getQueryName());
            jSONObject.put("requestQueryState", logMetadata.getQueryState());
            jSONObject.put("pageName", strG0);
            jSONObject.put("flightsListingsViewType", logMetadata.getFlightsListingsViewType());
            PaginationInput pagination = logMetadata.getPagination();
            if (pagination != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("startingIndex", pagination.m150057b().m146515a());
                jSONObject2.put("size", pagination.m150056a().m146515a());
                jSONObject2.put("flightsFaresSeparationType", logMetadata.getFlightsFaresSeparationType());
                jSONObject2.put(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, logMetadata.getSliceIndex());
                Unit unit = Unit.f159932a;
                jSONObject.put("pagination", jSONObject2);
            }
            Unit unit2 = Unit.f159932a;
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            listM123533t.add(new HttpHeader("X-EXTRAS", string));
        }
        return listM123533t;
    }

    @NotNull
    public final InterfaceC83962c loadingSearch(@NotNull AndroidFlightsSearchResultsLoadingQuery query, @NotNull InterfaceC80856x<C46469e<AndroidFlightsSearchResultsLoadingQuery.Data>> observer, @NotNull String pageHeaderValue) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        InterfaceC83962c interfaceC83962c = this.loadingSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        String strName = query.name();
        i91 i91VarM146515a = query.m206249h().m146515a();
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(query).m136640i(getRequestHeadersForSearch(pageHeaderValue, new LogMetadata(strName, i91VarM146515a != null ? i91VarM146515a.getRawValue() : null, null, null, null, null, true, 60, null))), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.loadingSubscription = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }

    @NotNull
    public final AbstractC80849q<EGResult<PackagesNearbyAirportsQuery.Data>> packagesNearbyAirportsSearch(@NotNull PackagesNearbyAirportsQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(query), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<EGResult<PackagesNearbyAirportsQuery.Data>> abstractC80849qOnErrorReturn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.flights.network.search.FlightSearchNetworkDataSource.packagesNearbyAirportsSearch.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<PackagesNearbyAirportsQuery.Data> apply(C46469e<PackagesNearbyAirportsQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                D d14 = response.data;
                if (d14 != 0) {
                    return new EGResult.Success(d14);
                }
                Throwable th4 = response.exception;
                if (th4 == null) {
                    th4 = new Throwable("No data received");
                }
                return new EGResult.Error(null, th4);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.flights.network.search.FlightSearchNetworkDataSource.packagesNearbyAirportsSearch.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<PackagesNearbyAirportsQuery.Data> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new EGResult.Error(null, it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @NotNull
    public final AbstractC80849q<EGResult<AndroidPriceAlertsOptInMutation.Data>> priceAlertsUpdate(@NotNull AndroidPriceAlertsOptInMutation mutation, @NotNull String pageHeaders) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(pageHeaders, "pageHeaders");
        InterfaceC5604i interfaceC5604iM136642k = this.apolloClient.m136656v(mutation).m136640i(C41063f.m123530q(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"), new HttpHeader("x-page-id", pageHeaders))).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q<EGResult<AndroidPriceAlertsOptInMutation.Data>> abstractC80849qOnErrorReturn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.flights.network.search.FlightSearchNetworkDataSource.priceAlertsUpdate.1
            @Override // zs3.InterfaceC88525o
            public final EGResult<AndroidPriceAlertsOptInMutation.Data> apply(C46469e<AndroidPriceAlertsOptInMutation.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                D d14 = response.data;
                if (d14 != 0) {
                    return new EGResult.Success(d14);
                }
                Throwable th4 = response.exception;
                if (th4 == null) {
                    th4 = new Throwable("No data received");
                }
                return new EGResult.Error(null, th4);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.flights.network.search.FlightSearchNetworkDataSource.priceAlertsUpdate.2
            @Override // zs3.InterfaceC88525o
            public final EGResult<AndroidPriceAlertsOptInMutation.Data> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new EGResult.Error(null, it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }

    @NotNull
    public final InterfaceC83962c search(@NotNull FlightsSearchQueryParams queryParams, @NotNull InterfaceC80856x<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>> observer, @NotNull String pageHeaderValue, LogMetadata logMetadata) throws JSONException {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(FlightsSearchQueryParamsKt.toAndroidFlightsResultsFlightsSearchQuery(queryParams)).m136640i(getRequestHeadersForSearch(pageHeaderValue, logMetadata)), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }
}
