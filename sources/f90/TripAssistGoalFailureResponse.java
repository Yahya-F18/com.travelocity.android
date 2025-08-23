package f90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripAssistGoalFailureResponse.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001aB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m122960d2 = {"Lf90/a;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lf90/a$a;", "impressionAnalytics", "primary", "Lf90/a$b;", "refreshButton", "<init>", "(Ljava/lang/String;Lf90/a$a;Ljava/lang/String;Lf90/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lf90/a$a;", "b", "()Lf90/a$a;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lf90/a$b;", "()Lf90/a$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripAssistGoalFailureResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final RefreshButton refreshButton;

    /* compiled from: TripAssistGoalFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lf90/a$a;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f90.a$a, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripAssistGoalFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lf90/a$b;", "", "", "__typename", "Lf90/n;", "tripsUIRefreshAction", "<init>", "(Ljava/lang/String;Lf90/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf90/n;", "()Lf90/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f90.a$b, reason: from toString */
    public static final /* data */ class RefreshButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIRefreshAction tripsUIRefreshAction;

        public RefreshButton(@NotNull String __typename, @NotNull TripsUIRefreshAction tripsUIRefreshAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIRefreshAction, "tripsUIRefreshAction");
            this.__typename = __typename;
            this.tripsUIRefreshAction = tripsUIRefreshAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIRefreshAction getTripsUIRefreshAction() {
            return this.tripsUIRefreshAction;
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
            if (!(other instanceof RefreshButton)) {
                return false;
            }
            RefreshButton refreshButton = (RefreshButton) other;
            return Intrinsics.m123810e(this.__typename, refreshButton.__typename) && Intrinsics.m123810e(this.tripsUIRefreshAction, refreshButton.tripsUIRefreshAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIRefreshAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "RefreshButton(__typename=" + this.__typename + ", tripsUIRefreshAction=" + this.tripsUIRefreshAction + ")";
        }
    }

    public TripAssistGoalFailureResponse(@NotNull String accessibility, @NotNull ImpressionAnalytics impressionAnalytics, @NotNull String primary, @NotNull RefreshButton refreshButton) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
        this.accessibility = accessibility;
        this.impressionAnalytics = impressionAnalytics;
        this.primary = primary;
        this.refreshButton = refreshButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final RefreshButton getRefreshButton() {
        return this.refreshButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripAssistGoalFailureResponse)) {
            return false;
        }
        TripAssistGoalFailureResponse tripAssistGoalFailureResponse = (TripAssistGoalFailureResponse) other;
        return Intrinsics.m123810e(this.accessibility, tripAssistGoalFailureResponse.accessibility) && Intrinsics.m123810e(this.impressionAnalytics, tripAssistGoalFailureResponse.impressionAnalytics) && Intrinsics.m123810e(this.primary, tripAssistGoalFailureResponse.primary) && Intrinsics.m123810e(this.refreshButton, tripAssistGoalFailureResponse.refreshButton);
    }

    public int hashCode() {
        return (((((this.accessibility.hashCode() * 31) + this.impressionAnalytics.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.refreshButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripAssistGoalFailureResponse(accessibility=" + this.accessibility + ", impressionAnalytics=" + this.impressionAnalytics + ", primary=" + this.primary + ", refreshButton=" + this.refreshButton + ")";
    }
}
