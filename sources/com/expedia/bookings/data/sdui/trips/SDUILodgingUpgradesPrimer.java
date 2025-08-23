package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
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
import rw3.C66302x2;

/* compiled from: SDUILodgingUpgradesPrimer.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002*)B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB/\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u001a¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "", "itineraryNumber", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItineraryNumber", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUILodgingUpgradesPrimer implements SDUITripsComposableElement, SDUITripsCard {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final String itineraryNumber;

    /* compiled from: SDUILodgingUpgradesPrimer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUILodgingUpgradesPrimer;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUILodgingUpgradesPrimer> serializer() {
            return SDUILodgingUpgradesPrimer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUILodgingUpgradesPrimer(int i14, String str, SDUIImpressionAnalytics sDUIImpressionAnalytics, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUILodgingUpgradesPrimer$$serializer.INSTANCE.getDescriptor());
        }
        this.itineraryNumber = str;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }

    public static /* synthetic */ SDUILodgingUpgradesPrimer copy$default(SDUILodgingUpgradesPrimer sDUILodgingUpgradesPrimer, String str, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUILodgingUpgradesPrimer.itineraryNumber;
        }
        if ((i14 & 2) != 0) {
            sDUIImpressionAnalytics = sDUILodgingUpgradesPrimer.impressionAnalytics;
        }
        return sDUILodgingUpgradesPrimer.copy(str, sDUIImpressionAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUILodgingUpgradesPrimer self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.itineraryNumber);
        output.mo196987z(serialDesc, 1, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
    }

    /* renamed from: component1, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final SDUILodgingUpgradesPrimer copy(String itineraryNumber, SDUIImpressionAnalytics impressionAnalytics) {
        return new SDUILodgingUpgradesPrimer(itineraryNumber, impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUILodgingUpgradesPrimer)) {
            return false;
        }
        SDUILodgingUpgradesPrimer sDUILodgingUpgradesPrimer = (SDUILodgingUpgradesPrimer) other;
        return Intrinsics.m123810e(this.itineraryNumber, sDUILodgingUpgradesPrimer.itineraryNumber) && Intrinsics.m123810e(this.impressionAnalytics, sDUILodgingUpgradesPrimer.impressionAnalytics);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    public int hashCode() {
        String str = this.itineraryNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        return iHashCode + (sDUIImpressionAnalytics != null ? sDUIImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUILodgingUpgradesPrimer(itineraryNumber=" + this.itineraryNumber + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public SDUILodgingUpgradesPrimer(String str, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        this.itineraryNumber = str;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }
}
