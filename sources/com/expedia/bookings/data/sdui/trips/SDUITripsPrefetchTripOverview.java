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
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripOverview;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchOperation;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "overview", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripOverview;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripOverview;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "getOverview", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsPrefetchTripOverview extends SDUITripsPrefetchOperation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final SDUITripOverviewItem overview;

    /* compiled from: SDUITripsPrefetchOperation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripOverview$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPrefetchTripOverview;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsPrefetchTripOverview> serializer() {
            return SDUITripsPrefetchTripOverview$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUITripsPrefetchTripOverview(int i14, SDUITripOverviewItem sDUITripOverviewItem, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, SDUITripsPrefetchTripOverview$$serializer.INSTANCE.getDescriptor());
        }
        this.overview = sDUITripOverviewItem;
    }

    public static /* synthetic */ SDUITripsPrefetchTripOverview copy$default(SDUITripsPrefetchTripOverview sDUITripsPrefetchTripOverview, SDUITripOverviewItem sDUITripOverviewItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripOverviewItem = sDUITripsPrefetchTripOverview.overview;
        }
        return sDUITripsPrefetchTripOverview.copy(sDUITripOverviewItem);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsPrefetchTripOverview self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsPrefetchOperation.write$Self(self, output, serialDesc);
        output.mo196976o(serialDesc, 0, SDUITripOverviewItem$$serializer.INSTANCE, self.overview);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripOverviewItem getOverview() {
        return this.overview;
    }

    @NotNull
    public final SDUITripsPrefetchTripOverview copy(@NotNull SDUITripOverviewItem overview) {
        Intrinsics.checkNotNullParameter(overview, "overview");
        return new SDUITripsPrefetchTripOverview(overview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SDUITripsPrefetchTripOverview) && Intrinsics.m123810e(this.overview, ((SDUITripsPrefetchTripOverview) other).overview);
    }

    @NotNull
    public final SDUITripOverviewItem getOverview() {
        return this.overview;
    }

    public int hashCode() {
        return this.overview.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsPrefetchTripOverview(overview=" + this.overview + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUITripsPrefetchTripOverview(@NotNull SDUITripOverviewItem overview) {
        super(null);
        Intrinsics.checkNotNullParameter(overview, "overview");
        this.overview = overview;
    }
}
