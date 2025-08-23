package com.expedia.flights.network.search;

import com.apollographql.apollo.exception.ApolloException;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.KeyValue;
import com.expedia.android.foundation.remotelogger.model.KeyValuePropertiesKt;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.network.search.FlightSearchNetworkDataSource;
import com.expedia.flights.results.FlightSearchLoadingResult;
import com.expedia.flights.results.FlightSearchLoadingResultKt;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.util.ApolloResponseExtensionsKt;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.FlightsDevicePermissionsInput;
import md0.tf2;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidPriceAlertsOptInMutation;
import p749xq.PackagesNearbyAirportsQuery;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import ro.AndroidFlightsSearchResultsLoadingQuery;
import vt3.AbstractC78335e;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightSearchRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u00152\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJO\u0010&\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\"\u0010%\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"0!2\u0006\u0010\u0016\u001a\u00020\u00152\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018H\u0016¢\u0006\u0004\b&\u0010'JS\u0010+\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f2\"\u0010%\u001a\u001e\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\"0!2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J%\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001000/0.2\u0006\u0010 \u001a\u00020-H\u0016¢\u0006\u0004\b1\u00102J-\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001060/0.2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u0015H\u0016¢\u0006\u0004\b7\u00108J)\u0010;\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u00010\u00172\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightSearchRepositoryImpl;", "Lcom/expedia/flights/network/search/FlightSearchRepository;", "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;", "networkDataSource", "Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;", "cacheDataSource", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "<init>", "(Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "", "cacheHit", "", "logCacheRead", "(Z)V", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "queryParams", "Lws3/x;", "Lma/e;", "Lro/c$f;", "observer", "", "pageHeaderValue", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "logMetadata", "Lxs3/c;", "flightSearch", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;Lws3/x;Ljava/lang/String;ILcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;)Lxs3/c;", "Lro/d;", "query", "Lvt3/e;", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/results/FlightSearchLoadingResult;", "subject", "flightsLoadingSearch", "(Lro/d;Lvt3/e;Ljava/lang/String;I)V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "isSilentLoadingSearchCacheHydrationRequired", "flightsLoadingSearchWithCaching", "(Lro/d;Lvt3/e;Ljava/lang/String;Lcom/expedia/flights/search/params/FlightSearchQueryParams;Z)V", "Lxq/a;", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lxq/a$c;", "flightsPackagesNearbyAirportsSearch", "(Lxq/a;)Lws3/q;", "Lrf/d;", "priceAlertsMutation", "pageHeaders", "Lrf/d$b;", "updatePriceAlert", "(Lrf/d;Ljava/lang/String;)Lws3/q;", "sliceIndex", "shouldLogNetworkCall", "getLogMetadataFromQuery", "(Lcom/expedia/flights/data/FlightsSearchQueryParams;Ljava/lang/Integer;Z)Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource$LogMetadata;", "Lcom/expedia/flights/network/search/FlightSearchNetworkDataSource;", "Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightSearchRepositoryImpl implements FlightSearchRepository {
    public static final int $stable = 8;

    @NotNull
    private final FlightLoadingSearchCacheDataStore cacheDataSource;

    @NotNull
    private final FlightSearchNetworkDataSource networkDataSource;
    private final RemoteLogger remoteLogger;

    public FlightSearchRepositoryImpl(@NotNull FlightSearchNetworkDataSource networkDataSource, @NotNull FlightLoadingSearchCacheDataStore cacheDataSource, RemoteLogger remoteLogger) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(cacheDataSource, "cacheDataSource");
        this.networkDataSource = networkDataSource;
        this.cacheDataSource = cacheDataSource;
        this.remoteLogger = remoteLogger;
    }

    private final void logCacheRead(boolean cacheHit) {
        List listM123533t = C41063f.m123533t(KeyValuePropertiesKt.m37424kv("cacheHit", Boolean.valueOf(cacheHit)));
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            Log.Level level = Log.Level.INFO;
            KeyValue[] keyValueArr = (KeyValue[]) listM123533t.toArray(new KeyValue[0]);
            remoteLogger.log(level, "flights_search_loading_cache_read", (KeyValue<? extends Object>[]) Arrays.copyOf(keyValueArr, keyValueArr.length));
        }
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    @NotNull
    public InterfaceC83962c flightSearch(@NotNull FlightsSearchQueryParams queryParams, @NotNull InterfaceC80856x<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>> observer, @NotNull String pageHeaderValue, int legNumber, @NotNull FlightSearchNetworkDataSource.LogMetadata logMetadata) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        Intrinsics.checkNotNullParameter(logMetadata, "logMetadata");
        return this.networkDataSource.search(FlightsSearchQueryParams.copy$default(queryParams, null, null, null, null, null, null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(new FlightsDevicePermissionsInput(C41062e.m123518e(tf2.f201487g))), null, null, null, null, null, false, null, false, 2093055, null), observer, pageHeaderValue, logMetadata);
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    public void flightsLoadingSearch(@NotNull AndroidFlightsSearchResultsLoadingQuery query, @NotNull final AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> subject, @NotNull String pageHeaderValue, final int legNumber) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        AbstractC35179c<C46469e<AndroidFlightsSearchResultsLoadingQuery.Data>> abstractC35179c = new AbstractC35179c<C46469e<AndroidFlightsSearchResultsLoadingQuery.Data>>() { // from class: com.expedia.flights.network.search.FlightSearchRepositoryImpl$flightsLoadingSearch$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> abstractC78335e = subject;
                Integer numValueOf = Integer.valueOf(legNumber);
                String simpleName = error.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                abstractC78335e.onNext(TuplesKt.m122991a(numValueOf, new Result.Error(simpleName, error, null, 4, null)));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsSearchResultsLoadingQuery.Data> response) {
                Pair<Integer, Result<FlightSearchLoadingResult>> pairM122991a;
                Intrinsics.checkNotNullParameter(response, "response");
                AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> abstractC78335e = subject;
                if (ApolloResponseExtensionsKt.hasApolloException(response)) {
                    Integer numValueOf = Integer.valueOf(legNumber);
                    ApolloException apolloException = response.exception;
                    Intrinsics.m123812g(apolloException);
                    String simpleName = apolloException.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    ApolloException apolloException2 = response.exception;
                    Intrinsics.m123812g(apolloException2);
                    pairM122991a = TuplesKt.m122991a(numValueOf, new Result.Error(simpleName, apolloException2, null, 4, null));
                } else {
                    pairM122991a = TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Success(FlightSearchLoadingResultKt.toFlightSearchLoadingResult((AndroidFlightsSearchResultsLoadingQuery.Data) response.data)));
                }
                abstractC78335e.onNext(pairM122991a);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        subject.onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), Result.Loading.INSTANCE));
        this.networkDataSource.loadingSearch(query, abstractC35179c, pageHeaderValue);
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    public void flightsLoadingSearchWithCaching(@NotNull AndroidFlightsSearchResultsLoadingQuery query, @NotNull final AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> subject, @NotNull String pageHeaderValue, @NotNull FlightSearchQueryParams flightSearchQueryParams, final boolean isSilentLoadingSearchCacheHydrationRequired) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(pageHeaderValue, "pageHeaderValue");
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        final int legNumber = flightSearchQueryParams.getLegNumber();
        final String str = FlightLoadingSearchCacheDataStore.CACHE_DATA_KEY;
        AbstractC35179c<C46469e<AndroidFlightsSearchResultsLoadingQuery.Data>> abstractC35179c = new AbstractC35179c<C46469e<AndroidFlightsSearchResultsLoadingQuery.Data>>() { // from class: com.expedia.flights.network.search.FlightSearchRepositoryImpl$flightsLoadingSearchWithCaching$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (this.this$0.cacheDataSource.getCacheHit()) {
                    return;
                }
                AbstractC78335e<Pair<Integer, Result<FlightSearchLoadingResult>>> abstractC78335e = subject;
                Integer numValueOf = Integer.valueOf(legNumber);
                String simpleName = error.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                abstractC78335e.onNext(TuplesKt.m122991a(numValueOf, new Result.Error(simpleName, error, null, 4, null)));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsSearchResultsLoadingQuery.Data> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                FlightSearchLoadingResult flightSearchLoadingResult = FlightSearchLoadingResultKt.toFlightSearchLoadingResult((AndroidFlightsSearchResultsLoadingQuery.Data) response.data);
                this.this$0.cacheDataSource.save(str, flightSearchLoadingResult);
                if (this.this$0.cacheDataSource.getCacheHit() || isSilentLoadingSearchCacheHydrationRequired) {
                    return;
                }
                EGResult<FlightSearchLoadingResult> eGResultLoad = this.this$0.cacheDataSource.load(str);
                if (eGResultLoad instanceof EGResult.Success) {
                    subject.onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Success(((EGResult.Success) eGResultLoad).getData())));
                } else {
                    subject.onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Success(flightSearchLoadingResult)));
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
        if (isSilentLoadingSearchCacheHydrationRequired) {
            this.networkDataSource.loadingSearch(query, abstractC35179c, pageHeaderValue);
            return;
        }
        subject.onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), Result.Loading.INSTANCE));
        EGResult<FlightSearchLoadingResult> eGResultLoad = this.cacheDataSource.load(FlightLoadingSearchCacheDataStore.CACHE_DATA_KEY);
        if (eGResultLoad instanceof EGResult.Success) {
            subject.onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Success(FlightSearchLoadingResult.copy$default((FlightSearchLoadingResult) ((EGResult.Success) eGResultLoad).getData(), null, null, true, 3, null))));
        } else {
            this.networkDataSource.loadingSearch(query, abstractC35179c, pageHeaderValue);
        }
        logCacheRead(this.cacheDataSource.getCacheHit());
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    @NotNull
    public AbstractC80849q<EGResult<PackagesNearbyAirportsQuery.Data>> flightsPackagesNearbyAirportsSearch(@NotNull PackagesNearbyAirportsQuery query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return this.networkDataSource.packagesNearbyAirportsSearch(query);
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    @NotNull
    public FlightSearchNetworkDataSource.LogMetadata getLogMetadataFromQuery(@NotNull FlightsSearchQueryParams queryParams, Integer sliceIndex, boolean shouldLogNetworkCall) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        return this.networkDataSource.getLogMetadataFromQuery$flights_release(queryParams, shouldLogNetworkCall, sliceIndex);
    }

    @Override // com.expedia.flights.network.search.FlightSearchRepository
    @NotNull
    public AbstractC80849q<EGResult<AndroidPriceAlertsOptInMutation.Data>> updatePriceAlert(@NotNull AndroidPriceAlertsOptInMutation priceAlertsMutation, @NotNull String pageHeaders) {
        Intrinsics.checkNotNullParameter(priceAlertsMutation, "priceAlertsMutation");
        Intrinsics.checkNotNullParameter(pageHeaders, "pageHeaders");
        return this.networkDataSource.priceAlertsUpdate(priceAlertsMutation, pageHeaders);
    }

    public /* synthetic */ FlightSearchRepositoryImpl(FlightSearchNetworkDataSource flightSearchNetworkDataSource, FlightLoadingSearchCacheDataStore flightLoadingSearchCacheDataStore, RemoteLogger remoteLogger, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightSearchNetworkDataSource, flightLoadingSearchCacheDataStore, (i14 & 4) != 0 ? null : remoteLogger);
    }
}
