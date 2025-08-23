package v80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUILocationSelectorGroup.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0019\u001d!\u0017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Lv80/k;", "Lma/m0;", "Lv80/k$a;", "analytics", "Lv80/k$b;", "dropoffLocationSelector", "Lv80/k$c;", "pickupLocationSelector", "Lv80/k$d;", "swapperButton", "<init>", "(Lv80/k$a;Lv80/k$b;Lv80/k$c;Lv80/k$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lv80/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv80/k$a;", "e", "Lv80/k$b;", "b", "()Lv80/k$b;", PhoneLaunchActivity.TAG, "Lv80/k$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv80/k$c;", "g", "Lv80/k$d;", "()Lv80/k$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v80.k, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUILocationSelectorGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DropoffLocationSelector dropoffLocationSelector;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final PickupLocationSelector pickupLocationSelector;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SwapperButton swapperButton;

    /* compiled from: TripsUILocationSelectorGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/k$a;", "", "", "__typename", "Lv80/q;", "tripsUISearchLocationAnalytics", "<init>", "(Ljava/lang/String;Lv80/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv80/q;", "()Lv80/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.k$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISearchLocationAnalytics tripsUISearchLocationAnalytics;

        public Analytics(@NotNull String __typename, @NotNull TripsUISearchLocationAnalytics tripsUISearchLocationAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISearchLocationAnalytics, "tripsUISearchLocationAnalytics");
            this.__typename = __typename;
            this.tripsUISearchLocationAnalytics = tripsUISearchLocationAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISearchLocationAnalytics getTripsUISearchLocationAnalytics() {
            return this.tripsUISearchLocationAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.tripsUISearchLocationAnalytics, analytics.tripsUISearchLocationAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISearchLocationAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", tripsUISearchLocationAnalytics=" + this.tripsUISearchLocationAnalytics + ")";
        }
    }

    /* compiled from: TripsUILocationSelectorGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/k$b;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a;", "()Ln10/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.k$b, reason: from toString */
    public static final /* data */ class DropoffLocationSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public DropoffLocationSelector(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof DropoffLocationSelector)) {
                return false;
            }
            DropoffLocationSelector dropoffLocationSelector = (DropoffLocationSelector) other;
            return Intrinsics.m123810e(this.__typename, dropoffLocationSelector.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, dropoffLocationSelector.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "DropoffLocationSelector(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: TripsUILocationSelectorGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/k$c;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/a;", "()Ln10/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.k$c, reason: from toString */
    public static final /* data */ class PickupLocationSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public PickupLocationSelector(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof PickupLocationSelector)) {
                return false;
            }
            PickupLocationSelector pickupLocationSelector = (PickupLocationSelector) other;
            return Intrinsics.m123810e(this.__typename, pickupLocationSelector.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, pickupLocationSelector.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickupLocationSelector(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: TripsUILocationSelectorGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lv80/k$d;", "", "", "__typename", "Lv80/h;", "tripsUIInputSwapper", "<init>", "(Ljava/lang/String;Lv80/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lv80/h;", "()Lv80/h;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v80.k$d, reason: from toString */
    public static final /* data */ class SwapperButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIInputSwapper tripsUIInputSwapper;

        public SwapperButton(@NotNull String __typename, @NotNull TripsUIInputSwapper tripsUIInputSwapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIInputSwapper, "tripsUIInputSwapper");
            this.__typename = __typename;
            this.tripsUIInputSwapper = tripsUIInputSwapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIInputSwapper getTripsUIInputSwapper() {
            return this.tripsUIInputSwapper;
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
            if (!(other instanceof SwapperButton)) {
                return false;
            }
            SwapperButton swapperButton = (SwapperButton) other;
            return Intrinsics.m123810e(this.__typename, swapperButton.__typename) && Intrinsics.m123810e(this.tripsUIInputSwapper, swapperButton.tripsUIInputSwapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIInputSwapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "SwapperButton(__typename=" + this.__typename + ", tripsUIInputSwapper=" + this.tripsUIInputSwapper + ")";
        }
    }

    public TripsUILocationSelectorGroup(@NotNull Analytics analytics, @NotNull DropoffLocationSelector dropoffLocationSelector, @NotNull PickupLocationSelector pickupLocationSelector, @NotNull SwapperButton swapperButton) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(dropoffLocationSelector, "dropoffLocationSelector");
        Intrinsics.checkNotNullParameter(pickupLocationSelector, "pickupLocationSelector");
        Intrinsics.checkNotNullParameter(swapperButton, "swapperButton");
        this.analytics = analytics;
        this.dropoffLocationSelector = dropoffLocationSelector;
        this.pickupLocationSelector = pickupLocationSelector;
        this.swapperButton = swapperButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DropoffLocationSelector getDropoffLocationSelector() {
        return this.dropoffLocationSelector;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PickupLocationSelector getPickupLocationSelector() {
        return this.pickupLocationSelector;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SwapperButton getSwapperButton() {
        return this.swapperButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUILocationSelectorGroup)) {
            return false;
        }
        TripsUILocationSelectorGroup tripsUILocationSelectorGroup = (TripsUILocationSelectorGroup) other;
        return Intrinsics.m123810e(this.analytics, tripsUILocationSelectorGroup.analytics) && Intrinsics.m123810e(this.dropoffLocationSelector, tripsUILocationSelectorGroup.dropoffLocationSelector) && Intrinsics.m123810e(this.pickupLocationSelector, tripsUILocationSelectorGroup.pickupLocationSelector) && Intrinsics.m123810e(this.swapperButton, tripsUILocationSelectorGroup.swapperButton);
    }

    public int hashCode() {
        return (((((this.analytics.hashCode() * 31) + this.dropoffLocationSelector.hashCode()) * 31) + this.pickupLocationSelector.hashCode()) * 31) + this.swapperButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUILocationSelectorGroup(analytics=" + this.analytics + ", dropoffLocationSelector=" + this.dropoffLocationSelector + ", pickupLocationSelector=" + this.pickupLocationSelector + ", swapperButton=" + this.swapperButton + ")";
    }
}
