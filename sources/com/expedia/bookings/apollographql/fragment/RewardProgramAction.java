package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RewardProgramAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;", "analytics", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionContext", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;", "getAnalytics", "Ljava/lang/String;", "getAccessibility", "getActionContext", "Analytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RewardProgramAction implements InterfaceC46486m0 {
    private final String accessibility;

    @NotNull
    private final String actionContext;

    @NotNull
    private final Analytics analytics;

    /* compiled from: RewardProgramAction.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/RewardProgramAction$Analytics;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Analytics {

        @NotNull
        private final String linkName;

        @NotNull
        private final String referrerId;

        public Analytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = analytics.linkName;
            }
            if ((i14 & 2) != 0) {
                str2 = analytics.referrerId;
            }
            return analytics.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        public final Analytics copy(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new Analytics(linkName, referrerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
        }

        @NotNull
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    public RewardProgramAction(@NotNull Analytics analytics, String str, @NotNull String actionContext) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        this.analytics = analytics;
        this.accessibility = str;
        this.actionContext = actionContext;
    }

    public static /* synthetic */ RewardProgramAction copy$default(RewardProgramAction rewardProgramAction, Analytics analytics, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            analytics = rewardProgramAction.analytics;
        }
        if ((i14 & 2) != 0) {
            str = rewardProgramAction.accessibility;
        }
        if ((i14 & 4) != 0) {
            str2 = rewardProgramAction.actionContext;
        }
        return rewardProgramAction.copy(analytics, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getActionContext() {
        return this.actionContext;
    }

    @NotNull
    public final RewardProgramAction copy(@NotNull Analytics analytics, String accessibility, @NotNull String actionContext) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        return new RewardProgramAction(analytics, accessibility, actionContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardProgramAction)) {
            return false;
        }
        RewardProgramAction rewardProgramAction = (RewardProgramAction) other;
        return Intrinsics.m123810e(this.analytics, rewardProgramAction.analytics) && Intrinsics.m123810e(this.accessibility, rewardProgramAction.accessibility) && Intrinsics.m123810e(this.actionContext, rewardProgramAction.actionContext);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getActionContext() {
        return this.actionContext;
    }

    @NotNull
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        String str = this.accessibility;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.actionContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "RewardProgramAction(analytics=" + this.analytics + ", accessibility=" + this.accessibility + ", actionContext=" + this.actionContext + ")";
    }
}
