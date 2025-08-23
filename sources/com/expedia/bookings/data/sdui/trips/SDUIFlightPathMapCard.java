package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.Path;
import com.expedia.bookings.data.sdui.Path$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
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

/* compiled from: SDUIFlightPathMapCard.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 22\u00020\u00012\u00020\u0002:\u000232B)\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB?\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ8\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b-\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u001f¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "", "Lcom/expedia/bookings/data/sdui/Path;", "paths", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Ljava/util/List;", "getPaths", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFlightPathMapCard implements SDUITripsCard, SDUITripsComposableElement {
    private final SDUITripsAction action;
    private final SDUIImpressionAnalytics impressionAnalytics;

    @NotNull
    private final List<Path> paths;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(Path$$serializer.INSTANCE), SDUITripsAction.INSTANCE.serializer()};

    /* compiled from: SDUIFlightPathMapCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFlightPathMapCard> serializer() {
            return SDUIFlightPathMapCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFlightPathMapCard(int i14, SDUIImpressionAnalytics sDUIImpressionAnalytics, List list, SDUITripsAction sDUITripsAction, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUIFlightPathMapCard$$serializer.INSTANCE.getDescriptor());
        }
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.paths = list;
        this.action = sDUITripsAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIFlightPathMapCard copy$default(SDUIFlightPathMapCard sDUIFlightPathMapCard, SDUIImpressionAnalytics sDUIImpressionAnalytics, List list, SDUITripsAction sDUITripsAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIImpressionAnalytics = sDUIFlightPathMapCard.impressionAnalytics;
        }
        if ((i14 & 2) != 0) {
            list = sDUIFlightPathMapCard.paths;
        }
        if ((i14 & 4) != 0) {
            sDUITripsAction = sDUIFlightPathMapCard.action;
        }
        return sDUIFlightPathMapCard.copy(sDUIImpressionAnalytics, list, sDUITripsAction);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFlightPathMapCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.paths);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.action);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final List<Path> component2() {
        return this.paths;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    @NotNull
    public final SDUIFlightPathMapCard copy(SDUIImpressionAnalytics impressionAnalytics, @NotNull List<Path> paths, SDUITripsAction action) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        return new SDUIFlightPathMapCard(impressionAnalytics, paths, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFlightPathMapCard)) {
            return false;
        }
        SDUIFlightPathMapCard sDUIFlightPathMapCard = (SDUIFlightPathMapCard) other;
        return Intrinsics.m123810e(this.impressionAnalytics, sDUIFlightPathMapCard.impressionAnalytics) && Intrinsics.m123810e(this.paths, sDUIFlightPathMapCard.paths) && Intrinsics.m123810e(this.action, sDUIFlightPathMapCard.action);
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final List<Path> getPaths() {
        return this.paths;
    }

    public int hashCode() {
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        int iHashCode = (((sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode()) * 31) + this.paths.hashCode()) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        return iHashCode + (sDUITripsAction != null ? sDUITripsAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIFlightPathMapCard(impressionAnalytics=" + this.impressionAnalytics + ", paths=" + this.paths + ", action=" + this.action + ")";
    }

    public SDUIFlightPathMapCard(SDUIImpressionAnalytics sDUIImpressionAnalytics, @NotNull List<Path> paths, SDUITripsAction sDUITripsAction) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.paths = paths;
        this.action = sDUITripsAction;
    }
}
