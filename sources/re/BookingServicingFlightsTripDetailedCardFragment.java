package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightsTripDetailedCardFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lre/r6;", "Lma/m0;", "Lre/r6$b;", "tripDetailedCardAnalytics", "", "Lre/r6$a;", "sections", "<init>", "(Lre/r6$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/r6$b;", "b", "()Lre/r6$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.r6, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingFlightsTripDetailedCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripDetailedCardAnalytics tripDetailedCardAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Section> sections;

    /* compiled from: BookingServicingFlightsTripDetailedCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/r6$a;", "", "", "__typename", "Lre/l6;", "bookingServicingFlightsDetailedCardSectionFragment", "<init>", "(Ljava/lang/String;Lre/l6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/l6;", "()Lre/l6;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.r6$a, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingFlightsDetailedCardSectionFragment bookingServicingFlightsDetailedCardSectionFragment;

        public Section(@NotNull String __typename, @NotNull BookingServicingFlightsDetailedCardSectionFragment bookingServicingFlightsDetailedCardSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingFlightsDetailedCardSectionFragment, "bookingServicingFlightsDetailedCardSectionFragment");
            this.__typename = __typename;
            this.bookingServicingFlightsDetailedCardSectionFragment = bookingServicingFlightsDetailedCardSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingFlightsDetailedCardSectionFragment getBookingServicingFlightsDetailedCardSectionFragment() {
            return this.bookingServicingFlightsDetailedCardSectionFragment;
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
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.bookingServicingFlightsDetailedCardSectionFragment, section.bookingServicingFlightsDetailedCardSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingFlightsDetailedCardSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", bookingServicingFlightsDetailedCardSectionFragment=" + this.bookingServicingFlightsDetailedCardSectionFragment + ")";
        }
    }

    /* compiled from: BookingServicingFlightsTripDetailedCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/r6$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.r6$b, reason: from toString */
    public static final /* data */ class TripDetailedCardAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public TripDetailedCardAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof TripDetailedCardAnalytics)) {
                return false;
            }
            TripDetailedCardAnalytics tripDetailedCardAnalytics = (TripDetailedCardAnalytics) other;
            return Intrinsics.m123810e(this.__typename, tripDetailedCardAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, tripDetailedCardAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripDetailedCardAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public BookingServicingFlightsTripDetailedCardFragment(TripDetailedCardAnalytics tripDetailedCardAnalytics, @NotNull List<Section> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.tripDetailedCardAnalytics = tripDetailedCardAnalytics;
        this.sections = sections;
    }

    @NotNull
    /* renamed from: a */
    public final List<Section> m202623a() {
        return this.sections;
    }

    /* renamed from: b, reason: from getter */
    public final TripDetailedCardAnalytics getTripDetailedCardAnalytics() {
        return this.tripDetailedCardAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingFlightsTripDetailedCardFragment)) {
            return false;
        }
        BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment = (BookingServicingFlightsTripDetailedCardFragment) other;
        return Intrinsics.m123810e(this.tripDetailedCardAnalytics, bookingServicingFlightsTripDetailedCardFragment.tripDetailedCardAnalytics) && Intrinsics.m123810e(this.sections, bookingServicingFlightsTripDetailedCardFragment.sections);
    }

    public int hashCode() {
        TripDetailedCardAnalytics tripDetailedCardAnalytics = this.tripDetailedCardAnalytics;
        return ((tripDetailedCardAnalytics == null ? 0 : tripDetailedCardAnalytics.hashCode()) * 31) + this.sections.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightsTripDetailedCardFragment(tripDetailedCardAnalytics=" + this.tripDetailedCardAnalytics + ", sections=" + this.sections + ")";
    }
}
