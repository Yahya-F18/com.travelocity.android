package com.expedia.flights.network.search;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.results.FlightSearchLoadingResult;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightLoadingSearchCacheDataStore.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\"\u0010\u0019\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;)V", "", Element.JSON_PROPERTY_KEY, "", "invalidate", "(Ljava/lang/String;)V", "", "isOutdated", "()Z", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/flights/results/FlightSearchLoadingResult;", "load", "(Ljava/lang/String;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "data", "save", "(Ljava/lang/String;Lcom/expedia/flights/results/FlightSearchLoadingResult;)V", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/google/gson/e;", "cacheHit", "Z", "getCacheHit", "setCacheHit", "(Z)V", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightLoadingSearchCacheDataStore {

    @NotNull
    public static final String CACHE_DATA_KEY = "FSR_LOADING_CACHE_DATA";
    public static final int CACHE_VERSION = 1;

    @NotNull
    public static final String CACHE_VERSION_KEY = "FSR_LOADING_CACHE_VERSION";
    private boolean cacheHit;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FlightLoadingSearchCacheDataStore.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/network/search/FlightLoadingSearchCacheDataStore$Companion;", "", "<init>", "()V", "CACHE_VERSION", "", "CACHE_VERSION_KEY", "", "CACHE_DATA_KEY", "getCacheKeyFromSearchParams", "flightSearchQueryParams", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getCacheKeyFromSearchParams(@NotNull FlightSearchQueryParams flightSearchQueryParams) {
            ud1 tripType;
            Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
            FlightSearchParams.TripType tripType2 = flightSearchQueryParams.getSearchParams().getTripType();
            String rawValue = (tripType2 == null || (tripType = tripType2.getTripType()) == null) ? null : tripType.getRawValue();
            return rawValue == null ? "" : rawValue;
        }

        private Companion() {
        }
    }

    public FlightLoadingSearchCacheDataStore(@NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.persistenceProvider = persistenceProvider;
        this.gson = gson;
    }

    private final void invalidate(String key) {
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        persistenceProvider.removeKey(CACHE_VERSION_KEY);
        persistenceProvider.removeKey(key);
    }

    private final boolean isOutdated() {
        return this.persistenceProvider.getInt(CACHE_VERSION_KEY, 1) < 1;
    }

    public final boolean getCacheHit() {
        return this.cacheHit;
    }

    @NotNull
    public final EGResult<FlightSearchLoadingResult> load(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.persistenceProvider.contains(CACHE_VERSION_KEY) && isOutdated()) {
            invalidate(key);
            return new EGResult.Error(null, new Exception("Flight Search Loading Cache Outdated"));
        }
        FlightSearchLoadingResult flightSearchLoadingResult = (FlightSearchLoadingResult) this.gson.m53906l(this.persistenceProvider.getString(key, ""), FlightSearchLoadingResult.class);
        if (flightSearchLoadingResult == null) {
            return new EGResult.Error(null, new Exception("Loading Cache Empty"));
        }
        this.cacheHit = true;
        return new EGResult.Success(flightSearchLoadingResult);
    }

    public final void save(@NotNull String key, @NotNull FlightSearchLoadingResult data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        String strM53917x = this.gson.m53917x(data);
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        Intrinsics.m123812g(strM53917x);
        persistenceProvider.putString(key, strM53917x);
        persistenceProvider.putInt(CACHE_VERSION_KEY, 1);
    }

    public final void setCacheHit(boolean z14) {
        this.cacheHit = z14;
    }
}
