package com.expedia.bookings.launch.displaylogic;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeScreenTrackNameProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProviderImpl;", "Lcom/expedia/bookings/launch/displaylogic/HomeScreenTrackNameProvider;", "<init>", "()V", "getTrackName", "", "hasInternetAccess", "", "signedIn", "hasSearchHistory", "tripState", "Lcom/expedia/bookings/launch/displaylogic/TripState;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomeScreenTrackNameProviderImpl implements HomeScreenTrackNameProvider {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.launch.displaylogic.HomeScreenTrackNameProvider
    @NotNull
    public String getTrackName(boolean hasInternetAccess, boolean signedIn, boolean hasSearchHistory, @NotNull TripState tripState) {
        Intrinsics.checkNotNullParameter(tripState, "tripState");
        return !hasInternetAccess ? "NoInternet" : (signedIn || hasSearchHistory || tripState != TripState.NONE) ? (signedIn && !hasSearchHistory && tripState == TripState.NONE) ? "SignInNoHist" : (!signedIn && hasSearchHistory && tripState == TripState.NONE) ? "GuestHist" : (signedIn && hasSearchHistory && tripState == TripState.NONE) ? "SignInHist" : (signedIn || tripState != TripState.PRE) ? (signedIn && tripState == TripState.PRE) ? "SignInPostPurPreTrip" : (signedIn || tripState != TripState.f48601IN) ? (signedIn && tripState == TripState.f48601IN) ? "SignInPostPurInTrip" : (signedIn || tripState != TripState.POST) ? (signedIn && tripState == TripState.POST) ? "SignInPostTrip" : "Invalid" : "GuestPostTrip" : "GuestPostPurInTrip" : "GuestPostPurPreTrip" : "GuestNoHist";
    }
}
