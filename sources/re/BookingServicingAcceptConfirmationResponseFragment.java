package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p211ej.BookingServicingConfirmLoading;

/* compiled from: BookingServicingAcceptConfirmationResponseFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/c0;", "Lma/m0;", "", "__typename", "Lej/g;", "bookingServicingConfirmLoading", "Lre/e0;", "bookingServicingAcceptConfirmationSuccessFragment", "Lre/m4;", "bookingServicingErrorFragment", "<init>", "(Ljava/lang/String;Lej/g;Lre/e0;Lre/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lej/g;", "b", "()Lej/g;", PhoneLaunchActivity.TAG, "Lre/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/e0;", "g", "Lre/m4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/m4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.c0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingAcceptConfirmationResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BookingServicingConfirmLoading bookingServicingConfirmLoading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BookingServicingAcceptConfirmationSuccessFragment bookingServicingAcceptConfirmationSuccessFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final BookingServicingErrorFragment bookingServicingErrorFragment;

    public BookingServicingAcceptConfirmationResponseFragment(@NotNull String __typename, BookingServicingConfirmLoading bookingServicingConfirmLoading, BookingServicingAcceptConfirmationSuccessFragment bookingServicingAcceptConfirmationSuccessFragment, BookingServicingErrorFragment bookingServicingErrorFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.bookingServicingConfirmLoading = bookingServicingConfirmLoading;
        this.bookingServicingAcceptConfirmationSuccessFragment = bookingServicingAcceptConfirmationSuccessFragment;
        this.bookingServicingErrorFragment = bookingServicingErrorFragment;
    }

    /* renamed from: a, reason: from getter */
    public final BookingServicingAcceptConfirmationSuccessFragment getBookingServicingAcceptConfirmationSuccessFragment() {
        return this.bookingServicingAcceptConfirmationSuccessFragment;
    }

    /* renamed from: b, reason: from getter */
    public final BookingServicingConfirmLoading getBookingServicingConfirmLoading() {
        return this.bookingServicingConfirmLoading;
    }

    /* renamed from: c, reason: from getter */
    public final BookingServicingErrorFragment getBookingServicingErrorFragment() {
        return this.bookingServicingErrorFragment;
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
        if (!(other instanceof BookingServicingAcceptConfirmationResponseFragment)) {
            return false;
        }
        BookingServicingAcceptConfirmationResponseFragment bookingServicingAcceptConfirmationResponseFragment = (BookingServicingAcceptConfirmationResponseFragment) other;
        return Intrinsics.m123810e(this.__typename, bookingServicingAcceptConfirmationResponseFragment.__typename) && Intrinsics.m123810e(this.bookingServicingConfirmLoading, bookingServicingAcceptConfirmationResponseFragment.bookingServicingConfirmLoading) && Intrinsics.m123810e(this.bookingServicingAcceptConfirmationSuccessFragment, bookingServicingAcceptConfirmationResponseFragment.bookingServicingAcceptConfirmationSuccessFragment) && Intrinsics.m123810e(this.bookingServicingErrorFragment, bookingServicingAcceptConfirmationResponseFragment.bookingServicingErrorFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        BookingServicingConfirmLoading bookingServicingConfirmLoading = this.bookingServicingConfirmLoading;
        int iHashCode2 = (iHashCode + (bookingServicingConfirmLoading == null ? 0 : bookingServicingConfirmLoading.hashCode())) * 31;
        BookingServicingAcceptConfirmationSuccessFragment bookingServicingAcceptConfirmationSuccessFragment = this.bookingServicingAcceptConfirmationSuccessFragment;
        int iHashCode3 = (iHashCode2 + (bookingServicingAcceptConfirmationSuccessFragment == null ? 0 : bookingServicingAcceptConfirmationSuccessFragment.hashCode())) * 31;
        BookingServicingErrorFragment bookingServicingErrorFragment = this.bookingServicingErrorFragment;
        return iHashCode3 + (bookingServicingErrorFragment != null ? bookingServicingErrorFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingAcceptConfirmationResponseFragment(__typename=" + this.__typename + ", bookingServicingConfirmLoading=" + this.bookingServicingConfirmLoading + ", bookingServicingAcceptConfirmationSuccessFragment=" + this.bookingServicingAcceptConfirmationSuccessFragment + ", bookingServicingErrorFragment=" + this.bookingServicingErrorFragment + ")";
    }
}
