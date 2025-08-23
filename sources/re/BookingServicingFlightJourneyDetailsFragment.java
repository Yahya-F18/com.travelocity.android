package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsIconAndLabelFragment;
import p714wr.FlightsJourneySectionFragment;
import p714wr.FlightsStandardBadgeFragment;
import p714wr.FlightsStandardLinkFragment;

/* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c\u001f\u0016\u0018\u001aB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, m122960d2 = {"Lre/h5;", "Lma/m0;", "Lre/h5$b;", "badge", "", "Lre/h5$c;", "journeyAmenities", "Lre/h5$d;", "journeySections", "<init>", "(Lre/h5$b;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/h5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/h5$b;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.h5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingFlightJourneyDetailsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<JourneyAmenity> journeyAmenities;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<JourneySection> journeySections;

    /* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/h5$a;", "", "", "__typename", "Lwr/zd;", "flightsStandardBadgeFragment", "<init>", "(Ljava/lang/String;Lwr/zd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/zd;", "()Lwr/zd;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.h5$a, reason: from toString */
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

    /* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/h5$b;", "", "Lre/h5$a;", "badge", "Lre/h5$e;", "link", "<init>", "(Lre/h5$a;Lre/h5$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/h5$a;", "()Lre/h5$a;", "b", "Lre/h5$e;", "()Lre/h5$e;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.h5$b, reason: from toString */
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

    /* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/h5$c;", "", "", "__typename", "Lwr/v8;", "flightsIconAndLabelFragment", "<init>", "(Ljava/lang/String;Lwr/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/v8;", "()Lwr/v8;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.h5$c, reason: from toString */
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

    /* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/h5$d;", "", "", "__typename", "Lwr/m9;", "flightsJourneySectionFragment", "<init>", "(Ljava/lang/String;Lwr/m9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/m9;", "()Lwr/m9;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.h5$d, reason: from toString */
    public static final /* data */ class JourneySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySectionFragment flightsJourneySectionFragment;

        public JourneySection(@NotNull String __typename, @NotNull FlightsJourneySectionFragment flightsJourneySectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySectionFragment, "flightsJourneySectionFragment");
            this.__typename = __typename;
            this.flightsJourneySectionFragment = flightsJourneySectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySectionFragment getFlightsJourneySectionFragment() {
            return this.flightsJourneySectionFragment;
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
            if (!(other instanceof JourneySection)) {
                return false;
            }
            JourneySection journeySection = (JourneySection) other;
            return Intrinsics.m123810e(this.__typename, journeySection.__typename) && Intrinsics.m123810e(this.flightsJourneySectionFragment, journeySection.flightsJourneySectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySection(__typename=" + this.__typename + ", flightsJourneySectionFragment=" + this.flightsJourneySectionFragment + ")";
        }
    }

    /* compiled from: BookingServicingFlightJourneyDetailsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/h5$e;", "", "", "__typename", "Lwr/ye;", "flightsStandardLinkFragment", "<init>", "(Ljava/lang/String;Lwr/ye;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/ye;", "()Lwr/ye;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.h5$e, reason: from toString */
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

    public BookingServicingFlightJourneyDetailsFragment(Badge badge, List<JourneyAmenity> list, @NotNull List<JourneySection> journeySections) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        this.badge = badge;
        this.journeyAmenities = list;
        this.journeySections = journeySections;
    }

    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b */
    public final List<JourneyAmenity> m200650b() {
        return this.journeyAmenities;
    }

    @NotNull
    /* renamed from: c */
    public final List<JourneySection> m200651c() {
        return this.journeySections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingFlightJourneyDetailsFragment)) {
            return false;
        }
        BookingServicingFlightJourneyDetailsFragment bookingServicingFlightJourneyDetailsFragment = (BookingServicingFlightJourneyDetailsFragment) other;
        return Intrinsics.m123810e(this.badge, bookingServicingFlightJourneyDetailsFragment.badge) && Intrinsics.m123810e(this.journeyAmenities, bookingServicingFlightJourneyDetailsFragment.journeyAmenities) && Intrinsics.m123810e(this.journeySections, bookingServicingFlightJourneyDetailsFragment.journeySections);
    }

    public int hashCode() {
        Badge badge = this.badge;
        int iHashCode = (badge == null ? 0 : badge.hashCode()) * 31;
        List<JourneyAmenity> list = this.journeyAmenities;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.journeySections.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightJourneyDetailsFragment(badge=" + this.badge + ", journeyAmenities=" + this.journeyAmenities + ", journeySections=" + this.journeySections + ")";
    }
}
