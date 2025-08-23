package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p211ej.BookingServicingInformationElementFragment;

/* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001c!# \u001aBA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010)¨\u0006*"}, m122960d2 = {"Lre/w7;", "Lma/m0;", "", "Lre/w7$a;", "contents", "Lre/w7$c;", "elements", "Lre/w7$b;", "displayAnalytics", "Lre/w7$e;", "successHeading", "Lre/w7$d;", "footer", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lre/w7$e;Lre/w7$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "getContents$annotations", "()V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "b", "g", "Lre/w7$e;", "()Lre/w7$e;", "h", "Lre/w7$d;", "()Lre/w7$d;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.w7, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingHeadsUpSuccessFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Content> contents;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SuccessHeading successHeading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Footer footer;

    /* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/w7$a;", "", "", "__typename", "Lre/h8;", "bookingServicingInformationCardFragment", "<init>", "(Ljava/lang/String;Lre/h8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/h8;", "()Lre/h8;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.w7$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingInformationCardFragment bookingServicingInformationCardFragment;

        public Content(@NotNull String __typename, @NotNull BookingServicingInformationCardFragment bookingServicingInformationCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingInformationCardFragment, "bookingServicingInformationCardFragment");
            this.__typename = __typename;
            this.bookingServicingInformationCardFragment = bookingServicingInformationCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingInformationCardFragment getBookingServicingInformationCardFragment() {
            return this.bookingServicingInformationCardFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.bookingServicingInformationCardFragment, content.bookingServicingInformationCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingInformationCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", bookingServicingInformationCardFragment=" + this.bookingServicingInformationCardFragment + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/w7$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.w7$b, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/w7$c;", "", "", "__typename", "Lej/q;", "bookingServicingInformationElementFragment", "<init>", "(Ljava/lang/String;Lej/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lej/q;", "()Lej/q;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.w7$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingInformationElementFragment bookingServicingInformationElementFragment;

        public Element(@NotNull String __typename, @NotNull BookingServicingInformationElementFragment bookingServicingInformationElementFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingInformationElementFragment, "bookingServicingInformationElementFragment");
            this.__typename = __typename;
            this.bookingServicingInformationElementFragment = bookingServicingInformationElementFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingInformationElementFragment getBookingServicingInformationElementFragment() {
            return this.bookingServicingInformationElementFragment;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.bookingServicingInformationElementFragment, element.bookingServicingInformationElementFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingInformationElementFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", bookingServicingInformationElementFragment=" + this.bookingServicingInformationElementFragment + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/w7$d;", "", "", "__typename", "Lre/d7;", "bookingServicingFooterFragment", "<init>", "(Ljava/lang/String;Lre/d7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/d7;", "()Lre/d7;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.w7$d, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingFooterFragment bookingServicingFooterFragment;

        public Footer(@NotNull String __typename, @NotNull BookingServicingFooterFragment bookingServicingFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingFooterFragment, "bookingServicingFooterFragment");
            this.__typename = __typename;
            this.bookingServicingFooterFragment = bookingServicingFooterFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingFooterFragment getBookingServicingFooterFragment() {
            return this.bookingServicingFooterFragment;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.bookingServicingFooterFragment, footer.bookingServicingFooterFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingFooterFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", bookingServicingFooterFragment=" + this.bookingServicingFooterFragment + ")";
        }
    }

    /* compiled from: BookingServicingHeadsUpSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/w7$e;", "", "", "__typename", "Lre/j7;", "bookingServicingHeadingFragment", "<init>", "(Ljava/lang/String;Lre/j7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/j7;", "()Lre/j7;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.w7$e, reason: from toString */
    public static final /* data */ class SuccessHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingHeadingFragment bookingServicingHeadingFragment;

        public SuccessHeading(@NotNull String __typename, @NotNull BookingServicingHeadingFragment bookingServicingHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingHeadingFragment, "bookingServicingHeadingFragment");
            this.__typename = __typename;
            this.bookingServicingHeadingFragment = bookingServicingHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingHeadingFragment getBookingServicingHeadingFragment() {
            return this.bookingServicingHeadingFragment;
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
            if (!(other instanceof SuccessHeading)) {
                return false;
            }
            SuccessHeading successHeading = (SuccessHeading) other;
            return Intrinsics.m123810e(this.__typename, successHeading.__typename) && Intrinsics.m123810e(this.bookingServicingHeadingFragment, successHeading.bookingServicingHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessHeading(__typename=" + this.__typename + ", bookingServicingHeadingFragment=" + this.bookingServicingHeadingFragment + ")";
        }
    }

    public BookingServicingHeadsUpSuccessFragment(@NotNull List<Content> contents, @NotNull List<Element> elements, @NotNull List<DisplayAnalytic> displayAnalytics, @NotNull SuccessHeading successHeading, @NotNull Footer footer) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(successHeading, "successHeading");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.contents = contents;
        this.elements = elements;
        this.displayAnalytics = displayAnalytics;
        this.successHeading = successHeading;
        this.footer = footer;
    }

    @NotNull
    /* renamed from: a */
    public final List<Content> m203578a() {
        return this.contents;
    }

    @NotNull
    /* renamed from: b */
    public final List<DisplayAnalytic> m203579b() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Element> m203580c() {
        return this.elements;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SuccessHeading getSuccessHeading() {
        return this.successHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingHeadsUpSuccessFragment)) {
            return false;
        }
        BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment = (BookingServicingHeadsUpSuccessFragment) other;
        return Intrinsics.m123810e(this.contents, bookingServicingHeadsUpSuccessFragment.contents) && Intrinsics.m123810e(this.elements, bookingServicingHeadsUpSuccessFragment.elements) && Intrinsics.m123810e(this.displayAnalytics, bookingServicingHeadsUpSuccessFragment.displayAnalytics) && Intrinsics.m123810e(this.successHeading, bookingServicingHeadsUpSuccessFragment.successHeading) && Intrinsics.m123810e(this.footer, bookingServicingHeadsUpSuccessFragment.footer);
    }

    public int hashCode() {
        return (((((((this.contents.hashCode() * 31) + this.elements.hashCode()) * 31) + this.displayAnalytics.hashCode()) * 31) + this.successHeading.hashCode()) * 31) + this.footer.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingHeadsUpSuccessFragment(contents=" + this.contents + ", elements=" + this.elements + ", displayAnalytics=" + this.displayAnalytics + ", successHeading=" + this.successHeading + ", footer=" + this.footer + ")";
    }
}
