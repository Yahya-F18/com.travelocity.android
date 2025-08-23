package com.expedia.bookings.data.sdui.trips;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.zu3;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUITripsContainerDivider.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDivider;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lmd0/zu3;", TabsElement.JSON_PROPERTY_DIVIDER, "<init>", "(Lmd0/zu3;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILmd0/zu3;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDivider;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lmd0/zu3;", "copy", "(Lmd0/zu3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDivider;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/zu3;", "getDivider", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsContainerDivider implements SDUITripsComposableElement {

    @NotNull
    private final zu3 divider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.bex.graphqlmodels.type.TripsDivider", zu3.values())};

    /* compiled from: SDUITripsContainerDivider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDivider$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContainerDivider;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsContainerDivider> serializer() {
            return SDUITripsContainerDivider$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsContainerDivider(int i14, zu3 zu3Var, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, SDUITripsContainerDivider$$serializer.INSTANCE.getDescriptor());
        }
        this.divider = zu3Var;
    }

    public static /* synthetic */ SDUITripsContainerDivider copy$default(SDUITripsContainerDivider sDUITripsContainerDivider, zu3 zu3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            zu3Var = sDUITripsContainerDivider.divider;
        }
        return sDUITripsContainerDivider.copy(zu3Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final zu3 getDivider() {
        return this.divider;
    }

    @NotNull
    public final SDUITripsContainerDivider copy(@NotNull zu3 divider) {
        Intrinsics.checkNotNullParameter(divider, "divider");
        return new SDUITripsContainerDivider(divider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SDUITripsContainerDivider) && this.divider == ((SDUITripsContainerDivider) other).divider;
    }

    @NotNull
    public final zu3 getDivider() {
        return this.divider;
    }

    public int hashCode() {
        return this.divider.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsContainerDivider(divider=" + this.divider + ")";
    }

    public SDUITripsContainerDivider(@NotNull zu3 divider) {
        Intrinsics.checkNotNullParameter(divider, "divider");
        this.divider = divider;
    }
}
