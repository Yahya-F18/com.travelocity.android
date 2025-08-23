package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingLodgingHeadsUpCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lmd0/wr;", "", "", CancelUrlParams.orderLineGuid, CancelUrlParams.orderNumber, "tripId", "Lma/w0;", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lma/w0;", "()Lma/w0;", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wr, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingLodgingHeadsUpCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderLineGuid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripViewId;

    public BookingServicingLodgingHeadsUpCriteriaInput(@NotNull String orderLineGuid, @NotNull String orderNumber, @NotNull String tripId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull AbstractC46506w0<String> tripViewId) {
        Intrinsics.checkNotNullParameter(orderLineGuid, "orderLineGuid");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.orderLineGuid = orderLineGuid;
        this.orderNumber = orderNumber;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getOrderLineGuid() {
        return this.orderLineGuid;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m161876d() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m161877e() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingLodgingHeadsUpCriteriaInput)) {
            return false;
        }
        BookingServicingLodgingHeadsUpCriteriaInput bookingServicingLodgingHeadsUpCriteriaInput = (BookingServicingLodgingHeadsUpCriteriaInput) other;
        return Intrinsics.m123810e(this.orderLineGuid, bookingServicingLodgingHeadsUpCriteriaInput.orderLineGuid) && Intrinsics.m123810e(this.orderNumber, bookingServicingLodgingHeadsUpCriteriaInput.orderNumber) && Intrinsics.m123810e(this.tripId, bookingServicingLodgingHeadsUpCriteriaInput.tripId) && Intrinsics.m123810e(this.tripItemId, bookingServicingLodgingHeadsUpCriteriaInput.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingServicingLodgingHeadsUpCriteriaInput.tripViewId);
    }

    public int hashCode() {
        return (((((((this.orderLineGuid.hashCode() * 31) + this.orderNumber.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingLodgingHeadsUpCriteriaInput(orderLineGuid=" + this.orderLineGuid + ", orderNumber=" + this.orderNumber + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }

    public /* synthetic */ BookingServicingLodgingHeadsUpCriteriaInput(String str, String str2, String str3, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
