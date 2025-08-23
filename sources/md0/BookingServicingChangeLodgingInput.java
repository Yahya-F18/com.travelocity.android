package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingChangeLodgingInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lmd0/gp;", "", "", CancelUrlParams.orderLineGuid, CancelUrlParams.orderNumber, "tripId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gp, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingChangeLodgingInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderLineGuid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    public BookingServicingChangeLodgingInput(@NotNull String orderLineGuid, @NotNull String orderNumber, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(orderLineGuid, "orderLineGuid");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.orderLineGuid = orderLineGuid;
        this.orderNumber = orderNumber;
        this.tripId = tripId;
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingChangeLodgingInput)) {
            return false;
        }
        BookingServicingChangeLodgingInput bookingServicingChangeLodgingInput = (BookingServicingChangeLodgingInput) other;
        return Intrinsics.m123810e(this.orderLineGuid, bookingServicingChangeLodgingInput.orderLineGuid) && Intrinsics.m123810e(this.orderNumber, bookingServicingChangeLodgingInput.orderNumber) && Intrinsics.m123810e(this.tripId, bookingServicingChangeLodgingInput.tripId);
    }

    public int hashCode() {
        return (((this.orderLineGuid.hashCode() * 31) + this.orderNumber.hashCode()) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingChangeLodgingInput(orderLineGuid=" + this.orderLineGuid + ", orderNumber=" + this.orderNumber + ", tripId=" + this.tripId + ")";
    }
}
