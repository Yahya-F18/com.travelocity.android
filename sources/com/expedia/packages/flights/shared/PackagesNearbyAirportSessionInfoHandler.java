package com.expedia.packages.flights.shared;

import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesNearbyAirportSessionInfoHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/flights/shared/PackagesNearbyAirportSessionInfoHandler;", "", "<init>", "()V", "nearbyAirportSessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getNearbyAirportSessionInfo$packages_release", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setNearbyAirportSessionInfo$packages_release", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "getNearbyAirportSessionInfo", "setNearbyAirportSessionInfo", "", "session", "resetNearbyAirportSessionInfo", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesNearbyAirportSessionInfoHandler {
    public static final int $stable = 8;
    private MultiItemSessionInfo nearbyAirportSessionInfo;

    public final MultiItemSessionInfo getNearbyAirportSessionInfo() {
        return this.nearbyAirportSessionInfo;
    }

    public final MultiItemSessionInfo getNearbyAirportSessionInfo$packages_release() {
        return this.nearbyAirportSessionInfo;
    }

    public final void resetNearbyAirportSessionInfo() {
        this.nearbyAirportSessionInfo = null;
    }

    public final void setNearbyAirportSessionInfo(@NotNull MultiItemSessionInfo session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.nearbyAirportSessionInfo = session;
    }

    public final void setNearbyAirportSessionInfo$packages_release(MultiItemSessionInfo multiItemSessionInfo) {
        this.nearbyAirportSessionInfo = multiItemSessionInfo;
    }
}
