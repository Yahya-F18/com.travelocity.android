package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsCancellationAttributes.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B/\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u001b¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "", "", "", "orderLineNumbers", CancelUrlParams.orderNumber, "penaltyAmount", "refundAmount", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOrderLineNumbers", "Ljava/lang/String;", "getOrderNumber", "getPenaltyAmount", "getRefundAmount", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsCancellationAttributes {
    private final List<String> orderLineNumbers;

    @NotNull
    private final String orderNumber;

    @NotNull
    private final String penaltyAmount;

    @NotNull
    private final String refundAmount;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(C66302x2.f265857a), null, null, null};

    /* compiled from: SDUITripsCancellationAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsCancellationAttributes> serializer() {
            return SDUITripsCancellationAttributes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsCancellationAttributes(int i14, List list, String str, String str2, String str3, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsCancellationAttributes$$serializer.INSTANCE.getDescriptor());
        }
        this.orderLineNumbers = list;
        this.orderNumber = str;
        this.penaltyAmount = str2;
        this.refundAmount = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsCancellationAttributes copy$default(SDUITripsCancellationAttributes sDUITripsCancellationAttributes, List list, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUITripsCancellationAttributes.orderLineNumbers;
        }
        if ((i14 & 2) != 0) {
            str = sDUITripsCancellationAttributes.orderNumber;
        }
        if ((i14 & 4) != 0) {
            str2 = sDUITripsCancellationAttributes.penaltyAmount;
        }
        if ((i14 & 8) != 0) {
            str3 = sDUITripsCancellationAttributes.refundAmount;
        }
        return sDUITripsCancellationAttributes.copy(list, str, str2, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsCancellationAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, $childSerializers[0], self.orderLineNumbers);
        output.mo196984w(serialDesc, 1, self.orderNumber);
        output.mo196984w(serialDesc, 2, self.penaltyAmount);
        output.mo196984w(serialDesc, 3, self.refundAmount);
    }

    public final List<String> component1() {
        return this.orderLineNumbers;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPenaltyAmount() {
        return this.penaltyAmount;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRefundAmount() {
        return this.refundAmount;
    }

    @NotNull
    public final SDUITripsCancellationAttributes copy(List<String> orderLineNumbers, @NotNull String orderNumber, @NotNull String penaltyAmount, @NotNull String refundAmount) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(penaltyAmount, "penaltyAmount");
        Intrinsics.checkNotNullParameter(refundAmount, "refundAmount");
        return new SDUITripsCancellationAttributes(orderLineNumbers, orderNumber, penaltyAmount, refundAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsCancellationAttributes)) {
            return false;
        }
        SDUITripsCancellationAttributes sDUITripsCancellationAttributes = (SDUITripsCancellationAttributes) other;
        return Intrinsics.m123810e(this.orderLineNumbers, sDUITripsCancellationAttributes.orderLineNumbers) && Intrinsics.m123810e(this.orderNumber, sDUITripsCancellationAttributes.orderNumber) && Intrinsics.m123810e(this.penaltyAmount, sDUITripsCancellationAttributes.penaltyAmount) && Intrinsics.m123810e(this.refundAmount, sDUITripsCancellationAttributes.refundAmount);
    }

    public final List<String> getOrderLineNumbers() {
        return this.orderLineNumbers;
    }

    @NotNull
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final String getPenaltyAmount() {
        return this.penaltyAmount;
    }

    @NotNull
    public final String getRefundAmount() {
        return this.refundAmount;
    }

    public int hashCode() {
        List<String> list = this.orderLineNumbers;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + this.orderNumber.hashCode()) * 31) + this.penaltyAmount.hashCode()) * 31) + this.refundAmount.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsCancellationAttributes(orderLineNumbers=" + this.orderLineNumbers + ", orderNumber=" + this.orderNumber + ", penaltyAmount=" + this.penaltyAmount + ", refundAmount=" + this.refundAmount + ")";
    }

    public SDUITripsCancellationAttributes(List<String> list, @NotNull String orderNumber, @NotNull String penaltyAmount, @NotNull String refundAmount) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(penaltyAmount, "penaltyAmount");
        Intrinsics.checkNotNullParameter(refundAmount, "refundAmount");
        this.orderLineNumbers = list;
        this.orderNumber = orderNumber;
        this.penaltyAmount = penaltyAmount;
        this.refundAmount = refundAmount;
    }
}
