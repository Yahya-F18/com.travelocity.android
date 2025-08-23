package com.expedia.bookings.sdui.dialog;

import com.expedia.bookings.data.sdui.trips.SDUITripItem;
import com.expedia.bookings.data.sdui.trips.SDUITripItem$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsCancellationAttributes;
import com.expedia.bookings.data.sdui.trips.SDUITripsCancellationAttributes$$serializer;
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

/* compiled from: TripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001d¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsCancellationAction;", "Lcom/expedia/bookings/sdui/dialog/TripsDialogButtonAction;", "", "cancellationType", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "cancellationAttributes", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/bookings/sdui/dialog/TripsCancellationAction;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;)Lcom/expedia/bookings/sdui/dialog/TripsCancellationAction;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCancellationType", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAttributes;", "getCancellationAttributes", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes3.dex */
public final /* data */ class TripsCancellationAction extends TripsDialogButtonAction {

    @NotNull
    private final SDUITripsCancellationAttributes cancellationAttributes;

    @NotNull
    private final String cancellationType;

    @NotNull
    private final SDUITripItem item;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripsDialogButtonAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsCancellationAction$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/sdui/dialog/TripsCancellationAction;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TripsCancellationAction> serializer() {
            return TripsCancellationAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TripsCancellationAction(int i14, String str, SDUITripItem sDUITripItem, SDUITripsCancellationAttributes sDUITripsCancellationAttributes, C66281s2 c66281s2) {
        super(null);
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, TripsCancellationAction$$serializer.INSTANCE.getDescriptor());
        }
        this.cancellationType = str;
        this.item = sDUITripItem;
        this.cancellationAttributes = sDUITripsCancellationAttributes;
    }

    public static /* synthetic */ TripsCancellationAction copy$default(TripsCancellationAction tripsCancellationAction, String str, SDUITripItem sDUITripItem, SDUITripsCancellationAttributes sDUITripsCancellationAttributes, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsCancellationAction.cancellationType;
        }
        if ((i14 & 2) != 0) {
            sDUITripItem = tripsCancellationAction.item;
        }
        if ((i14 & 4) != 0) {
            sDUITripsCancellationAttributes = tripsCancellationAction.cancellationAttributes;
        }
        return tripsCancellationAction.copy(str, sDUITripItem, sDUITripsCancellationAttributes);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$trips_release(TripsCancellationAction self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.cancellationType);
        output.mo196976o(serialDesc, 1, SDUITripItem$$serializer.INSTANCE, self.item);
        output.mo196976o(serialDesc, 2, SDUITripsCancellationAttributes$$serializer.INSTANCE, self.cancellationAttributes);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCancellationType() {
        return this.cancellationType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SDUITripsCancellationAttributes getCancellationAttributes() {
        return this.cancellationAttributes;
    }

    @NotNull
    public final TripsCancellationAction copy(@NotNull String cancellationType, @NotNull SDUITripItem item, @NotNull SDUITripsCancellationAttributes cancellationAttributes) {
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        return new TripsCancellationAction(cancellationType, item, cancellationAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancellationAction)) {
            return false;
        }
        TripsCancellationAction tripsCancellationAction = (TripsCancellationAction) other;
        return Intrinsics.m123810e(this.cancellationType, tripsCancellationAction.cancellationType) && Intrinsics.m123810e(this.item, tripsCancellationAction.item) && Intrinsics.m123810e(this.cancellationAttributes, tripsCancellationAction.cancellationAttributes);
    }

    @NotNull
    public final SDUITripsCancellationAttributes getCancellationAttributes() {
        return this.cancellationAttributes;
    }

    @NotNull
    public final String getCancellationType() {
        return this.cancellationType;
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    public int hashCode() {
        return (((this.cancellationType.hashCode() * 31) + this.item.hashCode()) * 31) + this.cancellationAttributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancellationAction(cancellationType=" + this.cancellationType + ", item=" + this.item + ", cancellationAttributes=" + this.cancellationAttributes + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsCancellationAction(@NotNull String cancellationType, @NotNull SDUITripItem item, @NotNull SDUITripsCancellationAttributes cancellationAttributes) {
        super(null);
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        this.cancellationType = cancellationType;
        this.item = item;
        this.cancellationAttributes = cancellationAttributes;
    }
}
