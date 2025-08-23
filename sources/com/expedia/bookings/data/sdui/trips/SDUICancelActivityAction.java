package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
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

/* compiled from: SDUITripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J>\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010!¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelActivityAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "", "", "orderLineNumbers", CancelUrlParams.orderNumber, "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUICancelActivityAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUICancelActivityAction;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Ljava/util/List;", "getOrderLineNumbers", "Ljava/lang/String;", "getOrderNumber", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUICancelActivityAction extends SDUITripsDialogButtonAction {

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final List<String> orderLineNumbers;

    @NotNull
    private final String orderNumber;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(C66302x2.f265857a), null};

    /* compiled from: SDUITripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelActivityAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUICancelActivityAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUICancelActivityAction> serializer() {
            return SDUICancelActivityAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUICancelActivityAction(int i14, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, List list, String str, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUICancelActivityAction$$serializer.INSTANCE.getDescriptor());
        }
        this.analytics = sDUIAnalytics;
        this.item = sDUITripItem;
        this.orderLineNumbers = list;
        this.orderNumber = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUICancelActivityAction copy$default(SDUICancelActivityAction sDUICancelActivityAction, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUICancelActivityAction.analytics;
        }
        if ((i14 & 2) != 0) {
            sDUITripItem = sDUICancelActivityAction.item;
        }
        if ((i14 & 4) != 0) {
            list = sDUICancelActivityAction.orderLineNumbers;
        }
        if ((i14 & 8) != 0) {
            str = sDUICancelActivityAction.orderNumber;
        }
        return sDUICancelActivityAction.copy(sDUIAnalytics, sDUITripItem, list, str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUICancelActivityAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsDialogButtonAction.write$Self(self, output, serialDesc);
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
        output.mo196976o(serialDesc, 1, SDUITripItem$$serializer.INSTANCE, self.item);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.orderLineNumbers);
        output.mo196984w(serialDesc, 3, self.orderNumber);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final List<String> component3() {
        return this.orderLineNumbers;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final SDUICancelActivityAction copy(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        return new SDUICancelActivityAction(analytics, item, orderLineNumbers, orderNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICancelActivityAction)) {
            return false;
        }
        SDUICancelActivityAction sDUICancelActivityAction = (SDUICancelActivityAction) other;
        return Intrinsics.m123810e(this.analytics, sDUICancelActivityAction.analytics) && Intrinsics.m123810e(this.item, sDUICancelActivityAction.item) && Intrinsics.m123810e(this.orderLineNumbers, sDUICancelActivityAction.orderLineNumbers) && Intrinsics.m123810e(this.orderNumber, sDUICancelActivityAction.orderNumber);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final List<String> getOrderLineNumbers() {
        return this.orderLineNumbers;
    }

    @NotNull
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public int hashCode() {
        return (((((this.analytics.hashCode() * 31) + this.item.hashCode()) * 31) + this.orderLineNumbers.hashCode()) * 31) + this.orderNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUICancelActivityAction(analytics=" + this.analytics + ", item=" + this.item + ", orderLineNumbers=" + this.orderLineNumbers + ", orderNumber=" + this.orderNumber + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUICancelActivityAction(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers, @NotNull String orderNumber) {
        super(null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.analytics = analytics;
        this.item = item;
        this.orderLineNumbers = orderLineNumbers;
        this.orderNumber = orderNumber;
    }
}
