package g60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x50.TripsUIMenuItem;

/* compiled from: TripsUIItemCardMenuItemPriceAlerts.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lg60/d0;", "Lma/m0;", "Lg60/d0$a;", "analytics", "Lg60/d0$b;", "item", "Lg60/d0$c;", "updateStatePrimer", "<init>", "(Lg60/d0$a;Lg60/d0$b;Lg60/d0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lg60/d0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lg60/d0$a;", "e", "Lg60/d0$b;", "b", "()Lg60/d0$b;", PhoneLaunchActivity.TAG, "Lg60/d0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lg60/d0$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.d0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItemCardMenuItemPriceAlerts implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Item item;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final UpdateStatePrimer updateStatePrimer;

    /* compiled from: TripsUIItemCardMenuItemPriceAlerts.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/d0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.d0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsUIItemCardMenuItemPriceAlerts.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/d0$b;", "", "", "__typename", "Lx50/i;", "tripsUIMenuItem", "<init>", "(Ljava/lang/String;Lx50/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx50/i;", "()Lx50/i;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.d0$b, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIMenuItem tripsUIMenuItem;

        public Item(@NotNull String __typename, @NotNull TripsUIMenuItem tripsUIMenuItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIMenuItem, "tripsUIMenuItem");
            this.__typename = __typename;
            this.tripsUIMenuItem = tripsUIMenuItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIMenuItem getTripsUIMenuItem() {
            return this.tripsUIMenuItem;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.tripsUIMenuItem, item.tripsUIMenuItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIMenuItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", tripsUIMenuItem=" + this.tripsUIMenuItem + ")";
        }
    }

    /* compiled from: TripsUIItemCardMenuItemPriceAlerts.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/d0$c;", "", "", "__typename", "Lg60/w3;", "tripsUIUpdateItemPriceAlertsStatePrimer", "<init>", "(Ljava/lang/String;Lg60/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg60/w3;", "()Lg60/w3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.d0$c, reason: from toString */
    public static final /* data */ class UpdateStatePrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer;

        public UpdateStatePrimer(@NotNull String __typename, @NotNull TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIUpdateItemPriceAlertsStatePrimer, "tripsUIUpdateItemPriceAlertsStatePrimer");
            this.__typename = __typename;
            this.tripsUIUpdateItemPriceAlertsStatePrimer = tripsUIUpdateItemPriceAlertsStatePrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIUpdateItemPriceAlertsStatePrimer getTripsUIUpdateItemPriceAlertsStatePrimer() {
            return this.tripsUIUpdateItemPriceAlertsStatePrimer;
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
            if (!(other instanceof UpdateStatePrimer)) {
                return false;
            }
            UpdateStatePrimer updateStatePrimer = (UpdateStatePrimer) other;
            return Intrinsics.m123810e(this.__typename, updateStatePrimer.__typename) && Intrinsics.m123810e(this.tripsUIUpdateItemPriceAlertsStatePrimer, updateStatePrimer.tripsUIUpdateItemPriceAlertsStatePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIUpdateItemPriceAlertsStatePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateStatePrimer(__typename=" + this.__typename + ", tripsUIUpdateItemPriceAlertsStatePrimer=" + this.tripsUIUpdateItemPriceAlertsStatePrimer + ")";
        }
    }

    public TripsUIItemCardMenuItemPriceAlerts(@NotNull Analytics analytics, @NotNull Item item, @NotNull UpdateStatePrimer updateStatePrimer) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(updateStatePrimer, "updateStatePrimer");
        this.analytics = analytics;
        this.item = item;
        this.updateStatePrimer = updateStatePrimer;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Item getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UpdateStatePrimer getUpdateStatePrimer() {
        return this.updateStatePrimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItemCardMenuItemPriceAlerts)) {
            return false;
        }
        TripsUIItemCardMenuItemPriceAlerts tripsUIItemCardMenuItemPriceAlerts = (TripsUIItemCardMenuItemPriceAlerts) other;
        return Intrinsics.m123810e(this.analytics, tripsUIItemCardMenuItemPriceAlerts.analytics) && Intrinsics.m123810e(this.item, tripsUIItemCardMenuItemPriceAlerts.item) && Intrinsics.m123810e(this.updateStatePrimer, tripsUIItemCardMenuItemPriceAlerts.updateStatePrimer);
    }

    public int hashCode() {
        return (((this.analytics.hashCode() * 31) + this.item.hashCode()) * 31) + this.updateStatePrimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItemCardMenuItemPriceAlerts(analytics=" + this.analytics + ", item=" + this.item + ", updateStatePrimer=" + this.updateStatePrimer + ")";
    }
}
