package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingElement.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/k4;", "Lma/m0;", "", "__typename", "Lre/q1;", "bookingServicingCardFragment", "Lre/ge;", "bookingServicingTextFragment", "Lre/w0;", "bookingServicingButtonFragment", "<init>", "(Ljava/lang/String;Lre/q1;Lre/ge;Lre/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lre/q1;", "b", "()Lre/q1;", PhoneLaunchActivity.TAG, "Lre/ge;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/ge;", "g", "Lre/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/w0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.k4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingElement implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BookingServicingCardFragment bookingServicingCardFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BookingServicingTextFragment bookingServicingTextFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final BookingServicingButtonFragment bookingServicingButtonFragment;

    public BookingServicingElement(@NotNull String __typename, BookingServicingCardFragment c64850q1, BookingServicingTextFragment bookingServicingTextFragment, BookingServicingButtonFragment bookingServicingButtonFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.bookingServicingCardFragment = c64850q1;
        this.bookingServicingTextFragment = bookingServicingTextFragment;
        this.bookingServicingButtonFragment = bookingServicingButtonFragment;
    }

    /* renamed from: a, reason: from getter */
    public final BookingServicingButtonFragment getBookingServicingButtonFragment() {
        return this.bookingServicingButtonFragment;
    }

    /* renamed from: b, reason: from getter */
    public final BookingServicingCardFragment getBookingServicingCardFragment() {
        return this.bookingServicingCardFragment;
    }

    /* renamed from: c, reason: from getter */
    public final BookingServicingTextFragment getBookingServicingTextFragment() {
        return this.bookingServicingTextFragment;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingElement)) {
            return false;
        }
        BookingServicingElement bookingServicingElement = (BookingServicingElement) other;
        return Intrinsics.m123810e(this.__typename, bookingServicingElement.__typename) && Intrinsics.m123810e(this.bookingServicingCardFragment, bookingServicingElement.bookingServicingCardFragment) && Intrinsics.m123810e(this.bookingServicingTextFragment, bookingServicingElement.bookingServicingTextFragment) && Intrinsics.m123810e(this.bookingServicingButtonFragment, bookingServicingElement.bookingServicingButtonFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        BookingServicingCardFragment c64850q1 = this.bookingServicingCardFragment;
        int iHashCode2 = (iHashCode + (c64850q1 == null ? 0 : c64850q1.hashCode())) * 31;
        BookingServicingTextFragment bookingServicingTextFragment = this.bookingServicingTextFragment;
        int iHashCode3 = (iHashCode2 + (bookingServicingTextFragment == null ? 0 : bookingServicingTextFragment.hashCode())) * 31;
        BookingServicingButtonFragment bookingServicingButtonFragment = this.bookingServicingButtonFragment;
        return iHashCode3 + (bookingServicingButtonFragment != null ? bookingServicingButtonFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingElement(__typename=" + this.__typename + ", bookingServicingCardFragment=" + this.bookingServicingCardFragment + ", bookingServicingTextFragment=" + this.bookingServicingTextFragment + ", bookingServicingButtonFragment=" + this.bookingServicingButtonFragment + ")";
    }
}
