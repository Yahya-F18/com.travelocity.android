package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCancelFlightInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u0019R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\u0019R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, m122960d2 = {"Lmd0/to;", "", "Lma/w0;", "", CancelUrlParams.airRecordLocatorParam, "Lmd0/xo;", CancelUrlParams.cancelTypeParam, CancelUrlParams.obid, "tripId", "tripItemId", "tripViewId", "", "useCache", "<init>", "(Lma/w0;Lmd0/xo;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/xo;", "()Lmd0/xo;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.to, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingCancelFlightInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airRecordLocator;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC51553xo cancelType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> obid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripViewId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> useCache;

    public BookingServicingCancelFlightInput(@NotNull AbstractC46506w0<String> airRecordLocator, @NotNull EnumC51553xo cancelType, @NotNull AbstractC46506w0<String> obid, @NotNull String tripId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull AbstractC46506w0<String> tripViewId, @NotNull AbstractC46506w0<Boolean> useCache) {
        Intrinsics.checkNotNullParameter(airRecordLocator, "airRecordLocator");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        Intrinsics.checkNotNullParameter(obid, "obid");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(useCache, "useCache");
        this.airRecordLocator = airRecordLocator;
        this.cancelType = cancelType;
        this.obid = obid;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
        this.useCache = useCache;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m158690a() {
        return this.airRecordLocator;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC51553xo getCancelType() {
        return this.cancelType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m158692c() {
        return this.obid;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m158694e() {
        return this.tripItemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCancelFlightInput)) {
            return false;
        }
        BookingServicingCancelFlightInput bookingServicingCancelFlightInput = (BookingServicingCancelFlightInput) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingServicingCancelFlightInput.airRecordLocator) && this.cancelType == bookingServicingCancelFlightInput.cancelType && Intrinsics.m123810e(this.obid, bookingServicingCancelFlightInput.obid) && Intrinsics.m123810e(this.tripId, bookingServicingCancelFlightInput.tripId) && Intrinsics.m123810e(this.tripItemId, bookingServicingCancelFlightInput.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingServicingCancelFlightInput.tripViewId) && Intrinsics.m123810e(this.useCache, bookingServicingCancelFlightInput.useCache);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m158695f() {
        return this.tripViewId;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<Boolean> m158696g() {
        return this.useCache;
    }

    public int hashCode() {
        return (((((((((((this.airRecordLocator.hashCode() * 31) + this.cancelType.hashCode()) * 31) + this.obid.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode()) * 31) + this.useCache.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingCancelFlightInput(airRecordLocator=" + this.airRecordLocator + ", cancelType=" + this.cancelType + ", obid=" + this.obid + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", useCache=" + this.useCache + ")";
    }

    public /* synthetic */ BookingServicingCancelFlightInput(AbstractC46506w0 abstractC46506w0, EnumC51553xo enumC51553xo, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, enumC51553xo, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
