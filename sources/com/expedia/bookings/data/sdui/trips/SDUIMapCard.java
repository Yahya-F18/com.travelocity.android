package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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
import rw3.C66281s2;

/* compiled from: SDUIMapCard.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 82\u00020\u00012\u00020\u0002:\u000298B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBG\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\"\u0010#JF\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010\u001fJ\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b1\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b5\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b7\u0010#¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "", C20311h.a.f69492b, C20311h.a.f69493c, "", "zoom", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "<init>", "(DDILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IDDILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()D", "component2", "component3", "()I", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(DDILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getLatitude", "getLongitude", "I", "getZoom", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIMapCard implements SDUITripsComposableElement, SDUITripsCard {
    private final SDUITripsAction action;
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final double latitude;
    private final double longitude;
    private final int zoom;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, SDUITripsAction.INSTANCE.serializer(), null};

    /* compiled from: SDUIMapCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIMapCard> serializer() {
            return SDUIMapCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIMapCard(int i14, double d14, double d15, int i15, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUIMapCard$$serializer.INSTANCE.getDescriptor());
        }
        this.latitude = d14;
        this.longitude = d15;
        this.zoom = i15;
        this.action = sDUITripsAction;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }

    public static /* synthetic */ SDUIMapCard copy$default(SDUIMapCard sDUIMapCard, double d14, double d15, int i14, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            d14 = sDUIMapCard.latitude;
        }
        double d16 = d14;
        if ((i15 & 2) != 0) {
            d15 = sDUIMapCard.longitude;
        }
        double d17 = d15;
        if ((i15 & 4) != 0) {
            i14 = sDUIMapCard.zoom;
        }
        int i16 = i14;
        if ((i15 & 8) != 0) {
            sDUITripsAction = sDUIMapCard.action;
        }
        SDUITripsAction sDUITripsAction2 = sDUITripsAction;
        if ((i15 & 16) != 0) {
            sDUIImpressionAnalytics = sDUIMapCard.impressionAnalytics;
        }
        return sDUIMapCard.copy(d16, d17, i16, sDUITripsAction2, sDUIImpressionAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIMapCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196959E(serialDesc, 0, self.latitude);
        output.mo196959E(serialDesc, 1, self.longitude);
        output.mo196971j(serialDesc, 2, self.zoom);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.action);
        output.mo196987z(serialDesc, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
    }

    /* renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component3, reason: from getter */
    public final int getZoom() {
        return this.zoom;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final SDUIMapCard copy(double latitude, double longitude, int zoom, SDUITripsAction action, SDUIImpressionAnalytics impressionAnalytics) {
        return new SDUIMapCard(latitude, longitude, zoom, action, impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIMapCard)) {
            return false;
        }
        SDUIMapCard sDUIMapCard = (SDUIMapCard) other;
        return Double.compare(this.latitude, sDUIMapCard.latitude) == 0 && Double.compare(this.longitude, sDUIMapCard.longitude) == 0 && this.zoom == sDUIMapCard.zoom && Intrinsics.m123810e(this.action, sDUIMapCard.action) && Intrinsics.m123810e(this.impressionAnalytics, sDUIMapCard.impressionAnalytics);
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + Integer.hashCode(this.zoom)) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode2 = (iHashCode + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        return iHashCode2 + (sDUIImpressionAnalytics != null ? sDUIImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIMapCard(latitude=" + this.latitude + ", longitude=" + this.longitude + ", zoom=" + this.zoom + ", action=" + this.action + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public SDUIMapCard(double d14, double d15, int i14, SDUITripsAction sDUITripsAction, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        this.latitude = d14;
        this.longitude = d15;
        this.zoom = i14;
        this.action = sDUITripsAction;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }
}
