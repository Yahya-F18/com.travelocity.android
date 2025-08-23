package z22;

import as.FlightsSeatInfoFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatMapData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0011¨\u0006+"}, m122960d2 = {"Lz22/i0;", "", "Las/k4$c;", "priceInfoSummary", "Las/k4$b;", "closeSeatButton", "Las/k4$d;", "selectSeatButton", "Las/k4$e;", "unSelectSeatButton", "Las/k4$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "", "ancillaryToken", "<init>", "(Las/k4$c;Las/k4$b;Las/k4$d;Las/k4$e;Las/k4$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/k4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las/k4$c;", "b", "Las/k4$b;", "()Las/k4$b;", "Las/k4$d;", "d", "()Las/k4$d;", "Las/k4$e;", "e", "()Las/k4$e;", "Las/k4$a;", "()Las/k4$a;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getAncillaryToken", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.i0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final FlightsSeatInfoFragment.CloseSeat closeSeatButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsSeatInfoFragment.SelectSeat selectSeatButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsSeatInfoFragment.UnselectSeat unSelectSeatButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FlightsSeatInfoFragment.Amenities amenities;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String ancillaryToken;

    public SeatInfo(FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary, FlightsSeatInfoFragment.CloseSeat closeSeat, FlightsSeatInfoFragment.SelectSeat selectSeat, FlightsSeatInfoFragment.UnselectSeat unselectSeat, FlightsSeatInfoFragment.Amenities amenities, String str) {
        this.priceInfoSummary = priceInfoSummary;
        this.closeSeatButton = closeSeat;
        this.selectSeatButton = selectSeat;
        this.unSelectSeatButton = unselectSeat;
        this.amenities = amenities;
        this.ancillaryToken = str;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsSeatInfoFragment.Amenities getAmenities() {
        return this.amenities;
    }

    /* renamed from: b, reason: from getter */
    public final FlightsSeatInfoFragment.CloseSeat getCloseSeatButton() {
        return this.closeSeatButton;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsSeatInfoFragment.PriceInfoSummary getPriceInfoSummary() {
        return this.priceInfoSummary;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsSeatInfoFragment.SelectSeat getSelectSeatButton() {
        return this.selectSeatButton;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsSeatInfoFragment.UnselectSeat getUnSelectSeatButton() {
        return this.unSelectSeatButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatInfo)) {
            return false;
        }
        SeatInfo seatInfo = (SeatInfo) other;
        return Intrinsics.m123810e(this.priceInfoSummary, seatInfo.priceInfoSummary) && Intrinsics.m123810e(this.closeSeatButton, seatInfo.closeSeatButton) && Intrinsics.m123810e(this.selectSeatButton, seatInfo.selectSeatButton) && Intrinsics.m123810e(this.unSelectSeatButton, seatInfo.unSelectSeatButton) && Intrinsics.m123810e(this.amenities, seatInfo.amenities) && Intrinsics.m123810e(this.ancillaryToken, seatInfo.ancillaryToken);
    }

    public int hashCode() {
        FlightsSeatInfoFragment.PriceInfoSummary priceInfoSummary = this.priceInfoSummary;
        int iHashCode = (priceInfoSummary == null ? 0 : priceInfoSummary.hashCode()) * 31;
        FlightsSeatInfoFragment.CloseSeat closeSeat = this.closeSeatButton;
        int iHashCode2 = (iHashCode + (closeSeat == null ? 0 : closeSeat.hashCode())) * 31;
        FlightsSeatInfoFragment.SelectSeat selectSeat = this.selectSeatButton;
        int iHashCode3 = (iHashCode2 + (selectSeat == null ? 0 : selectSeat.hashCode())) * 31;
        FlightsSeatInfoFragment.UnselectSeat unselectSeat = this.unSelectSeatButton;
        int iHashCode4 = (iHashCode3 + (unselectSeat == null ? 0 : unselectSeat.hashCode())) * 31;
        FlightsSeatInfoFragment.Amenities amenities = this.amenities;
        int iHashCode5 = (iHashCode4 + (amenities == null ? 0 : amenities.hashCode())) * 31;
        String str = this.ancillaryToken;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeatInfo(priceInfoSummary=" + this.priceInfoSummary + ", closeSeatButton=" + this.closeSeatButton + ", selectSeatButton=" + this.selectSeatButton + ", unSelectSeatButton=" + this.unSelectSeatButton + ", amenities=" + this.amenities + ", ancillaryToken=" + this.ancillaryToken + ")";
    }
}
