package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingAcceptFlightInputType.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lre/i0;", "Lma/m0;", "", CancelUrlParams.airRecordLocatorParam, CancelUrlParams.obid, "tripId", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.i0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingAcceptFlightInputType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String airRecordLocator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String obid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    public BookingServicingAcceptFlightInputType(@NotNull String airRecordLocator, String str, @NotNull String tripId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(airRecordLocator, "airRecordLocator");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.airRecordLocator = airRecordLocator;
        this.obid = str;
        this.tripId = tripId;
        this.tripItemId = str2;
        this.tripViewId = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    /* renamed from: b, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: d, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    /* renamed from: e, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingAcceptFlightInputType)) {
            return false;
        }
        BookingServicingAcceptFlightInputType bookingServicingAcceptFlightInputType = (BookingServicingAcceptFlightInputType) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingServicingAcceptFlightInputType.airRecordLocator) && Intrinsics.m123810e(this.obid, bookingServicingAcceptFlightInputType.obid) && Intrinsics.m123810e(this.tripId, bookingServicingAcceptFlightInputType.tripId) && Intrinsics.m123810e(this.tripItemId, bookingServicingAcceptFlightInputType.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingServicingAcceptFlightInputType.tripViewId);
    }

    public int hashCode() {
        int iHashCode = this.airRecordLocator.hashCode() * 31;
        String str = this.obid;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tripId.hashCode()) * 31;
        String str2 = this.tripItemId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripViewId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingAcceptFlightInputType(airRecordLocator=" + this.airRecordLocator + ", obid=" + this.obid + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }
}
