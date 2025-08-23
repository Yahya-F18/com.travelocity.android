package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.utils.Constants;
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

/* compiled from: SDUITripsSaveItemProperties.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsSaveItemProperties {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String accessibility;
    private final SDUIAnalytics analytics;

    /* compiled from: SDUITripsSaveItemProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSaveItemProperties> serializer() {
            return SDUITripsSaveItemProperties$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsSaveItemProperties(int i14, String str, SDUIAnalytics sDUIAnalytics, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsSaveItemProperties$$serializer.INSTANCE.getDescriptor());
        }
        this.accessibility = str;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ SDUITripsSaveItemProperties copy$default(SDUITripsSaveItemProperties sDUITripsSaveItemProperties, String str, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsSaveItemProperties.accessibility;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUITripsSaveItemProperties.analytics;
        }
        return sDUITripsSaveItemProperties.copy(str, sDUIAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsSaveItemProperties self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.accessibility);
        output.mo196987z(serialDesc, 1, SDUIAnalytics$$serializer.INSTANCE, self.analytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUITripsSaveItemProperties copy(String accessibility, SDUIAnalytics analytics) {
        return new SDUITripsSaveItemProperties(accessibility, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsSaveItemProperties)) {
            return false;
        }
        SDUITripsSaveItemProperties sDUITripsSaveItemProperties = (SDUITripsSaveItemProperties) other;
        return Intrinsics.m123810e(this.accessibility, sDUITripsSaveItemProperties.accessibility) && Intrinsics.m123810e(this.analytics, sDUITripsSaveItemProperties.analytics);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics != null ? sDUIAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsSaveItemProperties(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }

    public SDUITripsSaveItemProperties(String str, SDUIAnalytics sDUIAnalytics) {
        this.accessibility = str;
        this.analytics = sDUIAnalytics;
    }
}
