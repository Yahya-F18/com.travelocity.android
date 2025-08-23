package com.expedia.bookings.tripplanning;

import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.navigation.FlightLauncherImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningFoldersModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersModule;", "", "bindsFlightLauncher", "Lcom/expedia/bookings/navigation/FlightLauncher;", "impl", "Lcom/expedia/bookings/navigation/FlightLauncherImpl;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface TripPlanningFoldersModule {
    @NotNull
    FlightLauncher bindsFlightLauncher(@NotNull FlightLauncherImpl impl);
}
