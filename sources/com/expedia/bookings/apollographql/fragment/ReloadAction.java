package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReloadAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ReloadAction;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;", "analytics", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;)Lcom/expedia/bookings/apollographql/fragment/ReloadAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;", "getAnalytics", "Analytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReloadAction implements InterfaceC46486m0 {
    private final String accessibility;

    @NotNull
    private final Analytics analytics;

    /* compiled from: ReloadAction.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ReloadAction$Analytics;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    public ReloadAction(String str, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.accessibility = str;
        this.analytics = analytics;
    }

    public static /* synthetic */ ReloadAction copy$default(ReloadAction reloadAction, String str, Analytics analytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reloadAction.accessibility;
        }
        if ((i14 & 2) != 0) {
            analytics = reloadAction.analytics;
        }
        return reloadAction.copy(str, analytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final ReloadAction copy(String accessibility, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new ReloadAction(accessibility, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReloadAction)) {
            return false;
        }
        ReloadAction reloadAction = (ReloadAction) other;
        return Intrinsics.m123810e(this.accessibility, reloadAction.accessibility) && Intrinsics.m123810e(this.analytics, reloadAction.analytics);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReloadAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }
}
