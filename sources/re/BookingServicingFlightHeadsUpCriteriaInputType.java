package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightHeadsUpCriteriaInputType.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lre/f5;", "Lma/m0;", "", CancelUrlParams.airRecordLocatorParam, CancelUrlParams.obid, "tripId", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.f5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingFlightHeadsUpCriteriaInputType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airRecordLocator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String obid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String tripId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    public BookingServicingFlightHeadsUpCriteriaInputType(String str, String str2, String str3, String str4, String str5) {
        this.airRecordLocator = str;
        this.obid = str2;
        this.tripId = str3;
        this.tripItemId = str4;
        this.tripViewId = str5;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    /* renamed from: b, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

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
        if (!(other instanceof BookingServicingFlightHeadsUpCriteriaInputType)) {
            return false;
        }
        BookingServicingFlightHeadsUpCriteriaInputType bookingServicingFlightHeadsUpCriteriaInputType = (BookingServicingFlightHeadsUpCriteriaInputType) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingServicingFlightHeadsUpCriteriaInputType.airRecordLocator) && Intrinsics.m123810e(this.obid, bookingServicingFlightHeadsUpCriteriaInputType.obid) && Intrinsics.m123810e(this.tripId, bookingServicingFlightHeadsUpCriteriaInputType.tripId) && Intrinsics.m123810e(this.tripItemId, bookingServicingFlightHeadsUpCriteriaInputType.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingServicingFlightHeadsUpCriteriaInputType.tripViewId);
    }

    public int hashCode() {
        String str = this.airRecordLocator;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.obid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tripItemId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tripViewId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightHeadsUpCriteriaInputType(airRecordLocator=" + this.airRecordLocator + ", obid=" + this.obid + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }
}
