package com.expedia.bookings.dagger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDependencyInjector.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/dagger/TripsDependencyInjector;", "", "<init>", "()V", "tripsDependencies", "Lcom/expedia/bookings/dagger/TripsDependencies;", "getTripsDependencies", "()Lcom/expedia/bookings/dagger/TripsDependencies;", "setTripsDependencies", "(Lcom/expedia/bookings/dagger/TripsDependencies;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsDependencyInjector {
    public static TripsDependencies tripsDependencies;

    @NotNull
    public static final TripsDependencyInjector INSTANCE = new TripsDependencyInjector();
    public static final int $stable = 8;

    private TripsDependencyInjector() {
    }

    @NotNull
    public final TripsDependencies getTripsDependencies() {
        TripsDependencies tripsDependencies2 = tripsDependencies;
        if (tripsDependencies2 != null) {
            return tripsDependencies2;
        }
        Intrinsics.m123828w("tripsDependencies");
        return null;
    }

    public final void setTripsDependencies(@NotNull TripsDependencies tripsDependencies2) {
        Intrinsics.checkNotNullParameter(tripsDependencies2, "<set-?>");
        tripsDependencies = tripsDependencies2;
    }
}
