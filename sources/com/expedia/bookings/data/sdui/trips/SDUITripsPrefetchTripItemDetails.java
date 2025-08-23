package com.expedia.bookings.data.sdui.trips;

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

/* compiled from: SDUITripsPrefetchOperation.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripItemDetails;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "item", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripItemDetails;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripItemDetails;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "getItem", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsPrefetchTripItemDetails extends SDUITripsPrefetchOperation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final SDUITripItem item;

    /* compiled from: SDUITripsPrefetchOperation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripItemDetails$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripItemDetails;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsPrefetchTripItemDetails> serializer() {
            return SDUITripsPrefetchTripItemDetails$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUITripsPrefetchTripItemDetails(int i14, SDUITripItem sDUITripItem, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, SDUITripsPrefetchTripItemDetails$$serializer.INSTANCE.getDescriptor());
        }
        this.item = sDUITripItem;
    }

    public static /* synthetic */ SDUITripsPrefetchTripItemDetails copy$default(SDUITripsPrefetchTripItemDetails sDUITripsPrefetchTripItemDetails, SDUITripItem sDUITripItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripItem = sDUITripsPrefetchTripItemDetails.item;
        }
        return sDUITripsPrefetchTripItemDetails.copy(sDUITripItem);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsPrefetchTripItemDetails self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsPrefetchOperation.write$Self(self, output, serialDesc);
        output.mo196976o(serialDesc, 0, SDUITripItem$$serializer.INSTANCE, self.item);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripItem getItem() {
        return this.item;
    }

    @NotNull
    public final SDUITripsPrefetchTripItemDetails copy(@NotNull SDUITripItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new SDUITripsPrefetchTripItemDetails(item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SDUITripsPrefetchTripItemDetails) && Intrinsics.m123810e(this.item, ((SDUITripsPrefetchTripItemDetails) other).item);
    }

    @NotNull
    public final SDUITripItem getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsPrefetchTripItemDetails(item=" + this.item + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUITripsPrefetchTripItemDetails(@NotNull SDUITripItem item) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }
}
