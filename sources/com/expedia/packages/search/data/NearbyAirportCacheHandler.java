package com.expedia.packages.search.data;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NearbyAirportCacheHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/search/data/NearbyAirportCacheHandler;", "", "<init>", "()V", "previousAirportSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "previousFlightSearchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getPreviousNearbyAirportSessionInfo", "cacheNearbyAirportSessionInfo", "", "session", "resetPreviousNearbyAirportSessionInfo", "getPreviousFlightSearchParams", "cacheFlightSearchParams", Navigation.CAR_SEARCH_PARAMS, "resetFlightSearchParams", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NearbyAirportCacheHandler {
    public static final int $stable = 8;
    private MultiItemSessionInfo previousAirportSessionInfo;
    private FlightSearchParams previousFlightSearchParams;

    public final void cacheFlightSearchParams(@NotNull FlightSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.previousFlightSearchParams = params;
    }

    public final void cacheNearbyAirportSessionInfo(@NotNull MultiItemSessionInfo session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.previousAirportSessionInfo = session;
    }

    public final FlightSearchParams getPreviousFlightSearchParams() {
        return this.previousFlightSearchParams;
    }

    /* renamed from: getPreviousNearbyAirportSessionInfo, reason: from getter */
    public final MultiItemSessionInfo getPreviousAirportSessionInfo() {
        return this.previousAirportSessionInfo;
    }

    public final void resetFlightSearchParams() {
        this.previousFlightSearchParams = null;
    }

    public final void resetPreviousNearbyAirportSessionInfo() {
        this.previousAirportSessionInfo = null;
    }
}
