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

/* compiled from: SDUITripsMenu.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u001a¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsBottomMenu;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenu;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem;", "items", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "trackingAnalytics", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsBottomMenu;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsBottomMenu;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getTrackingAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsBottomMenu extends SDUITripsMenu {

    @NotNull
    private final List<SDUITripsMenuItem> items;
    private final SDUIAnalytics trackingAnalytics;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(SDUITripsMenuItem.INSTANCE.serializer()), null};

    /* compiled from: SDUITripsMenu.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsBottomMenu$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBottomMenu;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsBottomMenu> serializer() {
            return SDUITripsBottomMenu$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUITripsBottomMenu(int i14, List list, SDUIAnalytics sDUIAnalytics, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsBottomMenu$$serializer.INSTANCE.getDescriptor());
        }
        this.items = list;
        this.trackingAnalytics = sDUIAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsBottomMenu copy$default(SDUITripsBottomMenu sDUITripsBottomMenu, List list, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUITripsBottomMenu.items;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUITripsBottomMenu.trackingAnalytics;
        }
        return sDUITripsBottomMenu.copy(list, sDUIAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsBottomMenu self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsMenu.write$Self(self, output, serialDesc);
        output.mo196976o(serialDesc, 0, $childSerializers[0], self.getItems());
        output.mo196987z(serialDesc, 1, SDUIAnalytics$$serializer.INSTANCE, self.trackingAnalytics);
    }

    @NotNull
    public final List<SDUITripsMenuItem> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getTrackingAnalytics() {
        return this.trackingAnalytics;
    }

    @NotNull
    public final SDUITripsBottomMenu copy(@NotNull List<? extends SDUITripsMenuItem> items, SDUIAnalytics trackingAnalytics) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new SDUITripsBottomMenu(items, trackingAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsBottomMenu)) {
            return false;
        }
        SDUITripsBottomMenu sDUITripsBottomMenu = (SDUITripsBottomMenu) other;
        return Intrinsics.m123810e(this.items, sDUITripsBottomMenu.items) && Intrinsics.m123810e(this.trackingAnalytics, sDUITripsBottomMenu.trackingAnalytics);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsMenu
    @NotNull
    public List<SDUITripsMenuItem> getItems() {
        return this.items;
    }

    public final SDUIAnalytics getTrackingAnalytics() {
        return this.trackingAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.trackingAnalytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUITripsBottomMenu(items=" + this.items + ", trackingAnalytics=" + this.trackingAnalytics + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SDUITripsBottomMenu(@NotNull List<? extends SDUITripsMenuItem> items, SDUIAnalytics sDUIAnalytics) {
        super(null);
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.trackingAnalytics = sDUIAnalytics;
    }
}
