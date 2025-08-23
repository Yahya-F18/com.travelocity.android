package xf3;

import bg3.ReshopTripData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.BookingChangeFlightInputType;

/* compiled from: ReshopAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lxf3/f;", "", "Lre/y;", "bookingChangeFlightInputType", "Lxf3/g;", "flightSearchInputs", "Lbg3/c;", "tripData", "<init>", "(Lre/y;Lxf3/g;Lbg3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/y;", "()Lre/y;", "b", "Lbg3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbg3/c;", "Lxf3/g;", "()Lxf3/g;", "common_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xf3.f, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class ReshopInputs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final BookingChangeFlightInputType bookingChangeFlightInputType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ReshopTripData tripData;

    public ReshopInputs() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final BookingChangeFlightInputType getBookingChangeFlightInputType() {
        return this.bookingChangeFlightInputType;
    }

    /* renamed from: b */
    public final C82680g m261168b() {
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final ReshopTripData getTripData() {
        return this.tripData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReshopInputs)) {
            return false;
        }
        ReshopInputs reshopInputs = (ReshopInputs) other;
        return Intrinsics.m123810e(this.bookingChangeFlightInputType, reshopInputs.bookingChangeFlightInputType) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.tripData, reshopInputs.tripData);
    }

    public int hashCode() {
        BookingChangeFlightInputType bookingChangeFlightInputType = this.bookingChangeFlightInputType;
        int iHashCode = (bookingChangeFlightInputType == null ? 0 : bookingChangeFlightInputType.hashCode()) * 961;
        ReshopTripData reshopTripData = this.tripData;
        return iHashCode + (reshopTripData != null ? reshopTripData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReshopInputs(bookingChangeFlightInputType=" + this.bookingChangeFlightInputType + ", flightSearchInputs=" + ((Object) null) + ", tripData=" + this.tripData + ")";
    }

    public ReshopInputs(BookingChangeFlightInputType bookingChangeFlightInputType, C82680g c82680g, ReshopTripData reshopTripData) {
        this.bookingChangeFlightInputType = bookingChangeFlightInputType;
        this.tripData = reshopTripData;
    }

    public /* synthetic */ ReshopInputs(BookingChangeFlightInputType bookingChangeFlightInputType, C82680g c82680g, ReshopTripData reshopTripData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bookingChangeFlightInputType, (i14 & 2) != 0 ? null : c82680g, (i14 & 4) != 0 ? null : reshopTripData);
    }
}
