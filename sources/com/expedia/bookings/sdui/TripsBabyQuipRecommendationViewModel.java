package com.expedia.bookings.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m23.InterfaceC46012d;
import md0.z04;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBabyQuipRecommendationViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsBabyQuipRecommendationViewModel;", "Lm23/d;", "", "tripEncodedItemId", "tripViewId", "Lmd0/z04;", "tripsScreen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/z04;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;)Lcom/expedia/bookings/sdui/TripsBabyQuipRecommendationViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripEncodedItemId", "getTripViewId", "Lmd0/z04;", "getTripsScreen", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsBabyQuipRecommendationViewModel implements InterfaceC46012d {
    public static final int $stable = 0;
    private final String tripEncodedItemId;
    private final String tripViewId;

    @NotNull
    private final z04 tripsScreen;

    public TripsBabyQuipRecommendationViewModel(String str, String str2, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        this.tripEncodedItemId = str;
        this.tripViewId = str2;
        this.tripsScreen = tripsScreen;
    }

    public static /* synthetic */ TripsBabyQuipRecommendationViewModel copy$default(TripsBabyQuipRecommendationViewModel tripsBabyQuipRecommendationViewModel, String str, String str2, z04 z04Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsBabyQuipRecommendationViewModel.tripEncodedItemId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsBabyQuipRecommendationViewModel.tripViewId;
        }
        if ((i14 & 4) != 0) {
            z04Var = tripsBabyQuipRecommendationViewModel.tripsScreen;
        }
        return tripsBabyQuipRecommendationViewModel.copy(str, str2, z04Var);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTripEncodedItemId() {
        return this.tripEncodedItemId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    @NotNull
    public final TripsBabyQuipRecommendationViewModel copy(String tripEncodedItemId, String tripViewId, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        return new TripsBabyQuipRecommendationViewModel(tripEncodedItemId, tripViewId, tripsScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsBabyQuipRecommendationViewModel)) {
            return false;
        }
        TripsBabyQuipRecommendationViewModel tripsBabyQuipRecommendationViewModel = (TripsBabyQuipRecommendationViewModel) other;
        return Intrinsics.m123810e(this.tripEncodedItemId, tripsBabyQuipRecommendationViewModel.tripEncodedItemId) && Intrinsics.m123810e(this.tripViewId, tripsBabyQuipRecommendationViewModel.tripViewId) && this.tripsScreen == tripsBabyQuipRecommendationViewModel.tripsScreen;
    }

    @Override // m23.InterfaceC46012d
    public String getTripEncodedItemId() {
        return this.tripEncodedItemId;
    }

    @Override // m23.InterfaceC46012d
    public String getTripViewId() {
        return this.tripViewId;
    }

    @Override // m23.InterfaceC46012d
    @NotNull
    public z04 getTripsScreen() {
        return this.tripsScreen;
    }

    public int hashCode() {
        String str = this.tripEncodedItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripViewId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.tripsScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsBabyQuipRecommendationViewModel(tripEncodedItemId=" + this.tripEncodedItemId + ", tripViewId=" + this.tripViewId + ", tripsScreen=" + this.tripsScreen + ")";
    }
}
