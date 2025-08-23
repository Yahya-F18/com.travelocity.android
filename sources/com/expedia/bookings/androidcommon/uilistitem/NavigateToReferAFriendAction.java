package com.expedia.bookings.androidcommon.uilistitem;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReferAFriendTile.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/NavigateToReferAFriendAction;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/NavigateToReferAFriendAction;", "equals", "", "other", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToReferAFriendAction {
    public static final int $stable = 0;
    private final Integer index;
    private final String linkName;
    private final String referrerId;

    public NavigateToReferAFriendAction() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ NavigateToReferAFriendAction copy$default(NavigateToReferAFriendAction navigateToReferAFriendAction, Integer num, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = navigateToReferAFriendAction.index;
        }
        if ((i14 & 2) != 0) {
            str = navigateToReferAFriendAction.linkName;
        }
        if ((i14 & 4) != 0) {
            str2 = navigateToReferAFriendAction.referrerId;
        }
        return navigateToReferAFriendAction.copy(num, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final NavigateToReferAFriendAction copy(Integer index, String linkName, String referrerId) {
        return new NavigateToReferAFriendAction(index, linkName, referrerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToReferAFriendAction)) {
            return false;
        }
        NavigateToReferAFriendAction navigateToReferAFriendAction = (NavigateToReferAFriendAction) other;
        return Intrinsics.m123810e(this.index, navigateToReferAFriendAction.index) && Intrinsics.m123810e(this.linkName, navigateToReferAFriendAction.linkName) && Intrinsics.m123810e(this.referrerId, navigateToReferAFriendAction.referrerId);
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getLinkName() {
        return this.linkName;
    }

    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.linkName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referrerId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NavigateToReferAFriendAction(index=" + this.index + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
    }

    public NavigateToReferAFriendAction(Integer num, String str, String str2) {
        this.index = num;
        this.linkName = str;
        this.referrerId = str2;
    }

    public /* synthetic */ NavigateToReferAFriendAction(Integer num, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
