package h61;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Booking.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0011B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lh61/a;", "", "", "orderId", "Lh61/g;", "transactionStatus", "<init>", "(Ljava/lang/String;Lh61/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getOrderId", "setOrderId", "(Ljava/lang/String;)V", "b", "Lh61/g;", "getTransactionStatus", "()Lh61/g;", "setTransactionStatus", "(Lh61/g;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h61.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Booking {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("order_id")
    public String orderId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("transaction_status")
    @NotNull
    public EnumC31454g transactionStatus;

    public Booking(String str, @NotNull EnumC31454g transactionStatus) {
        Intrinsics.checkNotNullParameter(transactionStatus, "transactionStatus");
        this.orderId = str;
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
        String str = this.orderId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.transactionStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "Booking(orderId=" + this.orderId + ", transactionStatus=" + this.transactionStatus + ")";
    }

    public /* synthetic */ Booking(String str, EnumC31454g enumC31454g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, enumC31454g);
    }
}
