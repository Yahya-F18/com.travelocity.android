package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\"&*, $(Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b \u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b0\u0010\u0017R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b$\u0010'R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b(\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b,\u00108¨\u00069"}, m122960d2 = {"Lre/c2;", "Lma/m0;", "Lre/c2$a;", "banner", "", "Lre/c2$b;", "cards", "Lre/c2$c;", "criteria", "Lre/c2$g;", "successDisplayAnalytics", "", "heading", "subheading", "Lre/c2$d;", "overlayContent", "Lre/c2$e;", "overlayTrigger", "Lre/c2$f;", "shoppingJoinListContainer", "<init>", "(Lre/c2$a;Ljava/util/List;Lre/c2$c;Lre/c2$g;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lre/c2$e;Lre/c2$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/c2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/c2$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lre/c2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/c2$c;", "g", "Lre/c2$g;", "i", "()Lre/c2$g;", "h", "Ljava/lang/String;", "j", "k", "Lre/c2$e;", "()Lre/c2$e;", "l", "Lre/c2$f;", "()Lre/c2$f;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.c2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingChangeLodgingSuccessFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Banner banner;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Card> cards;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Criteria criteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SuccessDisplayAnalytics successDisplayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String subheading;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<OverlayContent> overlayContent;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final OverlayTrigger overlayTrigger;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$a;", "", "", "__typename", "Lre/i9;", "bookingServicingMessagingElementFragment", "<init>", "(Ljava/lang/String;Lre/i9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/i9;", "()Lre/i9;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$a, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingMessagingElementFragment bookingServicingMessagingElementFragment;

        public Banner(@NotNull String __typename, @NotNull BookingServicingMessagingElementFragment bookingServicingMessagingElementFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingMessagingElementFragment, "bookingServicingMessagingElementFragment");
            this.__typename = __typename;
            this.bookingServicingMessagingElementFragment = bookingServicingMessagingElementFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingMessagingElementFragment getBookingServicingMessagingElementFragment() {
            return this.bookingServicingMessagingElementFragment;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.bookingServicingMessagingElementFragment, banner.bookingServicingMessagingElementFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingMessagingElementFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", bookingServicingMessagingElementFragment=" + this.bookingServicingMessagingElementFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$b;", "", "", "__typename", "Lre/q1;", "bookingServicingCardFragment", "<init>", "(Ljava/lang/String;Lre/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/q1;", "()Lre/q1;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingCardFragment bookingServicingCardFragment;

        public Card(@NotNull String __typename, @NotNull BookingServicingCardFragment bookingServicingCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingCardFragment, "bookingServicingCardFragment");
            this.__typename = __typename;
            this.bookingServicingCardFragment = bookingServicingCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingCardFragment getBookingServicingCardFragment() {
            return this.bookingServicingCardFragment;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.bookingServicingCardFragment, card.bookingServicingCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", bookingServicingCardFragment=" + this.bookingServicingCardFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$c;", "", "", "__typename", "Lre/sa;", "bookingServicingPropertySearchCriteria", "<init>", "(Ljava/lang/String;Lre/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/sa;", "()Lre/sa;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$c, reason: from toString */
    public static final /* data */ class Criteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingPropertySearchCriteria bookingServicingPropertySearchCriteria;

        public Criteria(@NotNull String __typename, @NotNull BookingServicingPropertySearchCriteria bookingServicingPropertySearchCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingPropertySearchCriteria, "bookingServicingPropertySearchCriteria");
            this.__typename = __typename;
            this.bookingServicingPropertySearchCriteria = bookingServicingPropertySearchCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingPropertySearchCriteria getBookingServicingPropertySearchCriteria() {
            return this.bookingServicingPropertySearchCriteria;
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
            if (!(other instanceof Criteria)) {
                return false;
            }
            Criteria criteria = (Criteria) other;
            return Intrinsics.m123810e(this.__typename, criteria.__typename) && Intrinsics.m123810e(this.bookingServicingPropertySearchCriteria, criteria.bookingServicingPropertySearchCriteria);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingPropertySearchCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "Criteria(__typename=" + this.__typename + ", bookingServicingPropertySearchCriteria=" + this.bookingServicingPropertySearchCriteria + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$d;", "", "", "__typename", "Lre/o9;", "bookingServicingOverlayContentContainerFragment", "<init>", "(Ljava/lang/String;Lre/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/o9;", "()Lre/o9;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$d, reason: from toString */
    public static final /* data */ class OverlayContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingOverlayContentContainerFragment bookingServicingOverlayContentContainerFragment;

        public OverlayContent(@NotNull String __typename, @NotNull BookingServicingOverlayContentContainerFragment bookingServicingOverlayContentContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingOverlayContentContainerFragment, "bookingServicingOverlayContentContainerFragment");
            this.__typename = __typename;
            this.bookingServicingOverlayContentContainerFragment = bookingServicingOverlayContentContainerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingOverlayContentContainerFragment getBookingServicingOverlayContentContainerFragment() {
            return this.bookingServicingOverlayContentContainerFragment;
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
            if (!(other instanceof OverlayContent)) {
                return false;
            }
            OverlayContent overlayContent = (OverlayContent) other;
            return Intrinsics.m123810e(this.__typename, overlayContent.__typename) && Intrinsics.m123810e(this.bookingServicingOverlayContentContainerFragment, overlayContent.bookingServicingOverlayContentContainerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingOverlayContentContainerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverlayContent(__typename=" + this.__typename + ", bookingServicingOverlayContentContainerFragment=" + this.bookingServicingOverlayContentContainerFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$e;", "", "", "__typename", "Lre/bd;", "bookingServicingShoppingActionTriggerFragment", "<init>", "(Ljava/lang/String;Lre/bd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/bd;", "()Lre/bd;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$e, reason: from toString */
    public static final /* data */ class OverlayTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingShoppingActionTriggerFragment bookingServicingShoppingActionTriggerFragment;

        public OverlayTrigger(@NotNull String __typename, @NotNull BookingServicingShoppingActionTriggerFragment bookingServicingShoppingActionTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingShoppingActionTriggerFragment, "bookingServicingShoppingActionTriggerFragment");
            this.__typename = __typename;
            this.bookingServicingShoppingActionTriggerFragment = bookingServicingShoppingActionTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingShoppingActionTriggerFragment getBookingServicingShoppingActionTriggerFragment() {
            return this.bookingServicingShoppingActionTriggerFragment;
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
            if (!(other instanceof OverlayTrigger)) {
                return false;
            }
            OverlayTrigger overlayTrigger = (OverlayTrigger) other;
            return Intrinsics.m123810e(this.__typename, overlayTrigger.__typename) && Intrinsics.m123810e(this.bookingServicingShoppingActionTriggerFragment, overlayTrigger.bookingServicingShoppingActionTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingShoppingActionTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OverlayTrigger(__typename=" + this.__typename + ", bookingServicingShoppingActionTriggerFragment=" + this.bookingServicingShoppingActionTriggerFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$f;", "", "", "__typename", "Lre/dd;", "bookingServicingShoppingJoinListContainerFragment", "<init>", "(Ljava/lang/String;Lre/dd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/dd;", "()Lre/dd;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$f, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingShoppingJoinListContainerFragment bookingServicingShoppingJoinListContainerFragment;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull BookingServicingShoppingJoinListContainerFragment bookingServicingShoppingJoinListContainerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingShoppingJoinListContainerFragment, "bookingServicingShoppingJoinListContainerFragment");
            this.__typename = __typename;
            this.bookingServicingShoppingJoinListContainerFragment = bookingServicingShoppingJoinListContainerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingShoppingJoinListContainerFragment getBookingServicingShoppingJoinListContainerFragment() {
            return this.bookingServicingShoppingJoinListContainerFragment;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.bookingServicingShoppingJoinListContainerFragment, shoppingJoinListContainer.bookingServicingShoppingJoinListContainerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingShoppingJoinListContainerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", bookingServicingShoppingJoinListContainerFragment=" + this.bookingServicingShoppingJoinListContainerFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangeLodgingSuccessFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c2$g;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c2$g, reason: from toString */
    public static final /* data */ class SuccessDisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public SuccessDisplayAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof SuccessDisplayAnalytics)) {
                return false;
            }
            SuccessDisplayAnalytics successDisplayAnalytics = (SuccessDisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, successDisplayAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, successDisplayAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SuccessDisplayAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public BookingServicingChangeLodgingSuccessFragment(Banner banner, List<Card> list, Criteria criteria, SuccessDisplayAnalytics successDisplayAnalytics, String str, String str2, List<OverlayContent> list2, OverlayTrigger overlayTrigger, ShoppingJoinListContainer shoppingJoinListContainer) {
        this.banner = banner;
        this.cards = list;
        this.criteria = criteria;
        this.successDisplayAnalytics = successDisplayAnalytics;
        this.heading = str;
        this.subheading = str2;
        this.overlayContent = list2;
        this.overlayTrigger = overlayTrigger;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
    }

    /* renamed from: a, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* renamed from: b */
    public final List<Card> m199603b() {
        return this.cards;
    }

    /* renamed from: c, reason: from getter */
    public final Criteria getCriteria() {
        return this.criteria;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e */
    public final List<OverlayContent> m199606e() {
        return this.overlayContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingChangeLodgingSuccessFragment)) {
            return false;
        }
        BookingServicingChangeLodgingSuccessFragment bookingServicingChangeLodgingSuccessFragment = (BookingServicingChangeLodgingSuccessFragment) other;
        return Intrinsics.m123810e(this.banner, bookingServicingChangeLodgingSuccessFragment.banner) && Intrinsics.m123810e(this.cards, bookingServicingChangeLodgingSuccessFragment.cards) && Intrinsics.m123810e(this.criteria, bookingServicingChangeLodgingSuccessFragment.criteria) && Intrinsics.m123810e(this.successDisplayAnalytics, bookingServicingChangeLodgingSuccessFragment.successDisplayAnalytics) && Intrinsics.m123810e(this.heading, bookingServicingChangeLodgingSuccessFragment.heading) && Intrinsics.m123810e(this.subheading, bookingServicingChangeLodgingSuccessFragment.subheading) && Intrinsics.m123810e(this.overlayContent, bookingServicingChangeLodgingSuccessFragment.overlayContent) && Intrinsics.m123810e(this.overlayTrigger, bookingServicingChangeLodgingSuccessFragment.overlayTrigger) && Intrinsics.m123810e(this.shoppingJoinListContainer, bookingServicingChangeLodgingSuccessFragment.shoppingJoinListContainer);
    }

    /* renamed from: f, reason: from getter */
    public final OverlayTrigger getOverlayTrigger() {
        return this.overlayTrigger;
    }

    /* renamed from: g, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    /* renamed from: h, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    public int hashCode() {
        Banner banner = this.banner;
        int iHashCode = (banner == null ? 0 : banner.hashCode()) * 31;
        List<Card> list = this.cards;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Criteria criteria = this.criteria;
        int iHashCode3 = (iHashCode2 + (criteria == null ? 0 : criteria.hashCode())) * 31;
        SuccessDisplayAnalytics successDisplayAnalytics = this.successDisplayAnalytics;
        int iHashCode4 = (iHashCode3 + (successDisplayAnalytics == null ? 0 : successDisplayAnalytics.hashCode())) * 31;
        String str = this.heading;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subheading;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<OverlayContent> list2 = this.overlayContent;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        OverlayTrigger overlayTrigger = this.overlayTrigger;
        int iHashCode8 = (iHashCode7 + (overlayTrigger == null ? 0 : overlayTrigger.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        return iHashCode8 + (shoppingJoinListContainer != null ? shoppingJoinListContainer.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SuccessDisplayAnalytics getSuccessDisplayAnalytics() {
        return this.successDisplayAnalytics;
    }

    @NotNull
    public String toString() {
        return "BookingServicingChangeLodgingSuccessFragment(banner=" + this.banner + ", cards=" + this.cards + ", criteria=" + this.criteria + ", successDisplayAnalytics=" + this.successDisplayAnalytics + ", heading=" + this.heading + ", subheading=" + this.subheading + ", overlayContent=" + this.overlayContent + ", overlayTrigger=" + this.overlayTrigger + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ")";
    }
}
