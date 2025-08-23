package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightJourneyDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0007*\u001a\u001e% \u001c\"BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u0012\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010'R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010$\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lwr/w2;", "Lma/m0;", "Lwr/w2$b;", "badge", "", "Lwr/w2$d;", "journeyAmenities", "Lwr/w2$e;", "journeyParts", "Lwr/w2$g;", "trigger", "Lwr/w2$c;", "dialog", "<init>", "(Lwr/w2$b;Ljava/util/List;Ljava/util/List;Lwr/w2$g;Lwr/w2$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwr/w2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwr/w2$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "getJourneyParts$annotations", "()V", "g", "Lwr/w2$g;", "()Lwr/w2$g;", "h", "Lwr/w2$c;", "b", "()Lwr/w2$c;", "getDialog$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.w2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightJourneyDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<JourneyAmenity> journeyAmenities;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneyPart> journeyParts;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Trigger trigger;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Dialog dialog;

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$a;", "", "", "__typename", "Lwr/zd;", "flightsStandardBadgeFragment", "<init>", "(Ljava/lang/String;Lwr/zd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/zd;", "()Lwr/zd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$a, reason: from toString */
    public static final /* data */ class Badge1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardBadgeFragment flightsStandardBadgeFragment;

        public Badge1(@NotNull String __typename, @NotNull FlightsStandardBadgeFragment flightsStandardBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardBadgeFragment, "flightsStandardBadgeFragment");
            this.__typename = __typename;
            this.flightsStandardBadgeFragment = flightsStandardBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardBadgeFragment getFlightsStandardBadgeFragment() {
            return this.flightsStandardBadgeFragment;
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
            if (!(other instanceof Badge1)) {
                return false;
            }
            Badge1 badge1 = (Badge1) other;
            return Intrinsics.m123810e(this.__typename, badge1.__typename) && Intrinsics.m123810e(this.flightsStandardBadgeFragment, badge1.flightsStandardBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge1(__typename=" + this.__typename + ", flightsStandardBadgeFragment=" + this.flightsStandardBadgeFragment + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwr/w2$b;", "", "Lwr/w2$a;", "badge", "Lwr/w2$f;", "link", "<init>", "(Lwr/w2$a;Lwr/w2$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwr/w2$a;", "()Lwr/w2$a;", "b", "Lwr/w2$f;", "()Lwr/w2$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge1 badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Link link;

        public Badge(@NotNull Badge1 badge, Link link) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
            this.link = link;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge1 getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final Link getLink() {
            return this.link;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.badge, badge.badge) && Intrinsics.m123810e(this.link, badge.link);
        }

        public int hashCode() {
            int iHashCode = this.badge.hashCode() * 31;
            Link link = this.link;
            return iHashCode + (link == null ? 0 : link.hashCode());
        }

        @NotNull
        public String toString() {
            return "Badge(badge=" + this.badge + ", link=" + this.link + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$c;", "", "", "__typename", "Lwr/i2;", "flightDetailsDialogFragment", "<init>", "(Ljava/lang/String;Lwr/i2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/i2;", "()Lwr/i2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$c, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightDetailsDialogFragment flightDetailsDialogFragment;

        public Dialog(@NotNull String __typename, @NotNull FlightDetailsDialogFragment flightDetailsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightDetailsDialogFragment, "flightDetailsDialogFragment");
            this.__typename = __typename;
            this.flightDetailsDialogFragment = flightDetailsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightDetailsDialogFragment getFlightDetailsDialogFragment() {
            return this.flightDetailsDialogFragment;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.flightDetailsDialogFragment, dialog.flightDetailsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightDetailsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", flightDetailsDialogFragment=" + this.flightDetailsDialogFragment + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$d;", "", "", "__typename", "Lwr/v8;", "flightsIconAndLabelFragment", "<init>", "(Ljava/lang/String;Lwr/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/v8;", "()Lwr/v8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$d, reason: from toString */
    public static final /* data */ class JourneyAmenity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconAndLabelFragment flightsIconAndLabelFragment;

        public JourneyAmenity(@NotNull String __typename, @NotNull FlightsIconAndLabelFragment flightsIconAndLabelFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconAndLabelFragment, "flightsIconAndLabelFragment");
            this.__typename = __typename;
            this.flightsIconAndLabelFragment = flightsIconAndLabelFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconAndLabelFragment getFlightsIconAndLabelFragment() {
            return this.flightsIconAndLabelFragment;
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
            if (!(other instanceof JourneyAmenity)) {
                return false;
            }
            JourneyAmenity journeyAmenity = (JourneyAmenity) other;
            return Intrinsics.m123810e(this.__typename, journeyAmenity.__typename) && Intrinsics.m123810e(this.flightsIconAndLabelFragment, journeyAmenity.flightsIconAndLabelFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconAndLabelFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyAmenity(__typename=" + this.__typename + ", flightsIconAndLabelFragment=" + this.flightsIconAndLabelFragment + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$e;", "", "", "__typename", "Lwr/p9;", "flightsJourneySectionsFragment", "<init>", "(Ljava/lang/String;Lwr/p9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/p9;", "()Lwr/p9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$e, reason: from toString */
    public static final /* data */ class JourneyPart {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySectionsFragment flightsJourneySectionsFragment;

        public JourneyPart(@NotNull String __typename, @NotNull FlightsJourneySectionsFragment flightsJourneySectionsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySectionsFragment, "flightsJourneySectionsFragment");
            this.__typename = __typename;
            this.flightsJourneySectionsFragment = flightsJourneySectionsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySectionsFragment getFlightsJourneySectionsFragment() {
            return this.flightsJourneySectionsFragment;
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
            if (!(other instanceof JourneyPart)) {
                return false;
            }
            JourneyPart journeyPart = (JourneyPart) other;
            return Intrinsics.m123810e(this.__typename, journeyPart.__typename) && Intrinsics.m123810e(this.flightsJourneySectionsFragment, journeyPart.flightsJourneySectionsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySectionsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyPart(__typename=" + this.__typename + ", flightsJourneySectionsFragment=" + this.flightsJourneySectionsFragment + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$f;", "", "", "__typename", "Lwr/ye;", "flightsStandardLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ye;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ye;", "()Lwr/ye;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$f, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsStandardLinkFragment flightsStandardLinkFragment;

        public Link(@NotNull String __typename, @NotNull FlightsStandardLinkFragment flightsStandardLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsStandardLinkFragment, "flightsStandardLinkFragment");
            this.__typename = __typename;
            this.flightsStandardLinkFragment = flightsStandardLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsStandardLinkFragment getFlightsStandardLinkFragment() {
            return this.flightsStandardLinkFragment;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.flightsStandardLinkFragment, link.flightsStandardLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsStandardLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", flightsStandardLinkFragment=" + this.flightsStandardLinkFragment + ")";
        }
    }

    /* compiled from: FlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwr/w2$g;", "", "", "__typename", "Lwr/i7;", "flightsExperienceDialogTriggerFragment", "<init>", "(Ljava/lang/String;Lwr/i7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/i7;", "()Lwr/i7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wr.w2$g, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;

        public Trigger(@NotNull String __typename, @NotNull FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsExperienceDialogTriggerFragment, "flightsExperienceDialogTriggerFragment");
            this.__typename = __typename;
            this.flightsExperienceDialogTriggerFragment = flightsExperienceDialogTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsExperienceDialogTriggerFragment getFlightsExperienceDialogTriggerFragment() {
            return this.flightsExperienceDialogTriggerFragment;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.flightsExperienceDialogTriggerFragment, trigger.flightsExperienceDialogTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsExperienceDialogTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", flightsExperienceDialogTriggerFragment=" + this.flightsExperienceDialogTriggerFragment + ")";
        }
    }

    public FlightJourneyDetailsFragment(Badge badge, List<JourneyAmenity> list, @NotNull List<JourneyPart> journeyParts, Trigger trigger, Dialog dialog) {
        Intrinsics.checkNotNullParameter(journeyParts, "journeyParts");
        this.badge = badge;
        this.journeyAmenities = list;
        this.journeyParts = journeyParts;
        this.trigger = trigger;
        this.dialog = dialog;
    }

    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    /* renamed from: c */
    public final List<JourneyAmenity> m255375c() {
        return this.journeyAmenities;
    }

    @NotNull
    /* renamed from: d */
    public final List<JourneyPart> m255376d() {
        return this.journeyParts;
    }

    /* renamed from: e, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightJourneyDetailsFragment)) {
            return false;
        }
        FlightJourneyDetailsFragment flightJourneyDetailsFragment = (FlightJourneyDetailsFragment) other;
        return Intrinsics.m123810e(this.badge, flightJourneyDetailsFragment.badge) && Intrinsics.m123810e(this.journeyAmenities, flightJourneyDetailsFragment.journeyAmenities) && Intrinsics.m123810e(this.journeyParts, flightJourneyDetailsFragment.journeyParts) && Intrinsics.m123810e(this.trigger, flightJourneyDetailsFragment.trigger) && Intrinsics.m123810e(this.dialog, flightJourneyDetailsFragment.dialog);
    }

    public int hashCode() {
        Badge badge = this.badge;
        int iHashCode = (badge == null ? 0 : badge.hashCode()) * 31;
        List<JourneyAmenity> list = this.journeyAmenities;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.journeyParts.hashCode()) * 31;
        Trigger trigger = this.trigger;
        int iHashCode3 = (iHashCode2 + (trigger == null ? 0 : trigger.hashCode())) * 31;
        Dialog dialog = this.dialog;
        return iHashCode3 + (dialog != null ? dialog.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightJourneyDetailsFragment(badge=" + this.badge + ", journeyAmenities=" + this.journeyAmenities + ", journeyParts=" + this.journeyParts + ", trigger=" + this.trigger + ", dialog=" + this.dialog + ")";
    }
}
