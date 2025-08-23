package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import nw3.C56347h;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: SDUITripsDrawer.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001e¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "header", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "elements", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "impressionTracking", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "getHeader", "Ljava/util/List;", "getElements", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getImpressionTracking", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsDrawer {
    private final List<SDUITripsComposableElement> elements;
    private final SDUITripsViewHeader header;
    private final SDUIAnalytics impressionTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(new C56347h(Reflection.m123839c(SDUITripsComposableElement.class), new Annotation[0])), null};

    /* compiled from: SDUITripsDrawer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsDrawer> serializer() {
            return SDUITripsDrawer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsDrawer(int i14, SDUITripsViewHeader sDUITripsViewHeader, List list, SDUIAnalytics sDUIAnalytics, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsDrawer$$serializer.INSTANCE.getDescriptor());
        }
        this.header = sDUITripsViewHeader;
        this.elements = list;
        this.impressionTracking = sDUIAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsDrawer copy$default(SDUITripsDrawer sDUITripsDrawer, SDUITripsViewHeader sDUITripsViewHeader, List list, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsViewHeader = sDUITripsDrawer.header;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsDrawer.elements;
        }
        if ((i14 & 4) != 0) {
            sDUIAnalytics = sDUITripsDrawer.impressionTracking;
        }
        return sDUITripsDrawer.copy(sDUITripsViewHeader, list, sDUIAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsDrawer self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, SDUITripsViewHeader$$serializer.INSTANCE, self.header);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.elements);
        output.mo196987z(serialDesc, 2, SDUIAnalytics$$serializer.INSTANCE, self.impressionTracking);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsViewHeader getHeader() {
        return this.header;
    }

    public final List<SDUITripsComposableElement> component2() {
        return this.elements;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIAnalytics getImpressionTracking() {
        return this.impressionTracking;
    }

    @NotNull
    public final SDUITripsDrawer copy(SDUITripsViewHeader header, List<? extends SDUITripsComposableElement> elements, SDUIAnalytics impressionTracking) {
        return new SDUITripsDrawer(header, elements, impressionTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsDrawer)) {
            return false;
        }
        SDUITripsDrawer sDUITripsDrawer = (SDUITripsDrawer) other;
        return Intrinsics.m123810e(this.header, sDUITripsDrawer.header) && Intrinsics.m123810e(this.elements, sDUITripsDrawer.elements) && Intrinsics.m123810e(this.impressionTracking, sDUITripsDrawer.impressionTracking);
    }

    public final List<SDUITripsComposableElement> getElements() {
        return this.elements;
    }

    public final SDUITripsViewHeader getHeader() {
        return this.header;
    }

    public final SDUIAnalytics getImpressionTracking() {
        return this.impressionTracking;
    }

    public int hashCode() {
        SDUITripsViewHeader sDUITripsViewHeader = this.header;
        int iHashCode = (sDUITripsViewHeader == null ? 0 : sDUITripsViewHeader.hashCode()) * 31;
        List<SDUITripsComposableElement> list = this.elements;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SDUIAnalytics sDUIAnalytics = this.impressionTracking;
        return iHashCode2 + (sDUIAnalytics != null ? sDUIAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsDrawer(header=" + this.header + ", elements=" + this.elements + ", impressionTracking=" + this.impressionTracking + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUITripsDrawer(SDUITripsViewHeader sDUITripsViewHeader, List<? extends SDUITripsComposableElement> list, SDUIAnalytics sDUIAnalytics) {
        this.header = sDUITripsViewHeader;
        this.elements = list;
        this.impressionTracking = sDUIAnalytics;
    }
}
