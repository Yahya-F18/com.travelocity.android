package com.expedia.bookings.androidcommon.action;

import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.LodgingSRPParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToLodgingSRPAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToLodgingSRPAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateToSRP;", "searchParams", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;)V", "getSearchParams", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/LodgingSRPParams;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToLodgingSRPAction implements NavigateToSRP {
    public static final int $stable = LodgingSRPParams.$stable;

    @NotNull
    private final LodgingSRPParams searchParams;

    public NavigateToLodgingSRPAction(@NotNull LodgingSRPParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        this.searchParams = searchParams;
    }

    public static /* synthetic */ NavigateToLodgingSRPAction copy$default(NavigateToLodgingSRPAction navigateToLodgingSRPAction, LodgingSRPParams lodgingSRPParams, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingSRPParams = navigateToLodgingSRPAction.searchParams;
        }
        return navigateToLodgingSRPAction.copy(lodgingSRPParams);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LodgingSRPParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    public final NavigateToLodgingSRPAction copy(@NotNull LodgingSRPParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return new NavigateToLodgingSRPAction(searchParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigateToLodgingSRPAction) && Intrinsics.m123810e(this.searchParams, ((NavigateToLodgingSRPAction) other).searchParams);
    }

    @NotNull
    public final LodgingSRPParams getSearchParams() {
        return this.searchParams;
    }

    public int hashCode() {
        return this.searchParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigateToLodgingSRPAction(searchParams=" + this.searchParams + ")";
    }
}
