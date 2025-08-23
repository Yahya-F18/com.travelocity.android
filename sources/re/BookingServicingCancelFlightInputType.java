package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC51553xo;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCancelFlightInputType.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u0019\u0010\r¨\u0006\""}, m122960d2 = {"Lre/g1;", "Lma/m0;", "", CancelUrlParams.airRecordLocatorParam, "Lmd0/xo;", CancelUrlParams.cancelTypeParam, CancelUrlParams.obid, "tripId", "tripViewId", "tripItemId", "<init>", "(Ljava/lang/String;Lmd0/xo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/xo;", "b", "()Lmd0/xo;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.g1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingCancelFlightInputType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String airRecordLocator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC51553xo cancelType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String obid;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    public BookingServicingCancelFlightInputType(@NotNull String airRecordLocator, @NotNull EnumC51553xo cancelType, String str, @NotNull String tripId, String str2, String str3) {
        Intrinsics.checkNotNullParameter(airRecordLocator, "airRecordLocator");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.airRecordLocator = airRecordLocator;
        this.cancelType = cancelType;
        this.obid = str;
        this.tripId = tripId;
        this.tripViewId = str2;
        this.tripItemId = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC51553xo getCancelType() {
        return this.cancelType;
    }

    /* renamed from: c, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: e, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCancelFlightInputType)) {
            return false;
        }
        BookingServicingCancelFlightInputType bookingServicingCancelFlightInputType = (BookingServicingCancelFlightInputType) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingServicingCancelFlightInputType.airRecordLocator) && this.cancelType == bookingServicingCancelFlightInputType.cancelType && Intrinsics.m123810e(this.obid, bookingServicingCancelFlightInputType.obid) && Intrinsics.m123810e(this.tripId, bookingServicingCancelFlightInputType.tripId) && Intrinsics.m123810e(this.tripViewId, bookingServicingCancelFlightInputType.tripViewId) && Intrinsics.m123810e(this.tripItemId, bookingServicingCancelFlightInputType.tripItemId);
    }

    /* renamed from: f, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        int iHashCode = ((this.airRecordLocator.hashCode() * 31) + this.cancelType.hashCode()) * 31;
        String str = this.obid;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tripId.hashCode()) * 31;
        String str2 = this.tripViewId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripItemId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingCancelFlightInputType(airRecordLocator=" + this.airRecordLocator + ", cancelType=" + this.cancelType + ", obid=" + this.obid + ", tripId=" + this.tripId + ", tripViewId=" + this.tripViewId + ", tripItemId=" + this.tripItemId + ")";
    }
}
