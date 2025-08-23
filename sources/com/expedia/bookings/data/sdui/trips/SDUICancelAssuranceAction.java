package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: SDUITripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelAssuranceAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "", "orderLineNumber", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUICancelAssuranceAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component3", "()Ljava/lang/String;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUICancelAssuranceAction;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Ljava/lang/String;", "getOrderLineNumber", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUICancelAssuranceAction extends SDUITripsDialogButtonAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUITripItem item;

    @NotNull
    private final String orderLineNumber;

    /* compiled from: SDUITripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICancelAssuranceAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUICancelAssuranceAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUICancelAssuranceAction> serializer() {
            return SDUICancelAssuranceAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUICancelAssuranceAction(int i14, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, String str, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUICancelAssuranceAction$$serializer.INSTANCE.getDescriptor());
        }
        this.analytics = sDUIAnalytics;
        this.item = sDUITripItem;
        this.orderLineNumber = str;
    }

    public static /* synthetic */ SDUICancelAssuranceAction copy$default(SDUICancelAssuranceAction sDUICancelAssuranceAction, SDUIAnalytics sDUIAnalytics, SDUITripItem sDUITripItem, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUICancelAssuranceAction.analytics;
        }
        if ((i14 & 2) != 0) {
            sDUITripItem = sDUICancelAssuranceAction.item;
        }
        if ((i14 & 4) != 0) {
            str = sDUICancelAssuranceAction.orderLineNumber;
        }
        return sDUICancelAssuranceAction.copy(sDUIAnalytics, sDUITripItem, str);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUICancelAssuranceAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsDialogButtonAction.write$Self(self, output, serialDesc);
        output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
        output.mo196976o(serialDesc, 1, SDUITripItem$$serializer.INSTANCE, self.item);
        output.mo196984w(serialDesc, 2, self.orderLineNumber);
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
    /* renamed from: component3, reason: from getter */
    public final String getOrderLineNumber() {
        return this.orderLineNumber;
    }

    @NotNull
    public final SDUICancelAssuranceAction copy(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull String orderLineNumber) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        return new SDUICancelAssuranceAction(analytics, item, orderLineNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICancelAssuranceAction)) {
            return false;
        }
        SDUICancelAssuranceAction sDUICancelAssuranceAction = (SDUICancelAssuranceAction) other;
        return Intrinsics.m123810e(this.analytics, sDUICancelAssuranceAction.analytics) && Intrinsics.m123810e(this.item, sDUICancelAssuranceAction.item) && Intrinsics.m123810e(this.orderLineNumber, sDUICancelAssuranceAction.orderLineNumber);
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
    public final String getOrderLineNumber() {
        return this.orderLineNumber;
    }

    public int hashCode() {
        return (((this.analytics.hashCode() * 31) + this.item.hashCode()) * 31) + this.orderLineNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUICancelAssuranceAction(analytics=" + this.analytics + ", item=" + this.item + ", orderLineNumber=" + this.orderLineNumber + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUICancelAssuranceAction(@NotNull SDUIAnalytics analytics, @NotNull SDUITripItem item, @NotNull String orderLineNumber) {
        super(null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderLineNumber, "orderLineNumber");
        this.analytics = analytics;
        this.item = item;
        this.orderLineNumber = orderLineNumber;
    }
}
