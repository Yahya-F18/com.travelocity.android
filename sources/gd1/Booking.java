package gd1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Booking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lgd1/a;", "", "", "orderId", "Lgd1/e;", "transactionStatus", "<init>", "(Ljava/lang/String;Lgd1/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getOrderId", "setOrderId", "(Ljava/lang/String;)V", "b", "Lgd1/e;", "getTransactionStatus", "()Lgd1/e;", "setTransactionStatus", "(Lgd1/e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "reviews_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gd1.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Booking {

    /* renamed from: d */
    public static final int f109523d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("order_id")
    @NotNull
    public String orderId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("transaction_status")
    @NotNull
    public EnumC29355e transactionStatus;

    public Booking(@NotNull String orderId, @NotNull EnumC29355e transactionStatus) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        this.orderId = orderId;
        this.transactionStatus = transactionStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Booking)) {
            return false;
        }
        Booking booking = (Booking) other;
        return Intrinsics.m123810e(this.orderId, booking.orderId) && this.transactionStatus == booking.transactionStatus;
    }

    public int hashCode() {
        return (this.orderId.hashCode() * 31) + this.transactionStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "Booking(orderId=" + this.orderId + ", transactionStatus=" + this.transactionStatus + ")";
    }
}
