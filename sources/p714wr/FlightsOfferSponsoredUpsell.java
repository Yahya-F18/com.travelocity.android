package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsDialogTriggerFragment;

/* compiled from: FlightsOfferSponsoredUpsell.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001d!%\u001b\u001f#B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001b\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/¨\u00060"}, m122960d2 = {"Lwr/lb;", "Lma/m0;", "Lwr/lb$a;", "badge", "Lwr/lb$b;", "beacons", "Lwr/lb$c;", "details", "Lwr/lb$d;", "expando", "Lwr/lb$e;", "onViewedAnalytics", "Lwr/lb$f;", "sponsoredUpsellAction", "<init>", "(Lwr/lb$a;Lwr/lb$b;Lwr/lb$c;Lwr/lb$d;Lwr/lb$e;Lwr/lb$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/lb$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/lb$a;", "e", "Lwr/lb$b;", "b", "()Lwr/lb$b;", PhoneLaunchActivity.TAG, "Lwr/lb$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/lb$c;", "g", "Lwr/lb$d;", "()Lwr/lb$d;", "h", "Lwr/lb$e;", "()Lwr/lb$e;", "i", "Lwr/lb$f;", "()Lwr/lb$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.lb, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOfferSponsoredUpsell implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Beacons beacons;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Details details;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Expando expando;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final OnViewedAnalytics onViewedAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SponsoredUpsellAction sponsoredUpsellAction;

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/lb$a;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/lb$b;", "", "", "__typename", "Lwr/vd;", "flightsSponsoredTrackingBeacons", "<init>", "(Ljava/lang/String;Lwr/vd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/vd;", "()Lwr/vd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$b, reason: from toString */
    public static final /* data */ class Beacons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons;

        public Beacons(@NotNull String __typename, @NotNull FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSponsoredTrackingBeacons, "flightsSponsoredTrackingBeacons");
            this.__typename = __typename;
            this.flightsSponsoredTrackingBeacons = flightsSponsoredTrackingBeacons;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSponsoredTrackingBeacons getFlightsSponsoredTrackingBeacons() {
            return this.flightsSponsoredTrackingBeacons;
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
            if (!(other instanceof Beacons)) {
                return false;
            }
            Beacons beacons = (Beacons) other;
            return Intrinsics.m123810e(this.__typename, beacons.__typename) && Intrinsics.m123810e(this.flightsSponsoredTrackingBeacons, beacons.flightsSponsoredTrackingBeacons);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSponsoredTrackingBeacons.hashCode();
        }

        @NotNull
        public String toString() {
            return "Beacons(__typename=" + this.__typename + ", flightsSponsoredTrackingBeacons=" + this.flightsSponsoredTrackingBeacons + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/lb$c;", "", "", "__typename", "Lwr/pd;", "flightsSponsoredFareInformation", "<init>", "(Ljava/lang/String;Lwr/pd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/pd;", "()Lwr/pd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$c, reason: from toString */
    public static final /* data */ class Details {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSponsoredFareInformation flightsSponsoredFareInformation;

        public Details(@NotNull String __typename, @NotNull FlightsSponsoredFareInformation flightsSponsoredFareInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSponsoredFareInformation, "flightsSponsoredFareInformation");
            this.__typename = __typename;
            this.flightsSponsoredFareInformation = flightsSponsoredFareInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSponsoredFareInformation getFlightsSponsoredFareInformation() {
            return this.flightsSponsoredFareInformation;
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
            if (!(other instanceof Details)) {
                return false;
            }
            Details details = (Details) other;
            return Intrinsics.m123810e(this.__typename, details.__typename) && Intrinsics.m123810e(this.flightsSponsoredFareInformation, details.flightsSponsoredFareInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSponsoredFareInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Details(__typename=" + this.__typename + ", flightsSponsoredFareInformation=" + this.flightsSponsoredFareInformation + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/lb$d;", "", "", "__typename", "Lwr/tj;", "sponsoredEgdsExpandoLinkFragment", "<init>", "(Ljava/lang/String;Lwr/tj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/tj;", "()Lwr/tj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$d, reason: from toString */
    public static final /* data */ class Expando {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment;

        public Expando(@NotNull String __typename, SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.sponsoredEgdsExpandoLinkFragment = sponsoredEgdsExpandoLinkFragment;
        }

        /* renamed from: a, reason: from getter */
        public final SponsoredEgdsExpandoLinkFragment getSponsoredEgdsExpandoLinkFragment() {
            return this.sponsoredEgdsExpandoLinkFragment;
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
            if (!(other instanceof Expando)) {
                return false;
            }
            Expando expando = (Expando) other;
            return Intrinsics.m123810e(this.__typename, expando.__typename) && Intrinsics.m123810e(this.sponsoredEgdsExpandoLinkFragment, expando.sponsoredEgdsExpandoLinkFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment = this.sponsoredEgdsExpandoLinkFragment;
            return iHashCode + (sponsoredEgdsExpandoLinkFragment == null ? 0 : sponsoredEgdsExpandoLinkFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Expando(__typename=" + this.__typename + ", sponsoredEgdsExpandoLinkFragment=" + this.sponsoredEgdsExpandoLinkFragment + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/lb$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$e, reason: from toString */
    public static final /* data */ class OnViewedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public OnViewedAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof OnViewedAnalytics)) {
                return false;
            }
            OnViewedAnalytics onViewedAnalytics = (OnViewedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, onViewedAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsOfferSponsoredUpsell.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwr/lb$f;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "Llq/j5;", "flightsDialogTriggerFragment", "<init>", "(Ljava/lang/String;Llq/q1;Llq/j5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Llq/q1;", "()Llq/q1;", "Llq/j5;", "()Llq/j5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.lb$f, reason: from toString */
    public static final /* data */ class SponsoredUpsellAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsDialogTriggerFragment flightsDialogTriggerFragment;

        public SponsoredUpsellAction(@NotNull String __typename, FlightsActionButtonFragment flightsActionButtonFragment, FlightsDialogTriggerFragment flightsDialogTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
            this.flightsDialogTriggerFragment = flightsDialogTriggerFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightsDialogTriggerFragment getFlightsDialogTriggerFragment() {
            return this.flightsDialogTriggerFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SponsoredUpsellAction)) {
                return false;
            }
            SponsoredUpsellAction sponsoredUpsellAction = (SponsoredUpsellAction) other;
            return Intrinsics.m123810e(this.__typename, sponsoredUpsellAction.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, sponsoredUpsellAction.flightsActionButtonFragment) && Intrinsics.m123810e(this.flightsDialogTriggerFragment, sponsoredUpsellAction.flightsDialogTriggerFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsActionButtonFragment flightsActionButtonFragment = this.flightsActionButtonFragment;
            int iHashCode2 = (iHashCode + (flightsActionButtonFragment == null ? 0 : flightsActionButtonFragment.hashCode())) * 31;
            FlightsDialogTriggerFragment flightsDialogTriggerFragment = this.flightsDialogTriggerFragment;
            return iHashCode2 + (flightsDialogTriggerFragment != null ? flightsDialogTriggerFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SponsoredUpsellAction(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ", flightsDialogTriggerFragment=" + this.flightsDialogTriggerFragment + ")";
        }
    }

    public FlightsOfferSponsoredUpsell(@NotNull Badge badge, Beacons beacons, @NotNull Details details, @NotNull Expando expando, @NotNull OnViewedAnalytics onViewedAnalytics, @NotNull SponsoredUpsellAction sponsoredUpsellAction) {
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(expando, "expando");
        Intrinsics.checkNotNullParameter(onViewedAnalytics, "onViewedAnalytics");
        Intrinsics.checkNotNullParameter(sponsoredUpsellAction, "sponsoredUpsellAction");
        this.badge = badge;
        this.beacons = beacons;
        this.details = details;
        this.expando = expando;
        this.onViewedAnalytics = onViewedAnalytics;
        this.sponsoredUpsellAction = sponsoredUpsellAction;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final Beacons getBeacons() {
        return this.beacons;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Details getDetails() {
        return this.details;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Expando getExpando() {
        return this.expando;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final OnViewedAnalytics getOnViewedAnalytics() {
        return this.onViewedAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsOfferSponsoredUpsell)) {
            return false;
        }
        FlightsOfferSponsoredUpsell flightsOfferSponsoredUpsell = (FlightsOfferSponsoredUpsell) other;
        return Intrinsics.m123810e(this.badge, flightsOfferSponsoredUpsell.badge) && Intrinsics.m123810e(this.beacons, flightsOfferSponsoredUpsell.beacons) && Intrinsics.m123810e(this.details, flightsOfferSponsoredUpsell.details) && Intrinsics.m123810e(this.expando, flightsOfferSponsoredUpsell.expando) && Intrinsics.m123810e(this.onViewedAnalytics, flightsOfferSponsoredUpsell.onViewedAnalytics) && Intrinsics.m123810e(this.sponsoredUpsellAction, flightsOfferSponsoredUpsell.sponsoredUpsellAction);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SponsoredUpsellAction getSponsoredUpsellAction() {
        return this.sponsoredUpsellAction;
    }

    public int hashCode() {
        int iHashCode = this.badge.hashCode() * 31;
        Beacons beacons = this.beacons;
        return ((((((((iHashCode + (beacons == null ? 0 : beacons.hashCode())) * 31) + this.details.hashCode()) * 31) + this.expando.hashCode()) * 31) + this.onViewedAnalytics.hashCode()) * 31) + this.sponsoredUpsellAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsOfferSponsoredUpsell(badge=" + this.badge + ", beacons=" + this.beacons + ", details=" + this.details + ", expando=" + this.expando + ", onViewedAnalytics=" + this.onViewedAnalytics + ", sponsoredUpsellAction=" + this.sponsoredUpsellAction + ")";
    }
}
