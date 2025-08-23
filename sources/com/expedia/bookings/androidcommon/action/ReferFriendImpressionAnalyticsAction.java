package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.uilistitem.NavigateToReferAFriendAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferFriendAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/ReferFriendImpressionAnalyticsAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "referFriendTileAction", "Lcom/expedia/bookings/androidcommon/uilistitem/NavigateToReferAFriendAction;", "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/NavigateToReferAFriendAction;)V", "getReferFriendTileAction", "()Lcom/expedia/bookings/androidcommon/uilistitem/NavigateToReferAFriendAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ReferFriendImpressionAnalyticsAction implements NavigateFromStorefrontAction {
    public static final int $stable = 0;

    @NotNull
    private final NavigateToReferAFriendAction referFriendTileAction;

    public ReferFriendImpressionAnalyticsAction(@NotNull NavigateToReferAFriendAction referFriendTileAction) {
        Intrinsics.checkNotNullParameter(referFriendTileAction, "referFriendTileAction");
        this.referFriendTileAction = referFriendTileAction;
    }

    public static /* synthetic */ ReferFriendImpressionAnalyticsAction copy$default(ReferFriendImpressionAnalyticsAction referFriendImpressionAnalyticsAction, NavigateToReferAFriendAction navigateToReferAFriendAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            navigateToReferAFriendAction = referFriendImpressionAnalyticsAction.referFriendTileAction;
        }
        return referFriendImpressionAnalyticsAction.copy(navigateToReferAFriendAction);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final NavigateToReferAFriendAction getReferFriendTileAction() {
        return this.referFriendTileAction;
    }

    @NotNull
    public final ReferFriendImpressionAnalyticsAction copy(@NotNull NavigateToReferAFriendAction referFriendTileAction) {
        Intrinsics.checkNotNullParameter(referFriendTileAction, "referFriendTileAction");
        return new ReferFriendImpressionAnalyticsAction(referFriendTileAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReferFriendImpressionAnalyticsAction) && Intrinsics.m123810e(this.referFriendTileAction, ((ReferFriendImpressionAnalyticsAction) other).referFriendTileAction);
    }

    @NotNull
    public final NavigateToReferAFriendAction getReferFriendTileAction() {
        return this.referFriendTileAction;
    }

    public int hashCode() {
        return this.referFriendTileAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReferFriendImpressionAnalyticsAction(referFriendTileAction=" + this.referFriendTileAction + ")";
    }
}
