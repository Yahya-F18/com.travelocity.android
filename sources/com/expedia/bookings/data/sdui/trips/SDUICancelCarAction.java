package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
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
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ4\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001e¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelCarAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "", "", "orderLineNumbers", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUICancelCarAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component3", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUICancelCarAction;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Ljava/util/List;", "getOrderLineNumbers", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUICancelCarAction extends SDUITripsDialogButtonAction {

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final List<String> orderLineNumbers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(C66302x2.f265857a)};

    /* compiled from: SDUITripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelCarAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUICancelCarAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUICancelCarAction> serializer() {
            return SDUICancelCarAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUICancelCarAction(int i14, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, List list, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUICancelCarAction$$serializer.INSTANCE.getDescriptor());
        }
        this.analytics = sDUIAnalytics;
        this.item = sDUITripItem;
        this.orderLineNumbers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUICancelCarAction copy$default(SDUICancelCarAction sDUICancelCarAction, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUICancelCarAction.analytics;
        }
        if ((i14 & 2) != 0) {
            sDUITripItem = sDUICancelCarAction.item;
        }
        if ((i14 & 4) != 0) {
            list = sDUICancelCarAction.orderLineNumbers;
        }
        return sDUICancelCarAction.copy(sDUIAnalytics, sDUITripItem, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUICancelCarAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsDialogButtonAction.write$Self(self, output, serialDesc);
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
        output.mo196976o(serialDesc, 1, SDUITripItem$$serializer.INSTANCE, self.item);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.orderLineNumbers);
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
    public final SDUICancelCarAction copy(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        return new SDUICancelCarAction(analytics, item, orderLineNumbers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICancelCarAction)) {
            return false;
        }
        SDUICancelCarAction sDUICancelCarAction = (SDUICancelCarAction) other;
        return Intrinsics.m123810e(this.analytics, sDUICancelCarAction.analytics) && Intrinsics.m123810e(this.item, sDUICancelCarAction.item) && Intrinsics.m123810e(this.orderLineNumbers, sDUICancelCarAction.orderLineNumbers);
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

    public int hashCode() {
        return (((this.analytics.hashCode() * 31) + this.item.hashCode()) * 31) + this.orderLineNumbers.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUICancelCarAction(analytics=" + this.analytics + ", item=" + this.item + ", orderLineNumbers=" + this.orderLineNumbers + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUICancelCarAction(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull List<String> orderLineNumbers) {
        super(null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumbers, "orderLineNumbers");
        this.analytics = analytics;
        this.item = item;
        this.orderLineNumbers = orderLineNumbers;
    }
}
