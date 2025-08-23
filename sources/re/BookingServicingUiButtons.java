package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingUiButtons.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/we;", "Lma/m0;", "", "__typename", "Lre/ye;", "bookingServicingUiPrimaryButton", "Lre/cf;", "bookingServicingUiSecondaryButton", "Lre/gf;", "bookingServicingUiTertiaryButton", "<init>", "(Ljava/lang/String;Lre/ye;Lre/cf;Lre/gf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lre/ye;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/ye;", PhoneLaunchActivity.TAG, "Lre/cf;", "b", "()Lre/cf;", "g", "Lre/gf;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/gf;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.we, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingUiButtons implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final BookingServicingUiPrimaryButton bookingServicingUiPrimaryButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BookingServicingUiSecondaryButton bookingServicingUiSecondaryButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final BookingServicingUiTertiaryButton bookingServicingUiTertiaryButton;

    public BookingServicingUiButtons(@NotNull String __typename, BookingServicingUiPrimaryButton c65218ye, BookingServicingUiSecondaryButton c64193cf, BookingServicingUiTertiaryButton c64377gf) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.bookingServicingUiPrimaryButton = c65218ye;
        this.bookingServicingUiSecondaryButton = c64193cf;
        this.bookingServicingUiTertiaryButton = c64377gf;
    }

    /* renamed from: a, reason: from getter */
    public final BookingServicingUiPrimaryButton getBookingServicingUiPrimaryButton() {
        return this.bookingServicingUiPrimaryButton;
    }

    /* renamed from: b, reason: from getter */
    public final BookingServicingUiSecondaryButton getBookingServicingUiSecondaryButton() {
        return this.bookingServicingUiSecondaryButton;
    }

    /* renamed from: c, reason: from getter */
    public final BookingServicingUiTertiaryButton getBookingServicingUiTertiaryButton() {
        return this.bookingServicingUiTertiaryButton;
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
        if (!(other instanceof BookingServicingUiButtons)) {
            return false;
        }
        BookingServicingUiButtons bookingServicingUiButtons = (BookingServicingUiButtons) other;
        return Intrinsics.m123810e(this.__typename, bookingServicingUiButtons.__typename) && Intrinsics.m123810e(this.bookingServicingUiPrimaryButton, bookingServicingUiButtons.bookingServicingUiPrimaryButton) && Intrinsics.m123810e(this.bookingServicingUiSecondaryButton, bookingServicingUiButtons.bookingServicingUiSecondaryButton) && Intrinsics.m123810e(this.bookingServicingUiTertiaryButton, bookingServicingUiButtons.bookingServicingUiTertiaryButton);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        BookingServicingUiPrimaryButton c65218ye = this.bookingServicingUiPrimaryButton;
        int iHashCode2 = (iHashCode + (c65218ye == null ? 0 : c65218ye.hashCode())) * 31;
        BookingServicingUiSecondaryButton c64193cf = this.bookingServicingUiSecondaryButton;
        int iHashCode3 = (iHashCode2 + (c64193cf == null ? 0 : c64193cf.hashCode())) * 31;
        BookingServicingUiTertiaryButton c64377gf = this.bookingServicingUiTertiaryButton;
        return iHashCode3 + (c64377gf != null ? c64377gf.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingUiButtons(__typename=" + this.__typename + ", bookingServicingUiPrimaryButton=" + this.bookingServicingUiPrimaryButton + ", bookingServicingUiSecondaryButton=" + this.bookingServicingUiSecondaryButton + ", bookingServicingUiTertiaryButton=" + this.bookingServicingUiTertiaryButton + ")";
    }
}
