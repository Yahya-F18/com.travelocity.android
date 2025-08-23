package com.expedia.bookings.launch.displaylogic;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenTrackNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "", "getTrackName", "", "hasInternetAccess", "", "signedIn", "hasSearchHistory", "tripState", "Lcom/expedia/bookings/launch/displaylogic/TripState;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HomeScreenTrackNameProvider {
    @NotNull
    String getTrackName(boolean hasInternetAccess, boolean signedIn, boolean hasSearchHistory, @NotNull TripState tripState);
}
