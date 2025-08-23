package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterTripCategoryFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001f\"%Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001d\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b \u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b$\u0010\u0014R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b&\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b)\u0010\u0014R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b*\u0010\u0014R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b+\u0010\u0014¨\u0006/"}, m122960d2 = {"Llt/m2;", "Lma/m0;", "", "backToTripButton", "", "Llt/m2$a;", "bookingIcons", "header", "Llt/m2$b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "numberOfBooking", "timePeriod", "Llt/m2$c;", "tripBookings", "tripId", "tripName", "yearOfTrip", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Llt/m2$b;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Llt/m2$b;", "()Llt/m2$b;", "h", "i", "j", "k", "l", "m", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.m2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HelpCenterTripCategoryFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String backToTripButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<BookingIcon> bookingIcons;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String numberOfBooking;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String timePeriod;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<TripBooking> tripBookings;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String tripId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String tripName;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String yearOfTrip;

    /* compiled from: HelpCenterTripCategoryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Llt/m2$a;", "", "", "id", "Lmd0/uh1;", "size", "title", "<init>", "(Ljava/lang/String;Lmd0/uh1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/uh1;", "()Lmd0/uh1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.m2$a, reason: from toString */
    public static final /* data */ class BookingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final uh1 size;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        public BookingIcon(@NotNull String id4, uh1 uh1Var, String str) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
            this.size = uh1Var;
            this.title = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingIcon)) {
                return false;
            }
            BookingIcon bookingIcon = (BookingIcon) other;
            return Intrinsics.m123810e(this.id, bookingIcon.id) && this.size == bookingIcon.size && Intrinsics.m123810e(this.title, bookingIcon.title);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            uh1 uh1Var = this.size;
            int iHashCode2 = (iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31;
            String str = this.title;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BookingIcon(id=" + this.id + ", size=" + this.size + ", title=" + this.title + ")";
        }
    }

    /* compiled from: HelpCenterTripCategoryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/m2$b;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.m2$b, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: HelpCenterTripCategoryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/m2$c;", "", "", "__typename", "Llt/f3;", "tripBookingFragment", "<init>", "(Ljava/lang/String;Llt/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/f3;", "()Llt/f3;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.m2$c, reason: from toString */
    public static final /* data */ class TripBooking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripBookingFragment tripBookingFragment;

        public TripBooking(@NotNull String __typename, TripBookingFragment tripBookingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripBookingFragment = tripBookingFragment;
        }

        /* renamed from: a, reason: from getter */
        public final TripBookingFragment getTripBookingFragment() {
            return this.tripBookingFragment;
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
            if (!(other instanceof TripBooking)) {
                return false;
            }
            TripBooking tripBooking = (TripBooking) other;
            return Intrinsics.m123810e(this.__typename, tripBooking.__typename) && Intrinsics.m123810e(this.tripBookingFragment, tripBooking.tripBookingFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripBookingFragment tripBookingFragment = this.tripBookingFragment;
            return iHashCode + (tripBookingFragment == null ? 0 : tripBookingFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripBooking(__typename=" + this.__typename + ", tripBookingFragment=" + this.tripBookingFragment + ")";
        }
    }

    public HelpCenterTripCategoryFragment(@NotNull String backToTripButton, List<BookingIcon> list, String str, Image image, String str2, String str3, List<TripBooking> list2, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(backToTripButton, "backToTripButton");
        this.backToTripButton = backToTripButton;
        this.bookingIcons = list;
        this.header = str;
        this.image = image;
        this.numberOfBooking = str2;
        this.timePeriod = str3;
        this.tripBookings = list2;
        this.tripId = str4;
        this.tripName = str5;
        this.yearOfTrip = str6;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBackToTripButton() {
        return this.backToTripButton;
    }

    /* renamed from: b */
    public final List<BookingIcon> m142756b() {
        return this.bookingIcons;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: d, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* renamed from: e, reason: from getter */
    public final String getNumberOfBooking() {
        return this.numberOfBooking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCenterTripCategoryFragment)) {
            return false;
        }
        HelpCenterTripCategoryFragment helpCenterTripCategoryFragment = (HelpCenterTripCategoryFragment) other;
        return Intrinsics.m123810e(this.backToTripButton, helpCenterTripCategoryFragment.backToTripButton) && Intrinsics.m123810e(this.bookingIcons, helpCenterTripCategoryFragment.bookingIcons) && Intrinsics.m123810e(this.header, helpCenterTripCategoryFragment.header) && Intrinsics.m123810e(this.image, helpCenterTripCategoryFragment.image) && Intrinsics.m123810e(this.numberOfBooking, helpCenterTripCategoryFragment.numberOfBooking) && Intrinsics.m123810e(this.timePeriod, helpCenterTripCategoryFragment.timePeriod) && Intrinsics.m123810e(this.tripBookings, helpCenterTripCategoryFragment.tripBookings) && Intrinsics.m123810e(this.tripId, helpCenterTripCategoryFragment.tripId) && Intrinsics.m123810e(this.tripName, helpCenterTripCategoryFragment.tripName) && Intrinsics.m123810e(this.yearOfTrip, helpCenterTripCategoryFragment.yearOfTrip);
    }

    /* renamed from: f, reason: from getter */
    public final String getTimePeriod() {
        return this.timePeriod;
    }

    /* renamed from: g */
    public final List<TripBooking> m142761g() {
        return this.tripBookings;
    }

    /* renamed from: h, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        int iHashCode = this.backToTripButton.hashCode() * 31;
        List<BookingIcon> list = this.bookingIcons;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.header;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Image image = this.image;
        int iHashCode4 = (iHashCode3 + (image == null ? 0 : image.hashCode())) * 31;
        String str2 = this.numberOfBooking;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.timePeriod;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<TripBooking> list2 = this.tripBookings;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.tripId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tripName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.yearOfTrip;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getTripName() {
        return this.tripName;
    }

    /* renamed from: j, reason: from getter */
    public final String getYearOfTrip() {
        return this.yearOfTrip;
    }

    @NotNull
    public String toString() {
        return "HelpCenterTripCategoryFragment(backToTripButton=" + this.backToTripButton + ", bookingIcons=" + this.bookingIcons + ", header=" + this.header + ", image=" + this.image + ", numberOfBooking=" + this.numberOfBooking + ", timePeriod=" + this.timePeriod + ", tripBookings=" + this.tripBookings + ", tripId=" + this.tripId + ", tripName=" + this.tripName + ", yearOfTrip=" + this.yearOfTrip + ")";
    }
}
