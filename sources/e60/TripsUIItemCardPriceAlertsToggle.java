package e60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g60.TripsUIUpdateItemPriceAlertsStatePrimer;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItemCardPriceAlertsToggle.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u001b\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Le60/u2;", "Lma/m0;", "Le60/u2$a;", "analytics", "Le60/u2$b;", "primer", "Le60/u2$c;", "toggle", "<init>", "(Le60/u2$a;Le60/u2$b;Le60/u2$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le60/u2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le60/u2$a;", "e", "Le60/u2$b;", "b", "()Le60/u2$b;", PhoneLaunchActivity.TAG, "Le60/u2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le60/u2$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.u2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItemCardPriceAlertsToggle implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primer primer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toggle toggle;

    /* compiled from: TripsUIItemCardPriceAlertsToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/u2$a;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.u2$a, reason: from toString */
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

    /* compiled from: TripsUIItemCardPriceAlertsToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/u2$b;", "", "", "__typename", "Lg60/w3;", "tripsUIUpdateItemPriceAlertsStatePrimer", "<init>", "(Ljava/lang/String;Lg60/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg60/w3;", "()Lg60/w3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.u2$b, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer;

        public Primer(@NotNull String __typename, @NotNull TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer) {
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
            if (!(other instanceof Primer)) {
                return false;
            }
            Primer primer = (Primer) other;
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.tripsUIUpdateItemPriceAlertsStatePrimer, primer.tripsUIUpdateItemPriceAlertsStatePrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIUpdateItemPriceAlertsStatePrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", tripsUIUpdateItemPriceAlertsStatePrimer=" + this.tripsUIUpdateItemPriceAlertsStatePrimer + ")";
        }
    }

    /* compiled from: TripsUIItemCardPriceAlertsToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le60/u2$c;", "", "", "__typename", "Le60/d3;", "tripsUIPriceAlertsIconToggle", "<init>", "(Ljava/lang/String;Le60/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le60/d3;", "()Le60/d3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e60.u2$c, reason: from toString */
    public static final /* data */ class Toggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPriceAlertsIconToggle tripsUIPriceAlertsIconToggle;

        public Toggle(@NotNull String __typename, @NotNull TripsUIPriceAlertsIconToggle tripsUIPriceAlertsIconToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPriceAlertsIconToggle, "tripsUIPriceAlertsIconToggle");
            this.__typename = __typename;
            this.tripsUIPriceAlertsIconToggle = tripsUIPriceAlertsIconToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIPriceAlertsIconToggle getTripsUIPriceAlertsIconToggle() {
            return this.tripsUIPriceAlertsIconToggle;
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
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return Intrinsics.m123810e(this.__typename, toggle.__typename) && Intrinsics.m123810e(this.tripsUIPriceAlertsIconToggle, toggle.tripsUIPriceAlertsIconToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPriceAlertsIconToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toggle(__typename=" + this.__typename + ", tripsUIPriceAlertsIconToggle=" + this.tripsUIPriceAlertsIconToggle + ")";
        }
    }

    public TripsUIItemCardPriceAlertsToggle(@NotNull Analytics analytics, @NotNull Primer primer, @NotNull Toggle toggle) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        this.analytics = analytics;
        this.primer = primer;
        this.toggle = toggle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Primer getPrimer() {
        return this.primer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Toggle getToggle() {
        return this.toggle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItemCardPriceAlertsToggle)) {
            return false;
        }
        TripsUIItemCardPriceAlertsToggle tripsUIItemCardPriceAlertsToggle = (TripsUIItemCardPriceAlertsToggle) other;
        return Intrinsics.m123810e(this.analytics, tripsUIItemCardPriceAlertsToggle.analytics) && Intrinsics.m123810e(this.primer, tripsUIItemCardPriceAlertsToggle.primer) && Intrinsics.m123810e(this.toggle, tripsUIItemCardPriceAlertsToggle.toggle);
    }

    public int hashCode() {
        return (((this.analytics.hashCode() * 31) + this.primer.hashCode()) * 31) + this.toggle.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItemCardPriceAlertsToggle(analytics=" + this.analytics + ", primer=" + this.primer + ", toggle=" + this.toggle + ")";
    }
}
