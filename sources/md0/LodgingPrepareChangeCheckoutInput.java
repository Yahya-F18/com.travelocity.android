package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPrepareChangeCheckoutInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/i22;", "", "", CancelUrlParams.orderLineGuid, CancelUrlParams.orderNumber, "Lmd0/t13;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/t13;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/t13;", "()Lmd0/t13;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.i22, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class LodgingPrepareChangeCheckoutInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderLineGuid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String orderNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyNaturalKeyInput propertyNaturalKey;

    public LodgingPrepareChangeCheckoutInput(@NotNull String orderLineGuid, @NotNull String orderNumber, @NotNull PropertyNaturalKeyInput propertyNaturalKey) {
        Intrinsics.checkNotNullParameter(orderLineGuid, "orderLineGuid");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
        this.orderLineGuid = orderLineGuid;
        this.orderNumber = orderNumber;
        this.propertyNaturalKey = propertyNaturalKey;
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
    public final PropertyNaturalKeyInput getPropertyNaturalKey() {
        return this.propertyNaturalKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPrepareChangeCheckoutInput)) {
            return false;
        }
        LodgingPrepareChangeCheckoutInput lodgingPrepareChangeCheckoutInput = (LodgingPrepareChangeCheckoutInput) other;
        return Intrinsics.m123810e(this.orderLineGuid, lodgingPrepareChangeCheckoutInput.orderLineGuid) && Intrinsics.m123810e(this.orderNumber, lodgingPrepareChangeCheckoutInput.orderNumber) && Intrinsics.m123810e(this.propertyNaturalKey, lodgingPrepareChangeCheckoutInput.propertyNaturalKey);
    }

    public int hashCode() {
        return (((this.orderLineGuid.hashCode() * 31) + this.orderNumber.hashCode()) * 31) + this.propertyNaturalKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingPrepareChangeCheckoutInput(orderLineGuid=" + this.orderLineGuid + ", orderNumber=" + this.orderNumber + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
    }
}
