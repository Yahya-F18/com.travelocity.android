package m70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIBookingSummaryContentFragment.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0007!'&),\u001f\"Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001f\u0010/R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b\"\u0010%¨\u00061"}, m122960d2 = {"Lm70/r;", "Lma/m0;", "", "primary", "", "Lm70/r$g;", "secondaries", "Lm70/r$b;", "additionalInformation", "Lm70/r$f;", "bookingSummaryInformation", "Lm70/r$c;", "bookedByInfo", "Lm70/r$a;", "actionCards", "Lm70/r$d;", "bookingElements", "Lm70/r$e;", "bookingSummaryCTAs", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lm70/r$c;Ljava/util/List;Lm70/r$d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "Lm70/r$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lm70/r$c;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "j", "Lm70/r$d;", "()Lm70/r$d;", "k", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.r, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIBookingSummaryContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Secondary> secondaries;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<AdditionalInformation> additionalInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<BookingSummaryInformation> bookingSummaryInformation;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final BookedByInfo bookedByInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ActionCard> actionCards;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final BookingElements bookingElements;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<BookingSummaryCTA> bookingSummaryCTAs;

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/r$a;", "", "", "__typename", "Lm70/j;", "tripsUIBookingSummaryActionCardFragment", "<init>", "(Ljava/lang/String;Lm70/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lm70/j;", "()Lm70/j;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$a, reason: from toString */
    public static final /* data */ class ActionCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBookingSummaryActionCardFragment tripsUIBookingSummaryActionCardFragment;

        public ActionCard(@NotNull String __typename, @NotNull TripsUIBookingSummaryActionCardFragment tripsUIBookingSummaryActionCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBookingSummaryActionCardFragment, "tripsUIBookingSummaryActionCardFragment");
            this.__typename = __typename;
            this.tripsUIBookingSummaryActionCardFragment = tripsUIBookingSummaryActionCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBookingSummaryActionCardFragment getTripsUIBookingSummaryActionCardFragment() {
            return this.tripsUIBookingSummaryActionCardFragment;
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
            if (!(other instanceof ActionCard)) {
                return false;
            }
            ActionCard actionCard = (ActionCard) other;
            return Intrinsics.m123810e(this.__typename, actionCard.__typename) && Intrinsics.m123810e(this.tripsUIBookingSummaryActionCardFragment, actionCard.tripsUIBookingSummaryActionCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBookingSummaryActionCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionCard(__typename=" + this.__typename + ", tripsUIBookingSummaryActionCardFragment=" + this.tripsUIBookingSummaryActionCardFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lm70/r$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$b, reason: from toString */
    public static final /* data */ class AdditionalInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public AdditionalInformation(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdditionalInformation)) {
                return false;
            }
            AdditionalInformation additionalInformation = (AdditionalInformation) other;
            return Intrinsics.m123810e(this.text, additionalInformation.text) && Intrinsics.m123810e(this.accessibility, additionalInformation.accessibility);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "AdditionalInformation(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/r$c;", "", "", "__typename", "Lm70/g;", "tripsUIBookedByInfoFragment", "<init>", "(Ljava/lang/String;Lm70/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lm70/g;", "()Lm70/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$c, reason: from toString */
    public static final /* data */ class BookedByInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBookedByInfoFragment tripsUIBookedByInfoFragment;

        public BookedByInfo(@NotNull String __typename, @NotNull TripsUIBookedByInfoFragment tripsUIBookedByInfoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBookedByInfoFragment, "tripsUIBookedByInfoFragment");
            this.__typename = __typename;
            this.tripsUIBookedByInfoFragment = tripsUIBookedByInfoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBookedByInfoFragment getTripsUIBookedByInfoFragment() {
            return this.tripsUIBookedByInfoFragment;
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
            if (!(other instanceof BookedByInfo)) {
                return false;
            }
            BookedByInfo bookedByInfo = (BookedByInfo) other;
            return Intrinsics.m123810e(this.__typename, bookedByInfo.__typename) && Intrinsics.m123810e(this.tripsUIBookedByInfoFragment, bookedByInfo.tripsUIBookedByInfoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBookedByInfoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookedByInfo(__typename=" + this.__typename + ", tripsUIBookedByInfoFragment=" + this.tripsUIBookedByInfoFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/r$d;", "", "", "__typename", "Lm70/u0;", "tripsUITravelDetailFragment", "<init>", "(Ljava/lang/String;Lm70/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lm70/u0;", "()Lm70/u0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$d, reason: from toString */
    public static final /* data */ class BookingElements {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITravelDetailFragment tripsUITravelDetailFragment;

        public BookingElements(@NotNull String __typename, @NotNull TripsUITravelDetailFragment tripsUITravelDetailFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITravelDetailFragment, "tripsUITravelDetailFragment");
            this.__typename = __typename;
            this.tripsUITravelDetailFragment = tripsUITravelDetailFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITravelDetailFragment getTripsUITravelDetailFragment() {
            return this.tripsUITravelDetailFragment;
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
            if (!(other instanceof BookingElements)) {
                return false;
            }
            BookingElements bookingElements = (BookingElements) other;
            return Intrinsics.m123810e(this.__typename, bookingElements.__typename) && Intrinsics.m123810e(this.tripsUITravelDetailFragment, bookingElements.tripsUITravelDetailFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITravelDetailFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingElements(__typename=" + this.__typename + ", tripsUITravelDetailFragment=" + this.tripsUITravelDetailFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/r$e;", "", "", "__typename", "Lm70/n;", "tripsUIBookingSummaryCTAFragment", "<init>", "(Ljava/lang/String;Lm70/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lm70/n;", "()Lm70/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$e, reason: from toString */
    public static final /* data */ class BookingSummaryCTA {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBookingSummaryCTAFragment tripsUIBookingSummaryCTAFragment;

        public BookingSummaryCTA(@NotNull String __typename, @NotNull TripsUIBookingSummaryCTAFragment tripsUIBookingSummaryCTAFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBookingSummaryCTAFragment, "tripsUIBookingSummaryCTAFragment");
            this.__typename = __typename;
            this.tripsUIBookingSummaryCTAFragment = tripsUIBookingSummaryCTAFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBookingSummaryCTAFragment getTripsUIBookingSummaryCTAFragment() {
            return this.tripsUIBookingSummaryCTAFragment;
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
            if (!(other instanceof BookingSummaryCTA)) {
                return false;
            }
            BookingSummaryCTA bookingSummaryCTA = (BookingSummaryCTA) other;
            return Intrinsics.m123810e(this.__typename, bookingSummaryCTA.__typename) && Intrinsics.m123810e(this.tripsUIBookingSummaryCTAFragment, bookingSummaryCTA.tripsUIBookingSummaryCTAFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBookingSummaryCTAFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingSummaryCTA(__typename=" + this.__typename + ", tripsUIBookingSummaryCTAFragment=" + this.tripsUIBookingSummaryCTAFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/r$f;", "", "", "__typename", "Lm70/a;", "bookingSummaryInformationFragment", "<init>", "(Ljava/lang/String;Lm70/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lm70/a;", "()Lm70/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$f, reason: from toString */
    public static final /* data */ class BookingSummaryInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingSummaryInformationFragment bookingSummaryInformationFragment;

        public BookingSummaryInformation(@NotNull String __typename, @NotNull BookingSummaryInformationFragment bookingSummaryInformationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingSummaryInformationFragment, "bookingSummaryInformationFragment");
            this.__typename = __typename;
            this.bookingSummaryInformationFragment = bookingSummaryInformationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingSummaryInformationFragment getBookingSummaryInformationFragment() {
            return this.bookingSummaryInformationFragment;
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
            if (!(other instanceof BookingSummaryInformation)) {
                return false;
            }
            BookingSummaryInformation bookingSummaryInformation = (BookingSummaryInformation) other;
            return Intrinsics.m123810e(this.__typename, bookingSummaryInformation.__typename) && Intrinsics.m123810e(this.bookingSummaryInformationFragment, bookingSummaryInformation.bookingSummaryInformationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingSummaryInformationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingSummaryInformation(__typename=" + this.__typename + ", bookingSummaryInformationFragment=" + this.bookingSummaryInformationFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lm70/r$g;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.r$g, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public Secondary(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.text, secondary.text) && Intrinsics.m123810e(this.accessibility, secondary.accessibility);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Secondary(text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    public TripsUIBookingSummaryContentFragment(@NotNull String primary, List<Secondary> list, List<AdditionalInformation> list2, List<BookingSummaryInformation> list3, BookedByInfo bookedByInfo, List<ActionCard> list4, @NotNull BookingElements bookingElements, List<BookingSummaryCTA> list5) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(bookingElements, "bookingElements");
        this.primary = primary;
        this.secondaries = list;
        this.additionalInformation = list2;
        this.bookingSummaryInformation = list3;
        this.bookedByInfo = bookedByInfo;
        this.actionCards = list4;
        this.bookingElements = bookingElements;
        this.bookingSummaryCTAs = list5;
    }

    /* renamed from: a */
    public final List<ActionCard> m146124a() {
        return this.actionCards;
    }

    /* renamed from: b */
    public final List<AdditionalInformation> m146125b() {
        return this.additionalInformation;
    }

    /* renamed from: c, reason: from getter */
    public final BookedByInfo getBookedByInfo() {
        return this.bookedByInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final BookingElements getBookingElements() {
        return this.bookingElements;
    }

    /* renamed from: e */
    public final List<BookingSummaryCTA> m146128e() {
        return this.bookingSummaryCTAs;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIBookingSummaryContentFragment)) {
            return false;
        }
        TripsUIBookingSummaryContentFragment tripsUIBookingSummaryContentFragment = (TripsUIBookingSummaryContentFragment) other;
        return Intrinsics.m123810e(this.primary, tripsUIBookingSummaryContentFragment.primary) && Intrinsics.m123810e(this.secondaries, tripsUIBookingSummaryContentFragment.secondaries) && Intrinsics.m123810e(this.additionalInformation, tripsUIBookingSummaryContentFragment.additionalInformation) && Intrinsics.m123810e(this.bookingSummaryInformation, tripsUIBookingSummaryContentFragment.bookingSummaryInformation) && Intrinsics.m123810e(this.bookedByInfo, tripsUIBookingSummaryContentFragment.bookedByInfo) && Intrinsics.m123810e(this.actionCards, tripsUIBookingSummaryContentFragment.actionCards) && Intrinsics.m123810e(this.bookingElements, tripsUIBookingSummaryContentFragment.bookingElements) && Intrinsics.m123810e(this.bookingSummaryCTAs, tripsUIBookingSummaryContentFragment.bookingSummaryCTAs);
    }

    /* renamed from: f */
    public final List<BookingSummaryInformation> m146129f() {
        return this.bookingSummaryInformation;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: h */
    public final List<Secondary> m146131h() {
        return this.secondaries;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        List<Secondary> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AdditionalInformation> list2 = this.additionalInformation;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<BookingSummaryInformation> list3 = this.bookingSummaryInformation;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        BookedByInfo bookedByInfo = this.bookedByInfo;
        int iHashCode5 = (iHashCode4 + (bookedByInfo == null ? 0 : bookedByInfo.hashCode())) * 31;
        List<ActionCard> list4 = this.actionCards;
        int iHashCode6 = (((iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.bookingElements.hashCode()) * 31;
        List<BookingSummaryCTA> list5 = this.bookingSummaryCTAs;
        return iHashCode6 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIBookingSummaryContentFragment(primary=" + this.primary + ", secondaries=" + this.secondaries + ", additionalInformation=" + this.additionalInformation + ", bookingSummaryInformation=" + this.bookingSummaryInformation + ", bookedByInfo=" + this.bookedByInfo + ", actionCards=" + this.actionCards + ", bookingElements=" + this.bookingElements + ", bookingSummaryCTAs=" + this.bookingSummaryCTAs + ")";
    }
}
