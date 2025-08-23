package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingSummaryFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b#\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b'\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b+\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b \u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lre/ae;", "Lma/m0;", "", "__typename", "Lre/q1;", "bookingServicingCardFragment", "Lre/t5;", "bookingServicingFlightRefundSummaryCardFragment", "Lre/v6;", "bookingServicingFlightsTripSummaryCardFragment", "Lre/m8;", "bookingServicingItemsBreakdownCardFragment", "Lre/e9;", "bookingServicingMessagesFragment", "Lre/i9;", "bookingServicingMessagingElementFragment", "Lre/r6;", "bookingServicingFlightsTripDetailedCardFragment", "Lre/d5;", "bookingServicingExternalComponent", "<init>", "(Ljava/lang/String;Lre/q1;Lre/t5;Lre/v6;Lre/m8;Lre/e9;Lre/i9;Lre/r6;Lre/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lre/q1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/q1;", PhoneLaunchActivity.TAG, "Lre/t5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/t5;", "g", "Lre/v6;", "()Lre/v6;", "h", "Lre/m8;", "()Lre/m8;", "Lre/e9;", "()Lre/e9;", "j", "Lre/i9;", "()Lre/i9;", "k", "Lre/r6;", "()Lre/r6;", "l", "Lre/d5;", "b", "()Lre/d5;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ae, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingSummaryFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BookingServicingCardFragment bookingServicingCardFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final BookingServicingMessagesFragment bookingServicingMessagesFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final BookingServicingMessagingElementFragment bookingServicingMessagingElementFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final BookingServicingExternalComponent bookingServicingExternalComponent;

    public BookingServicingSummaryFragment(@NotNull String __typename, BookingServicingCardFragment c64850q1, BookingServicingFlightRefundSummaryCardFragment c64986t5, BookingServicingFlightsTripSummaryCardFragment c65073v6, BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment, BookingServicingMessagesFragment c64267e9, BookingServicingMessagingElementFragment c64463i9, BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment, BookingServicingExternalComponent bookingServicingExternalComponent) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.bookingServicingCardFragment = c64850q1;
        this.bookingServicingFlightRefundSummaryCardFragment = c64986t5;
        this.bookingServicingFlightsTripSummaryCardFragment = c65073v6;
        this.bookingServicingItemsBreakdownCardFragment = bookingServicingItemsBreakdownCardFragment;
        this.bookingServicingMessagesFragment = c64267e9;
        this.bookingServicingMessagingElementFragment = c64463i9;
        this.bookingServicingFlightsTripDetailedCardFragment = bookingServicingFlightsTripDetailedCardFragment;
        this.bookingServicingExternalComponent = bookingServicingExternalComponent;
    }

    /* renamed from: a, reason: from getter */
    public final BookingServicingCardFragment getBookingServicingCardFragment() {
        return this.bookingServicingCardFragment;
    }

    /* renamed from: b, reason: from getter */
    public final BookingServicingExternalComponent getBookingServicingExternalComponent() {
        return this.bookingServicingExternalComponent;
    }

    /* renamed from: c, reason: from getter */
    public final BookingServicingFlightRefundSummaryCardFragment getBookingServicingFlightRefundSummaryCardFragment() {
        return this.bookingServicingFlightRefundSummaryCardFragment;
    }

    /* renamed from: d, reason: from getter */
    public final BookingServicingFlightsTripDetailedCardFragment getBookingServicingFlightsTripDetailedCardFragment() {
        return this.bookingServicingFlightsTripDetailedCardFragment;
    }

    /* renamed from: e, reason: from getter */
    public final BookingServicingFlightsTripSummaryCardFragment getBookingServicingFlightsTripSummaryCardFragment() {
        return this.bookingServicingFlightsTripSummaryCardFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingSummaryFragment)) {
            return false;
        }
        BookingServicingSummaryFragment bookingServicingSummaryFragment = (BookingServicingSummaryFragment) other;
        return Intrinsics.m123810e(this.__typename, bookingServicingSummaryFragment.__typename) && Intrinsics.m123810e(this.bookingServicingCardFragment, bookingServicingSummaryFragment.bookingServicingCardFragment) && Intrinsics.m123810e(this.bookingServicingFlightRefundSummaryCardFragment, bookingServicingSummaryFragment.bookingServicingFlightRefundSummaryCardFragment) && Intrinsics.m123810e(this.bookingServicingFlightsTripSummaryCardFragment, bookingServicingSummaryFragment.bookingServicingFlightsTripSummaryCardFragment) && Intrinsics.m123810e(this.bookingServicingItemsBreakdownCardFragment, bookingServicingSummaryFragment.bookingServicingItemsBreakdownCardFragment) && Intrinsics.m123810e(this.bookingServicingMessagesFragment, bookingServicingSummaryFragment.bookingServicingMessagesFragment) && Intrinsics.m123810e(this.bookingServicingMessagingElementFragment, bookingServicingSummaryFragment.bookingServicingMessagingElementFragment) && Intrinsics.m123810e(this.bookingServicingFlightsTripDetailedCardFragment, bookingServicingSummaryFragment.bookingServicingFlightsTripDetailedCardFragment) && Intrinsics.m123810e(this.bookingServicingExternalComponent, bookingServicingSummaryFragment.bookingServicingExternalComponent);
    }

    /* renamed from: f, reason: from getter */
    public final BookingServicingItemsBreakdownCardFragment getBookingServicingItemsBreakdownCardFragment() {
        return this.bookingServicingItemsBreakdownCardFragment;
    }

    /* renamed from: g, reason: from getter */
    public final BookingServicingMessagesFragment getBookingServicingMessagesFragment() {
        return this.bookingServicingMessagesFragment;
    }

    /* renamed from: h, reason: from getter */
    public final BookingServicingMessagingElementFragment getBookingServicingMessagingElementFragment() {
        return this.bookingServicingMessagingElementFragment;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        BookingServicingCardFragment c64850q1 = this.bookingServicingCardFragment;
        int iHashCode2 = (iHashCode + (c64850q1 == null ? 0 : c64850q1.hashCode())) * 31;
        BookingServicingFlightRefundSummaryCardFragment c64986t5 = this.bookingServicingFlightRefundSummaryCardFragment;
        int iHashCode3 = (iHashCode2 + (c64986t5 == null ? 0 : c64986t5.hashCode())) * 31;
        BookingServicingFlightsTripSummaryCardFragment c65073v6 = this.bookingServicingFlightsTripSummaryCardFragment;
        int iHashCode4 = (iHashCode3 + (c65073v6 == null ? 0 : c65073v6.hashCode())) * 31;
        BookingServicingItemsBreakdownCardFragment bookingServicingItemsBreakdownCardFragment = this.bookingServicingItemsBreakdownCardFragment;
        int iHashCode5 = (iHashCode4 + (bookingServicingItemsBreakdownCardFragment == null ? 0 : bookingServicingItemsBreakdownCardFragment.hashCode())) * 31;
        BookingServicingMessagesFragment c64267e9 = this.bookingServicingMessagesFragment;
        int iHashCode6 = (iHashCode5 + (c64267e9 == null ? 0 : c64267e9.hashCode())) * 31;
        BookingServicingMessagingElementFragment c64463i9 = this.bookingServicingMessagingElementFragment;
        int iHashCode7 = (iHashCode6 + (c64463i9 == null ? 0 : c64463i9.hashCode())) * 31;
        BookingServicingFlightsTripDetailedCardFragment bookingServicingFlightsTripDetailedCardFragment = this.bookingServicingFlightsTripDetailedCardFragment;
        int iHashCode8 = (iHashCode7 + (bookingServicingFlightsTripDetailedCardFragment == null ? 0 : bookingServicingFlightsTripDetailedCardFragment.hashCode())) * 31;
        BookingServicingExternalComponent bookingServicingExternalComponent = this.bookingServicingExternalComponent;
        return iHashCode8 + (bookingServicingExternalComponent != null ? bookingServicingExternalComponent.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "BookingServicingSummaryFragment(__typename=" + this.__typename + ", bookingServicingCardFragment=" + this.bookingServicingCardFragment + ", bookingServicingFlightRefundSummaryCardFragment=" + this.bookingServicingFlightRefundSummaryCardFragment + ", bookingServicingFlightsTripSummaryCardFragment=" + this.bookingServicingFlightsTripSummaryCardFragment + ", bookingServicingItemsBreakdownCardFragment=" + this.bookingServicingItemsBreakdownCardFragment + ", bookingServicingMessagesFragment=" + this.bookingServicingMessagesFragment + ", bookingServicingMessagingElementFragment=" + this.bookingServicingMessagingElementFragment + ", bookingServicingFlightsTripDetailedCardFragment=" + this.bookingServicingFlightsTripDetailedCardFragment + ", bookingServicingExternalComponent=" + this.bookingServicingExternalComponent + ")";
    }
}
