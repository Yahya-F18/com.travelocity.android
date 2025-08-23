package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripBookingFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001fB[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u0011R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b$\u0010\u0011R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006("}, m122960d2 = {"Llt/f3;", "Lma/m0;", "", "Llt/f3$a;", "bookingActions", "Llt/f3$b;", "bookingBadges", "", "product", "itineraryNumber", "itineraryNumberText", "orderItemUuid", "title", "timePeriod", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "j", "k", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.f3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class TripBookingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<BookingAction> bookingActions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<BookingBadge> bookingBadges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String product;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String itineraryNumber;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String itineraryNumberText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String orderItemUuid;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String timePeriod;

    /* compiled from: TripBookingFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/f3$a;", "", "", "__typename", "Llt/l0;", "bookingActionFragment", "<init>", "(Ljava/lang/String;Llt/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/l0;", "()Llt/l0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.f3$a, reason: from toString */
    public static final /* data */ class BookingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BookingActionFragment bookingActionFragment;

        public BookingAction(@NotNull String __typename, BookingActionFragment bookingActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.bookingActionFragment = bookingActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final BookingActionFragment getBookingActionFragment() {
            return this.bookingActionFragment;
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
            if (!(other instanceof BookingAction)) {
                return false;
            }
            BookingAction bookingAction = (BookingAction) other;
            return Intrinsics.m123810e(this.__typename, bookingAction.__typename) && Intrinsics.m123810e(this.bookingActionFragment, bookingAction.bookingActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            BookingActionFragment bookingActionFragment = this.bookingActionFragment;
            return iHashCode + (bookingActionFragment == null ? 0 : bookingActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "BookingAction(__typename=" + this.__typename + ", bookingActionFragment=" + this.bookingActionFragment + ")";
        }
    }

    /* compiled from: TripBookingFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Llt/f3$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.f3$b, reason: from toString */
    public static final /* data */ class BookingBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String theme;

        public BookingBadge(String str, String str2) {
            this.text = str;
            this.theme = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingBadge)) {
                return false;
            }
            BookingBadge bookingBadge = (BookingBadge) other;
            return Intrinsics.m123810e(this.text, bookingBadge.text) && Intrinsics.m123810e(this.theme, bookingBadge.theme);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.theme;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BookingBadge(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    public TripBookingFragment(@NotNull List<BookingAction> bookingActions, List<BookingBadge> list, @NotNull String product, String str, String str2, String str3, @NotNull String title, @NotNull String timePeriod) {
        Intrinsics.checkNotNullParameter(bookingActions, "bookingActions");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(timePeriod, "timePeriod");
        this.bookingActions = bookingActions;
        this.bookingBadges = list;
        this.product = product;
        this.itineraryNumber = str;
        this.itineraryNumberText = str2;
        this.orderItemUuid = str3;
        this.title = title;
        this.timePeriod = timePeriod;
    }

    @NotNull
    /* renamed from: a */
    public final List<BookingAction> m142629a() {
        return this.bookingActions;
    }

    /* renamed from: b */
    public final List<BookingBadge> m142630b() {
        return this.bookingBadges;
    }

    /* renamed from: c, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    /* renamed from: d, reason: from getter */
    public final String getItineraryNumberText() {
        return this.itineraryNumberText;
    }

    /* renamed from: e, reason: from getter */
    public final String getOrderItemUuid() {
        return this.orderItemUuid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripBookingFragment)) {
            return false;
        }
        TripBookingFragment tripBookingFragment = (TripBookingFragment) other;
        return Intrinsics.m123810e(this.bookingActions, tripBookingFragment.bookingActions) && Intrinsics.m123810e(this.bookingBadges, tripBookingFragment.bookingBadges) && Intrinsics.m123810e(this.product, tripBookingFragment.product) && Intrinsics.m123810e(this.itineraryNumber, tripBookingFragment.itineraryNumber) && Intrinsics.m123810e(this.itineraryNumberText, tripBookingFragment.itineraryNumberText) && Intrinsics.m123810e(this.orderItemUuid, tripBookingFragment.orderItemUuid) && Intrinsics.m123810e(this.title, tripBookingFragment.title) && Intrinsics.m123810e(this.timePeriod, tripBookingFragment.timePeriod);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTimePeriod() {
        return this.timePeriod;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.bookingActions.hashCode() * 31;
        List<BookingBadge> list = this.bookingBadges;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.product.hashCode()) * 31;
        String str = this.itineraryNumber;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itineraryNumberText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderItemUuid;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.timePeriod.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripBookingFragment(bookingActions=" + this.bookingActions + ", bookingBadges=" + this.bookingBadges + ", product=" + this.product + ", itineraryNumber=" + this.itineraryNumber + ", itineraryNumberText=" + this.itineraryNumberText + ", orderItemUuid=" + this.orderItemUuid + ", title=" + this.title + ", timePeriod=" + this.timePeriod + ")";
    }
}
