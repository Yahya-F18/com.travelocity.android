package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.it3;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUITripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J8\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b5\u0010!¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "Lmd0/it3;", "cancellationType", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "cancellationAttributes", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lmd0/it3;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIAnalytics;Lmd0/it3;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component2", "()Lmd0/it3;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lmd0/it3;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Lmd0/it3;", "getCancellationType", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "getCancellationAttributes", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsCancellationAction extends SDUITripsDialogButtonAction {

    @NotNull
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUITripsCancellationAttributes cancellationAttributes;

    @NotNull
    private final it3 cancellationType;

    @NotNull
    private final SDUITripItem item;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.bex.graphqlmodels.type.TripsCancellationType", it3.values()), null, null};

    /* compiled from: SDUITripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsCancellationAction> serializer() {
            return SDUITripsCancellationAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUITripsCancellationAction(int i14, SDUIAnalytics sDUIAnalytics, it3 it3Var, SDUITripItem sDUITripItem, SDUITripsCancellationAttributes sDUITripsCancellationAttributes, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsCancellationAction$$serializer.INSTANCE.getDescriptor());
        }
        this.analytics = sDUIAnalytics;
        this.cancellationType = it3Var;
        this.item = sDUITripItem;
        this.cancellationAttributes = sDUITripsCancellationAttributes;
    }

    public static /* synthetic */ SDUITripsCancellationAction copy$default(SDUITripsCancellationAction sDUITripsCancellationAction, SDUIAnalytics sDUIAnalytics, it3 it3Var, SDUITripItem sDUITripItem, SDUITripsCancellationAttributes sDUITripsCancellationAttributes, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUITripsCancellationAction.analytics;
        }
        if ((i14 & 2) != 0) {
            it3Var = sDUITripsCancellationAction.cancellationType;
        }
        if ((i14 & 4) != 0) {
            sDUITripItem = sDUITripsCancellationAction.item;
        }
        if ((i14 & 8) != 0) {
            sDUITripsCancellationAttributes = sDUITripsCancellationAction.cancellationAttributes;
        }
        return sDUITripsCancellationAction.copy(sDUIAnalytics, it3Var, sDUITripItem, sDUITripsCancellationAttributes);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsCancellationAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsDialogButtonAction.write$Self(self, output, serialDesc);
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUIAnalytics$$serializer.INSTANCE, self.getAnalytics());
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.cancellationType);
        output.mo196976o(serialDesc, 2, SDUITripItem$$serializer.INSTANCE, self.item);
        output.mo196976o(serialDesc, 3, SDUITripsCancellationAttributes$$serializer.INSTANCE, self.cancellationAttributes);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final it3 getCancellationType() {
        return this.cancellationType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUITripsCancellationAttributes getCancellationAttributes() {
        return this.cancellationAttributes;
    }

    @NotNull
    public final SDUITripsCancellationAction copy(@NotNull SDUIAnalytics analytics, @NotNull it3 cancellationType, @NotNull SDUITripItem item, @NotNull SDUITripsCancellationAttributes cancellationAttributes) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        return new SDUITripsCancellationAction(analytics, cancellationType, item, cancellationAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsCancellationAction)) {
            return false;
        }
        SDUITripsCancellationAction sDUITripsCancellationAction = (SDUITripsCancellationAction) other;
        return Intrinsics.m123810e(this.analytics, sDUITripsCancellationAction.analytics) && this.cancellationType == sDUITripsCancellationAction.cancellationType && Intrinsics.m123810e(this.item, sDUITripsCancellationAction.item) && Intrinsics.m123810e(this.cancellationAttributes, sDUITripsCancellationAction.cancellationAttributes);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonAction
    @NotNull
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUITripsCancellationAttributes getCancellationAttributes() {
        return this.cancellationAttributes;
    }

    @NotNull
    public final it3 getCancellationType() {
        return this.cancellationType;
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    public int hashCode() {
        return (((((this.analytics.hashCode() * 31) + this.cancellationType.hashCode()) * 31) + this.item.hashCode()) * 31) + this.cancellationAttributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsCancellationAction(analytics=" + this.analytics + ", cancellationType=" + this.cancellationType + ", item=" + this.item + ", cancellationAttributes=" + this.cancellationAttributes + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUITripsCancellationAction(@NotNull SDUIAnalytics analytics, @NotNull it3 cancellationType, @NotNull SDUITripItem item, @NotNull SDUITripsCancellationAttributes cancellationAttributes) {
        super(null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        this.analytics = analytics;
        this.cancellationType = cancellationType;
        this.item = item;
        this.cancellationAttributes = cancellationAttributes;
    }
}
