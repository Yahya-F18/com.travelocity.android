package com.expedia.flights.search.hydration.repository;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCacheHydrationDataStore.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0018\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore;", "", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "saveHydrationCallTimestamp", "", "timeStamp", "", "invalidateLastHydrationCall", "isOutdated", "", "shouldConsiderDelay", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCacheHydrationDataStore {

    @NotNull
    public static final String HYDRATION_CACHE_KEY = "LAST_FLIGHTS_CACHE_HYDRATION_CALL";

    @NotNull
    private final PersistenceProvider persistenceProvider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final long HYDRATION_DELAY_IN_MILLIS = TimeUnit.MINUTES.toMillis(45);

    /* compiled from: FlightCacheHydrationDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/repository/FlightCacheHydrationDataStore$Companion;", "", "<init>", "()V", "HYDRATION_DELAY_IN_MILLIS", "", "getHYDRATION_DELAY_IN_MILLIS$flights_release", "()J", "HYDRATION_CACHE_KEY", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long getHYDRATION_DELAY_IN_MILLIS$flights_release() {
            return FlightCacheHydrationDataStore.HYDRATION_DELAY_IN_MILLIS;
        }

        private Companion() {
        }
    }

    public FlightCacheHydrationDataStore(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    public static /* synthetic */ boolean isOutdated$default(FlightCacheHydrationDataStore flightCacheHydrationDataStore, boolean z14, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return flightCacheHydrationDataStore.isOutdated(z14, j14);
    }

    public final void invalidateLastHydrationCall() {
        this.persistenceProvider.removeKey(HYDRATION_CACHE_KEY);
    }

    public final boolean isOutdated(boolean shouldConsiderDelay, long timeStamp) {
        long j14 = this.persistenceProvider.getLong(HYDRATION_CACHE_KEY, 0L);
        if (j14 <= 0) {
            return true;
        }
        return shouldConsiderDelay && timeStamp - j14 >= HYDRATION_DELAY_IN_MILLIS;
    }

    public final void saveHydrationCallTimestamp(long timeStamp) {
        this.persistenceProvider.putLong(HYDRATION_CACHE_KEY, timeStamp);
    }
}
