package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66199c0;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: SDUIImpressionAnalytics.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!J>\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "", "", "name", "", "value", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "uisPrimeAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Double;Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/Double;Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/lang/Double;", "getValue", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "getUisPrimeAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "getClickstreamAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIImpressionAnalytics {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final SDUIClickstreamAnalytics clickstreamAnalytics;

    @NotNull
    private final String name;
    private final SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics;
    private final Double value;

    /* compiled from: SDUIImpressionAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIImpressionAnalytics> serializer() {
            return SDUIImpressionAnalytics$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIImpressionAnalytics(int i14, String str, Double d14, SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics, SDUIClickstreamAnalytics sDUIClickstreamAnalytics, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUIImpressionAnalytics$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        this.value = d14;
        this.uisPrimeAnalytics = sDUIImpressionUISPrimeAnalytics;
        this.clickstreamAnalytics = sDUIClickstreamAnalytics;
    }

    public static /* synthetic */ SDUIImpressionAnalytics copy$default(SDUIImpressionAnalytics sDUIImpressionAnalytics, String str, Double d14, SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics, SDUIClickstreamAnalytics sDUIClickstreamAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIImpressionAnalytics.name;
        }
        if ((i14 & 2) != 0) {
            d14 = sDUIImpressionAnalytics.value;
        }
        if ((i14 & 4) != 0) {
            sDUIImpressionUISPrimeAnalytics = sDUIImpressionAnalytics.uisPrimeAnalytics;
        }
        if ((i14 & 8) != 0) {
            sDUIClickstreamAnalytics = sDUIImpressionAnalytics.clickstreamAnalytics;
        }
        return sDUIImpressionAnalytics.copy(str, d14, sDUIImpressionUISPrimeAnalytics, sDUIClickstreamAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIImpressionAnalytics self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.name);
        output.mo196987z(serialDesc, 1, C66199c0.f265698a, self.value);
        output.mo196987z(serialDesc, 2, SDUIImpressionUISPrimeAnalytics$$serializer.INSTANCE, self.uisPrimeAnalytics);
        output.mo196987z(serialDesc, 3, SDUIClickstreamAnalytics$$serializer.INSTANCE, self.clickstreamAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIImpressionUISPrimeAnalytics getUisPrimeAnalytics() {
        return this.uisPrimeAnalytics;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    @NotNull
    public final SDUIImpressionAnalytics copy(@NotNull String name, Double value, SDUIImpressionUISPrimeAnalytics uisPrimeAnalytics, SDUIClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SDUIImpressionAnalytics(name, value, uisPrimeAnalytics, clickstreamAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIImpressionAnalytics)) {
            return false;
        }
        SDUIImpressionAnalytics sDUIImpressionAnalytics = (SDUIImpressionAnalytics) other;
        return Intrinsics.m123810e(this.name, sDUIImpressionAnalytics.name) && Intrinsics.m123810e(this.value, sDUIImpressionAnalytics.value) && Intrinsics.m123810e(this.uisPrimeAnalytics, sDUIImpressionAnalytics.uisPrimeAnalytics) && Intrinsics.m123810e(this.clickstreamAnalytics, sDUIImpressionAnalytics.clickstreamAnalytics);
    }

    public final SDUIClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final SDUIImpressionUISPrimeAnalytics getUisPrimeAnalytics() {
        return this.uisPrimeAnalytics;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Double d14 = this.value;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics = this.uisPrimeAnalytics;
        int iHashCode3 = (iHashCode2 + (sDUIImpressionUISPrimeAnalytics == null ? 0 : sDUIImpressionUISPrimeAnalytics.hashCode())) * 31;
        SDUIClickstreamAnalytics sDUIClickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode3 + (sDUIClickstreamAnalytics != null ? sDUIClickstreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIImpressionAnalytics(name=" + this.name + ", value=" + this.value + ", uisPrimeAnalytics=" + this.uisPrimeAnalytics + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }

    public SDUIImpressionAnalytics(@NotNull String name, Double d14, SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics, SDUIClickstreamAnalytics sDUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = d14;
        this.uisPrimeAnalytics = sDUIImpressionUISPrimeAnalytics;
        this.clickstreamAnalytics = sDUIClickstreamAnalytics;
    }
}
