package com.expedia.bookings.navigation;

import android.content.Context;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.flights.search.params.FlightSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/navigation/FlightLauncherImpl;", "Lcom/expedia/bookings/navigation/FlightLauncher;", "activity", "Landroid/content/Context;", "flightNavUtils", "Lcom/expedia/bookings/utils/navigation/FlightNavUtils;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/navigation/FlightNavUtils;)V", "startFlightSearch", "", "searchParams", "Lcom/expedia/flights/search/params/FlightSearchParams;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightLauncherImpl implements FlightLauncher {
    public static final int $stable = 8;

    @NotNull
    private final Context activity;

    @NotNull
    private final FlightNavUtils flightNavUtils;

    public FlightLauncherImpl(@NotNull Context activity, @NotNull FlightNavUtils flightNavUtils) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(flightNavUtils, "flightNavUtils");
        this.activity = activity;
        this.flightNavUtils = flightNavUtils;
    }

    @Override // com.expedia.bookings.navigation.FlightLauncher
    public void startFlightSearch(@NotNull FlightSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.flightNavUtils.goToFlights(this.activity, searchParams);
    }
}
