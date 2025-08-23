package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCancellationAttributesInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lmd0/ht3;", "", "Lma/w0;", "", "", "orderLineNumbers", CancelUrlParams.orderNumber, "penaltyAmount", "refundAmount", "refundInCash", "refundInPoints", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ht3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsCancellationAttributesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> orderLineNumbers;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> orderNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> penaltyAmount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> refundAmount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> refundInCash;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> refundInPoints;

    public TripsCancellationAttributesInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<String>> m151244a() {
        return this.orderLineNumbers;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m151245b() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m151246c() {
        return this.penaltyAmount;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m151247d() {
        return this.refundAmount;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m151248e() {
        return this.refundInCash;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancellationAttributesInput)) {
            return false;
        }
        TripsCancellationAttributesInput tripsCancellationAttributesInput = (TripsCancellationAttributesInput) other;
        return Intrinsics.m123810e(this.orderLineNumbers, tripsCancellationAttributesInput.orderLineNumbers) && Intrinsics.m123810e(this.orderNumber, tripsCancellationAttributesInput.orderNumber) && Intrinsics.m123810e(this.penaltyAmount, tripsCancellationAttributesInput.penaltyAmount) && Intrinsics.m123810e(this.refundAmount, tripsCancellationAttributesInput.refundAmount) && Intrinsics.m123810e(this.refundInCash, tripsCancellationAttributesInput.refundInCash) && Intrinsics.m123810e(this.refundInPoints, tripsCancellationAttributesInput.refundInPoints);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m151249f() {
        return this.refundInPoints;
    }

    public int hashCode() {
        return (((((((((this.orderLineNumbers.hashCode() * 31) + this.orderNumber.hashCode()) * 31) + this.penaltyAmount.hashCode()) * 31) + this.refundAmount.hashCode()) * 31) + this.refundInCash.hashCode()) * 31) + this.refundInPoints.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancellationAttributesInput(orderLineNumbers=" + this.orderLineNumbers + ", orderNumber=" + this.orderNumber + ", penaltyAmount=" + this.penaltyAmount + ", refundAmount=" + this.refundAmount + ", refundInCash=" + this.refundInCash + ", refundInPoints=" + this.refundInPoints + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsCancellationAttributesInput(@NotNull AbstractC46506w0<? extends List<String>> orderLineNumbers, @NotNull AbstractC46506w0<String> orderNumber, @NotNull AbstractC46506w0<String> penaltyAmount, @NotNull AbstractC46506w0<String> refundAmount, @NotNull AbstractC46506w0<String> refundInCash, @NotNull AbstractC46506w0<String> refundInPoints) {
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(penaltyAmount, "penaltyAmount");
        Intrinsics.checkNotNullParameter(refundAmount, "refundAmount");
        Intrinsics.checkNotNullParameter(refundInCash, "refundInCash");
        Intrinsics.checkNotNullParameter(refundInPoints, "refundInPoints");
        this.orderLineNumbers = orderLineNumbers;
        this.orderNumber = orderNumber;
        this.penaltyAmount = penaltyAmount;
        this.refundAmount = refundAmount;
        this.refundInCash = refundInCash;
        this.refundInPoints = refundInPoints;
    }

    public /* synthetic */ TripsCancellationAttributesInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
