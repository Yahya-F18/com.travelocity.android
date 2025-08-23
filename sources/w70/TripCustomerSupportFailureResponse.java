package w70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import f90.TripsUIRefreshAction;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDivider;

/* compiled from: TripCustomerSupportFailureResponse.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003 $\u001aB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lw70/e;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "customerSupportAccessibility", "Lw70/e$c;", "refreshButton", "Lw70/e$b;", "impressionAnalytics", "Lw70/e$a;", TabsElement.JSON_PROPERTY_DIVIDER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lw70/e$c;Lw70/e$b;Lw70/e$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lw70/e$c;", "()Lw70/e$c;", "g", "Lw70/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lw70/e$b;", "h", "Lw70/e$a;", "b", "()Lw70/e$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w70.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripCustomerSupportFailureResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String customerSupportAccessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final RefreshButton refreshButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Divider divider;

    /* compiled from: TripCustomerSupportFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lw70/e$a;", "", "", "__typename", "Lt50/p2;", "tripsUIDivider", "<init>", "(Ljava/lang/String;Lt50/p2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/p2;", "()Lt50/p2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w70.e$a, reason: from toString */
    public static final /* data */ class Divider {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDivider tripsUIDivider;

        public Divider(@NotNull String __typename, @NotNull TripsUIDivider tripsUIDivider) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDivider, "tripsUIDivider");
            this.__typename = __typename;
            this.tripsUIDivider = tripsUIDivider;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDivider getTripsUIDivider() {
            return this.tripsUIDivider;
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
            if (!(other instanceof Divider)) {
                return false;
            }
            Divider divider = (Divider) other;
            return Intrinsics.m123810e(this.__typename, divider.__typename) && Intrinsics.m123810e(this.tripsUIDivider, divider.tripsUIDivider);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDivider.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(__typename=" + this.__typename + ", tripsUIDivider=" + this.tripsUIDivider + ")";
        }
    }

    /* compiled from: TripCustomerSupportFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lw70/e$b;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w70.e$b, reason: from toString */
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

    /* compiled from: TripCustomerSupportFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lw70/e$c;", "", "", "__typename", "Lf90/n;", "tripsUIRefreshAction", "<init>", "(Ljava/lang/String;Lf90/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf90/n;", "()Lf90/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w70.e$c, reason: from toString */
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

    public TripCustomerSupportFailureResponse(@NotNull String text, String str, @NotNull RefreshButton refreshButton, @NotNull ImpressionAnalytics impressionAnalytics, Divider divider) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(refreshButton, "refreshButton");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.text = text;
        this.customerSupportAccessibility = str;
        this.refreshButton = refreshButton;
        this.impressionAnalytics = impressionAnalytics;
        this.divider = divider;
    }

    /* renamed from: a, reason: from getter */
    public final String getCustomerSupportAccessibility() {
        return this.customerSupportAccessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Divider getDivider() {
        return this.divider;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final RefreshButton getRefreshButton() {
        return this.refreshButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCustomerSupportFailureResponse)) {
            return false;
        }
        TripCustomerSupportFailureResponse tripCustomerSupportFailureResponse = (TripCustomerSupportFailureResponse) other;
        return Intrinsics.m123810e(this.text, tripCustomerSupportFailureResponse.text) && Intrinsics.m123810e(this.customerSupportAccessibility, tripCustomerSupportFailureResponse.customerSupportAccessibility) && Intrinsics.m123810e(this.refreshButton, tripCustomerSupportFailureResponse.refreshButton) && Intrinsics.m123810e(this.impressionAnalytics, tripCustomerSupportFailureResponse.impressionAnalytics) && Intrinsics.m123810e(this.divider, tripCustomerSupportFailureResponse.divider);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.customerSupportAccessibility;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.refreshButton.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31;
        Divider divider = this.divider;
        return iHashCode2 + (divider != null ? divider.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripCustomerSupportFailureResponse(text=" + this.text + ", customerSupportAccessibility=" + this.customerSupportAccessibility + ", refreshButton=" + this.refreshButton + ", impressionAnalytics=" + this.impressionAnalytics + ", divider=" + this.divider + ")";
    }
}
