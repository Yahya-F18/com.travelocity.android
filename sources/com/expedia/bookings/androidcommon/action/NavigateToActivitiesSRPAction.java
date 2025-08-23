package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mo2.ActivitySearchParams;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToLodgingSRPAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToActivitiesSRPAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToSRP;", "Lmo2/k;", "searchParams", "<init>", "(Lmo2/k;)V", "component1", "()Lmo2/k;", "copy", "(Lmo2/k;)Lcom/expedia/bookings/androidcommon/action/NavigateToActivitiesSRPAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmo2/k;", "getSearchParams", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToActivitiesSRPAction implements NavigateToSRP {
    public static final int $stable = ActivitySearchParams.f210880d;

    @NotNull
    private final ActivitySearchParams searchParams;

    public NavigateToActivitiesSRPAction(@NotNull ActivitySearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.searchParams = searchParams;
    }

    public static /* synthetic */ NavigateToActivitiesSRPAction copy$default(NavigateToActivitiesSRPAction navigateToActivitiesSRPAction, ActivitySearchParams activitySearchParams, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            activitySearchParams = navigateToActivitiesSRPAction.searchParams;
        }
        return navigateToActivitiesSRPAction.copy(activitySearchParams);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ActivitySearchParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    public final NavigateToActivitiesSRPAction copy(@NotNull ActivitySearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return new NavigateToActivitiesSRPAction(searchParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigateToActivitiesSRPAction) && Intrinsics.m123810e(this.searchParams, ((NavigateToActivitiesSRPAction) other).searchParams);
    }

    @NotNull
    public final ActivitySearchParams getSearchParams() {
        return this.searchParams;
    }

    public int hashCode() {
        return this.searchParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToActivitiesSRPAction(searchParams=" + this.searchParams + ")";
    }
}
