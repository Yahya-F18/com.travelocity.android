package ec0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import t50.TripsUILinkButton;

/* compiled from: TripsLoyaltyOverviewMoreInfoDialog.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0018\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Lec0/a;", "Lma/m0;", "Lec0/a$a;", "analytics", "Lec0/a$b;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "", "primary", "", "secondaries", "Lec0/a$c;", "viewRewardsActivityAction", "<init>", "(Lec0/a$a;Lec0/a$b;Ljava/lang/String;Ljava/util/List;Lec0/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lec0/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lec0/a$a;", "e", "Lec0/a$b;", "b", "()Lec0/a$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lec0/a$c;", "()Lec0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsLoyaltyOverviewMoreInfoDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseButton closeButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewRewardsActivityAction viewRewardsActivityAction;

    /* compiled from: TripsLoyaltyOverviewMoreInfoDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/a$a;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, analytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripsLoyaltyOverviewMoreInfoDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/a$b;", "", "", "__typename", "Lt50/c1;", "tripsUIButton", "<init>", "(Ljava/lang/String;Lt50/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/c1;", "()Lt50/c1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.a$b, reason: from toString */
    public static final /* data */ class CloseButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIButton tripsUIButton;

        public CloseButton(@NotNull String __typename, @NotNull TripsUIButton tripsUIButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIButton, "tripsUIButton");
            this.__typename = __typename;
            this.tripsUIButton = tripsUIButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIButton getTripsUIButton() {
            return this.tripsUIButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloseButton)) {
                return false;
            }
            CloseButton closeButton = (CloseButton) other;
            return Intrinsics.m123810e(this.__typename, closeButton.__typename) && Intrinsics.m123810e(this.tripsUIButton, closeButton.tripsUIButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButton(__typename=" + this.__typename + ", tripsUIButton=" + this.tripsUIButton + ")";
        }
    }

    /* compiled from: TripsLoyaltyOverviewMoreInfoDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lec0/a$c;", "", "", "__typename", "Lt50/j3;", "tripsUILinkButton", "<init>", "(Ljava/lang/String;Lt50/j3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/j3;", "()Lt50/j3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ec0.a$c, reason: from toString */
    public static final /* data */ class ViewRewardsActivityAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUILinkButton tripsUILinkButton;

        public ViewRewardsActivityAction(@NotNull String __typename, @NotNull TripsUILinkButton tripsUILinkButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUILinkButton, "tripsUILinkButton");
            this.__typename = __typename;
            this.tripsUILinkButton = tripsUILinkButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUILinkButton getTripsUILinkButton() {
            return this.tripsUILinkButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewRewardsActivityAction)) {
                return false;
            }
            ViewRewardsActivityAction viewRewardsActivityAction = (ViewRewardsActivityAction) other;
            return Intrinsics.m123810e(this.__typename, viewRewardsActivityAction.__typename) && Intrinsics.m123810e(this.tripsUILinkButton, viewRewardsActivityAction.tripsUILinkButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUILinkButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewRewardsActivityAction(__typename=" + this.__typename + ", tripsUILinkButton=" + this.tripsUILinkButton + ")";
        }
    }

    public TripsLoyaltyOverviewMoreInfoDialog(@NotNull Analytics analytics, @NotNull CloseButton closeButton, @NotNull String primary, List<String> list, @NotNull ViewRewardsActivityAction viewRewardsActivityAction) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(viewRewardsActivityAction, "viewRewardsActivityAction");
        this.analytics = analytics;
        this.closeButton = closeButton;
        this.primary = primary;
        this.secondaries = list;
        this.viewRewardsActivityAction = viewRewardsActivityAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: d */
    public final List<String> m72314d() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ViewRewardsActivityAction getViewRewardsActivityAction() {
        return this.viewRewardsActivityAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsLoyaltyOverviewMoreInfoDialog)) {
            return false;
        }
        TripsLoyaltyOverviewMoreInfoDialog tripsLoyaltyOverviewMoreInfoDialog = (TripsLoyaltyOverviewMoreInfoDialog) other;
        return Intrinsics.m123810e(this.analytics, tripsLoyaltyOverviewMoreInfoDialog.analytics) && Intrinsics.m123810e(this.closeButton, tripsLoyaltyOverviewMoreInfoDialog.closeButton) && Intrinsics.m123810e(this.primary, tripsLoyaltyOverviewMoreInfoDialog.primary) && Intrinsics.m123810e(this.secondaries, tripsLoyaltyOverviewMoreInfoDialog.secondaries) && Intrinsics.m123810e(this.viewRewardsActivityAction, tripsLoyaltyOverviewMoreInfoDialog.viewRewardsActivityAction);
    }

    public int hashCode() {
        int iHashCode = ((((this.analytics.hashCode() * 31) + this.closeButton.hashCode()) * 31) + this.primary.hashCode()) * 31;
        List<String> list = this.secondaries;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.viewRewardsActivityAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsLoyaltyOverviewMoreInfoDialog(analytics=" + this.analytics + ", closeButton=" + this.closeButton + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", viewRewardsActivityAction=" + this.viewRewardsActivityAction + ")";
    }
}
