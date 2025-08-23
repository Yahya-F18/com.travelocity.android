package com.expedia.bookings.data.sdui.trips;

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

/* compiled from: SDUITripsDrawerHeader.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001d¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerHeader;", "", "", "primary", "", "secondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;", "action", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerHeader;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerHeader;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getSecondaries", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerToolbarAction;", "getAction", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsDrawerHeader {
    private final SDUITripsDrawerToolbarAction action;
    private final String primary;
    private final List<String> secondaries;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), null};

    /* compiled from: SDUITripsDrawerHeader.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerHeader$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawerHeader;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsDrawerHeader> serializer() {
            return SDUITripsDrawerHeader$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsDrawerHeader(int i14, String str, List list, SDUITripsDrawerToolbarAction sDUITripsDrawerToolbarAction, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsDrawerHeader$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.secondaries = list;
        this.action = sDUITripsDrawerToolbarAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsDrawerHeader copy$default(SDUITripsDrawerHeader sDUITripsDrawerHeader, String str, List list, SDUITripsDrawerToolbarAction sDUITripsDrawerToolbarAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsDrawerHeader.primary;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsDrawerHeader.secondaries;
        }
        if ((i14 & 4) != 0) {
            sDUITripsDrawerToolbarAction = sDUITripsDrawerHeader.action;
        }
        return sDUITripsDrawerHeader.copy(str, list, sDUITripsDrawerToolbarAction);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsDrawerHeader self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.primary);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.secondaries);
        output.mo196987z(serialDesc, 2, SDUITripsDrawerToolbarAction$$serializer.INSTANCE, self.action);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> component2() {
        return this.secondaries;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsDrawerToolbarAction getAction() {
        return this.action;
    }

    @NotNull
    public final SDUITripsDrawerHeader copy(String primary, List<String> secondaries, SDUITripsDrawerToolbarAction action) {
        return new SDUITripsDrawerHeader(primary, secondaries, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsDrawerHeader)) {
            return false;
        }
        SDUITripsDrawerHeader sDUITripsDrawerHeader = (SDUITripsDrawerHeader) other;
        return Intrinsics.m123810e(this.primary, sDUITripsDrawerHeader.primary) && Intrinsics.m123810e(this.secondaries, sDUITripsDrawerHeader.secondaries) && Intrinsics.m123810e(this.action, sDUITripsDrawerHeader.action);
    }

    public final SDUITripsDrawerToolbarAction getAction() {
        return this.action;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public final List<String> getSecondaries() {
        return this.secondaries;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SDUITripsDrawerToolbarAction sDUITripsDrawerToolbarAction = this.action;
        return iHashCode2 + (sDUITripsDrawerToolbarAction != null ? sDUITripsDrawerToolbarAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsDrawerHeader(primary=" + this.primary + ", secondaries=" + this.secondaries + ", action=" + this.action + ")";
    }

    public SDUITripsDrawerHeader(String str, List<String> list, SDUITripsDrawerToolbarAction sDUITripsDrawerToolbarAction) {
        this.primary = str;
        this.secondaries = list;
        this.action = sDUITripsDrawerToolbarAction;
    }
}
