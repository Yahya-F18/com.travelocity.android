package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro2.FlightSRPParams;

/* compiled from: NavigateToLodgingSRPAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToFlightsSRPAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToSRP;", "Lro2/c;", "searchParams", "<init>", "(Lro2/c;)V", "component1", "()Lro2/c;", "copy", "(Lro2/c;)Lcom/expedia/bookings/androidcommon/action/NavigateToFlightsSRPAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lro2/c;", "getSearchParams", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToFlightsSRPAction implements NavigateToSRP {
    public static final int $stable = FlightSRPParams.f264196i;

    @NotNull
    private final FlightSRPParams searchParams;

    public NavigateToFlightsSRPAction(@NotNull FlightSRPParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.searchParams = searchParams;
    }

    public static /* synthetic */ NavigateToFlightsSRPAction copy$default(NavigateToFlightsSRPAction navigateToFlightsSRPAction, FlightSRPParams flightSRPParams, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightSRPParams = navigateToFlightsSRPAction.searchParams;
        }
        return navigateToFlightsSRPAction.copy(flightSRPParams);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FlightSRPParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    public final NavigateToFlightsSRPAction copy(@NotNull FlightSRPParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return new NavigateToFlightsSRPAction(searchParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigateToFlightsSRPAction) && Intrinsics.m123810e(this.searchParams, ((NavigateToFlightsSRPAction) other).searchParams);
    }

    @NotNull
    public final FlightSRPParams getSearchParams() {
        return this.searchParams;
    }

    public int hashCode() {
        return this.searchParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToFlightsSRPAction(searchParams=" + this.searchParams + ")";
    }
}
