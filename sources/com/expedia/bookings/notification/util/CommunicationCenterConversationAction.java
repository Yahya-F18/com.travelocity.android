package com.expedia.bookings.notification.util;

import android.content.Context;
import as1.AnalyticsUiState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterConversationAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "", "ViewBookingDetails", "CreateTripInvite", "TripBoardNavigation", "NotDefined", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$CreateTripInvite;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$NotDefined;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$TripBoardNavigation;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$ViewBookingDetails;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CommunicationCenterConversationAction {

    /* compiled from: CommunicationCenterConversationAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$CreateTripInvite;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "context", "Landroid/content/Context;", "tripId", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getTripId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CreateTripInvite implements CommunicationCenterConversationAction {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        @NotNull
        private final String tripId;

        public CreateTripInvite(@NotNull Context context, @NotNull String tripId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            this.context = context;
            this.tripId = tripId;
        }

        public static /* synthetic */ CreateTripInvite copy$default(CreateTripInvite createTripInvite, Context context, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = createTripInvite.context;
            }
            if ((i14 & 2) != 0) {
                str = createTripInvite.tripId;
            }
            return createTripInvite.copy(context, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTripId() {
            return this.tripId;
        }

        @NotNull
        public final CreateTripInvite copy(@NotNull Context context, @NotNull String tripId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            return new CreateTripInvite(context, tripId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreateTripInvite)) {
                return false;
            }
            CreateTripInvite createTripInvite = (CreateTripInvite) other;
            return Intrinsics.m123810e(this.context, createTripInvite.context) && Intrinsics.m123810e(this.tripId, createTripInvite.tripId);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final String getTripId() {
            return this.tripId;
        }

        public int hashCode() {
            return (this.context.hashCode() * 31) + this.tripId.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateTripInvite(context=" + this.context + ", tripId=" + this.tripId + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$NotDefined;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NotDefined implements CommunicationCenterConversationAction {
        public static final int $stable = 0;

        @NotNull
        public static final NotDefined INSTANCE = new NotDefined();

        private NotDefined() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotDefined);
        }

        public int hashCode() {
            return 71484918;
        }

        @NotNull
        public String toString() {
            return "NotDefined";
        }
    }

    /* compiled from: CommunicationCenterConversationAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$TripBoardNavigation;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "Landroid/content/Context;", "context", "", "deeplink", "Las1/c;", "analyticsUiState", "<init>", "(Landroid/content/Context;Ljava/lang/String;Las1/c;)V", "component1", "()Landroid/content/Context;", "component2", "()Ljava/lang/String;", "component3", "()Las1/c;", "copy", "(Landroid/content/Context;Ljava/lang/String;Las1/c;)Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$TripBoardNavigation;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "Ljava/lang/String;", "getDeeplink", "Las1/c;", "getAnalyticsUiState", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TripBoardNavigation implements CommunicationCenterConversationAction {
        public static final int $stable = 8;
        private final AnalyticsUiState analyticsUiState;

        @NotNull
        private final Context context;

        @NotNull
        private final String deeplink;

        public TripBoardNavigation(@NotNull Context context, @NotNull String deeplink, AnalyticsUiState analyticsUiState) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.context = context;
            this.deeplink = deeplink;
            this.analyticsUiState = analyticsUiState;
        }

        public static /* synthetic */ TripBoardNavigation copy$default(TripBoardNavigation tripBoardNavigation, Context context, String str, AnalyticsUiState analyticsUiState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = tripBoardNavigation.context;
            }
            if ((i14 & 2) != 0) {
                str = tripBoardNavigation.deeplink;
            }
            if ((i14 & 4) != 0) {
                analyticsUiState = tripBoardNavigation.analyticsUiState;
            }
            return tripBoardNavigation.copy(context, str, analyticsUiState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        /* renamed from: component3, reason: from getter */
        public final AnalyticsUiState getAnalyticsUiState() {
            return this.analyticsUiState;
        }

        @NotNull
        public final TripBoardNavigation copy(@NotNull Context context, @NotNull String deeplink, AnalyticsUiState analyticsUiState) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            return new TripBoardNavigation(context, deeplink, analyticsUiState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripBoardNavigation)) {
                return false;
            }
            TripBoardNavigation tripBoardNavigation = (TripBoardNavigation) other;
            return Intrinsics.m123810e(this.context, tripBoardNavigation.context) && Intrinsics.m123810e(this.deeplink, tripBoardNavigation.deeplink) && Intrinsics.m123810e(this.analyticsUiState, tripBoardNavigation.analyticsUiState);
        }

        public final AnalyticsUiState getAnalyticsUiState() {
            return this.analyticsUiState;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        public int hashCode() {
            int iHashCode = ((this.context.hashCode() * 31) + this.deeplink.hashCode()) * 31;
            AnalyticsUiState analyticsUiState = this.analyticsUiState;
            return iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripBoardNavigation(context=" + this.context + ", deeplink=" + this.deeplink + ", analyticsUiState=" + this.analyticsUiState + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$ViewBookingDetails;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "Landroid/content/Context;", "context", "", "deeplink", "Las1/c;", "clickAnalytics", "<init>", "(Landroid/content/Context;Ljava/lang/String;Las1/c;)V", "component1", "()Landroid/content/Context;", "component2", "()Ljava/lang/String;", "component3", "()Las1/c;", "copy", "(Landroid/content/Context;Ljava/lang/String;Las1/c;)Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction$ViewBookingDetails;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "Ljava/lang/String;", "getDeeplink", "Las1/c;", "getClickAnalytics", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ViewBookingDetails implements CommunicationCenterConversationAction {
        public static final int $stable = 8;
        private final AnalyticsUiState clickAnalytics;

        @NotNull
        private final Context context;
        private final String deeplink;

        public ViewBookingDetails(@NotNull Context context, String str, AnalyticsUiState analyticsUiState) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.deeplink = str;
            this.clickAnalytics = analyticsUiState;
        }

        public static /* synthetic */ ViewBookingDetails copy$default(ViewBookingDetails viewBookingDetails, Context context, String str, AnalyticsUiState analyticsUiState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = viewBookingDetails.context;
            }
            if ((i14 & 2) != 0) {
                str = viewBookingDetails.deeplink;
            }
            if ((i14 & 4) != 0) {
                analyticsUiState = viewBookingDetails.clickAnalytics;
            }
            return viewBookingDetails.copy(context, str, analyticsUiState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        /* renamed from: component3, reason: from getter */
        public final AnalyticsUiState getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        public final ViewBookingDetails copy(@NotNull Context context, String deeplink, AnalyticsUiState clickAnalytics) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new ViewBookingDetails(context, deeplink, clickAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewBookingDetails)) {
                return false;
            }
            ViewBookingDetails viewBookingDetails = (ViewBookingDetails) other;
            return Intrinsics.m123810e(this.context, viewBookingDetails.context) && Intrinsics.m123810e(this.deeplink, viewBookingDetails.deeplink) && Intrinsics.m123810e(this.clickAnalytics, viewBookingDetails.clickAnalytics);
        }

        public final AnalyticsUiState getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final String getDeeplink() {
            return this.deeplink;
        }

        public int hashCode() {
            int iHashCode = this.context.hashCode() * 31;
            String str = this.deeplink;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            AnalyticsUiState analyticsUiState = this.clickAnalytics;
            return iHashCode2 + (analyticsUiState != null ? analyticsUiState.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewBookingDetails(context=" + this.context + ", deeplink=" + this.deeplink + ", clickAnalytics=" + this.clickAnalytics + ")";
        }
    }
}
