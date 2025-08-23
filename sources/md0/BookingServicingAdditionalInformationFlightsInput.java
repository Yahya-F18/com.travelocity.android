package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingAdditionalInformationFlightsInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lmd0/jo;", "", "Lma/w0;", "", CancelUrlParams.airRecordLocatorParam, CancelUrlParams.obid, "tripId", "tripItemId", "tripViewId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jo, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingAdditionalInformationFlightsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airRecordLocator;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> obid;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripViewId;

    public BookingServicingAdditionalInformationFlightsInput() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m152248a() {
        return this.airRecordLocator;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m152249b() {
        return this.obid;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m152250c() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m152251d() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m152252e() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingAdditionalInformationFlightsInput)) {
            return false;
        }
        BookingServicingAdditionalInformationFlightsInput bookingServicingAdditionalInformationFlightsInput = (BookingServicingAdditionalInformationFlightsInput) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingServicingAdditionalInformationFlightsInput.airRecordLocator) && Intrinsics.m123810e(this.obid, bookingServicingAdditionalInformationFlightsInput.obid) && Intrinsics.m123810e(this.tripId, bookingServicingAdditionalInformationFlightsInput.tripId) && Intrinsics.m123810e(this.tripItemId, bookingServicingAdditionalInformationFlightsInput.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingServicingAdditionalInformationFlightsInput.tripViewId);
    }

    public int hashCode() {
        return (((((((this.airRecordLocator.hashCode() * 31) + this.obid.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingAdditionalInformationFlightsInput(airRecordLocator=" + this.airRecordLocator + ", obid=" + this.obid + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }

    public BookingServicingAdditionalInformationFlightsInput(@NotNull AbstractC46506w0<String> airRecordLocator, @NotNull AbstractC46506w0<String> obid, @NotNull AbstractC46506w0<String> tripId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull AbstractC46506w0<String> tripViewId) {
        Intrinsics.checkNotNullParameter(airRecordLocator, "airRecordLocator");
        Intrinsics.checkNotNullParameter(obid, "obid");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.airRecordLocator = airRecordLocator;
        this.obid = obid;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
    }

    public /* synthetic */ BookingServicingAdditionalInformationFlightsInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
