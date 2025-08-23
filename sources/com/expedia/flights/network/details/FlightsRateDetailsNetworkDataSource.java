package com.expedia.flights.network.details;

import aw3.InterfaceC5604i;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.i91;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadedQuery;
import p573rf.AndroidFlightsRateDetailFlightsDetailLoadingQuery;
import sa.C68114o;
import sa.EnumC68109j;
import ut3.C76443a;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightsRateDetailsNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00182\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00120\u0011¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006\""}, m122960d2 = {"Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource;", "", "Lla/c;", "apolloClient", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lla/c;Lws3/y;Lws3/y;)V", "Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource$LogMetadata;", "logMetadata", "", "Lna/f;", "getHeadersForRateDetails", "(Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource$LogMetadata;)Ljava/util/List;", "Lrf/b;", "query", "Lws3/x;", "Lma/e;", "Lrf/b$b;", "observer", "Lxs3/c;", "flightsRateDetailsLoaded", "(Lrf/b;Lws3/x;)Lxs3/c;", "Lrf/c;", "Lrf/c$b;", "flightsRateDetailsLoading", "(Lrf/c;Lws3/x;)Lxs3/c;", "Lla/c;", "Lws3/y;", "flightRateDetailsSubscriptionLoaded", "Lxs3/c;", "flightRateDetailsSubscriptionLoading", "LogMetadata", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsNetworkDataSource {
    public static final int $stable = 8;

    @NotNull
    private final C43325c apolloClient;
    private InterfaceC83962c flightRateDetailsSubscriptionLoaded;
    private InterfaceC83962c flightRateDetailsSubscriptionLoading;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    /* compiled from: FlightsRateDetailsNetworkDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/network/details/FlightsRateDetailsNetworkDataSource$LogMetadata;", "", "queryName", "", "queryState", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getQueryName", "()Ljava/lang/String;", "getQueryState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LogMetadata {
        private final String queryName;
        private final String queryState;

        /* JADX WARN: Multi-variable type inference failed */
        public LogMetadata() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ LogMetadata copy$default(LogMetadata logMetadata, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = logMetadata.queryName;
            }
            if ((i14 & 2) != 0) {
                str2 = logMetadata.queryState;
            }
            return logMetadata.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getQueryName() {
            return this.queryName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getQueryState() {
            return this.queryState;
        }

        @NotNull
        public final LogMetadata copy(String queryName, String queryState) {
            return new LogMetadata(queryName, queryState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogMetadata)) {
                return false;
            }
            LogMetadata logMetadata = (LogMetadata) other;
            return Intrinsics.m123810e(this.queryName, logMetadata.queryName) && Intrinsics.m123810e(this.queryState, logMetadata.queryState);
        }

        public final String getQueryName() {
            return this.queryName;
        }

        public final String getQueryState() {
            return this.queryState;
        }

        public int hashCode() {
            String str = this.queryName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.queryState;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LogMetadata(queryName=" + this.queryName + ", queryState=" + this.queryState + ")";
        }

        public LogMetadata(String str, String str2) {
            this.queryName = str;
            this.queryState = str2;
        }

        public /* synthetic */ LogMetadata(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
        }
    }

    public FlightsRateDetailsNetworkDataSource(@NotNull C43325c apolloClient, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.apolloClient = apolloClient;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    private final List<HttpHeader> getHeadersForRateDetails(LogMetadata logMetadata) throws JSONException {
        List<HttpHeader> listM123533t = C41063f.m123533t(new HttpHeader(Constants.SERVICE_HEADER_NAME, "flights"), new HttpHeader("x-page-id", Constants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE));
        String strG0 = StringsKt.m130283G0(Constants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE, FlightsConstants.FLIGHTS_RATE_DETAILS_CALL_PAGE_SITE_HEADER_VALUE_SUFFIX);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestQueryName", logMetadata.getQueryName());
        jSONObject.put("requestQueryState", logMetadata.getQueryState());
        jSONObject.put("pageName", strG0);
        Unit unit = Unit.f159932a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        listM123533t.add(new HttpHeader("X-EXTRAS", string));
        return listM123533t;
    }

    @NotNull
    public final InterfaceC83962c flightsRateDetailsLoaded(@NotNull AndroidFlightsRateDetailFlightsDetailLoadedQuery query, @NotNull InterfaceC80856x<C46469e<AndroidFlightsRateDetailFlightsDetailLoadedQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.flightRateDetailsSubscriptionLoaded;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        String strName = query.name();
        i91 i91VarM146515a = query.m204402h().m146515a();
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(query).m136640i(getHeadersForRateDetails(new LogMetadata(strName, i91VarM146515a != null ? i91VarM146515a.getRawValue() : null))), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.flightRateDetailsSubscriptionLoaded = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }

    @NotNull
    public final InterfaceC83962c flightsRateDetailsLoading(@NotNull AndroidFlightsRateDetailFlightsDetailLoadingQuery query, @NotNull InterfaceC80856x<C46469e<AndroidFlightsRateDetailFlightsDetailLoadingQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.flightRateDetailsSubscriptionLoading;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        String strName = query.name();
        i91 i91VarM146515a = query.m204411e().m146515a();
        InterfaceC5604i interfaceC5604iM136642k = ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(query).m136640i(getHeadersForRateDetails(new LogMetadata(strName, i91VarM146515a != null ? i91VarM146515a.getRawValue() : null))), EnumC68109j.f272421g)).m136642k();
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        AbstractC80849q abstractC80849qSubscribeOn = C28469j.m84801c(interfaceC5604iM136642k, C28472m.m84811e(abstractC80857yM239500d)).m255809t().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.flightRateDetailsSubscriptionLoading = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }
}
