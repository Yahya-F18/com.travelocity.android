package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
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
import rw3.C66302x2;

/* compiled from: SDUICarouselContainer.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!JD\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010!¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "heading", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;", "subHeading", "", "elements", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;", "component3", "()Ljava/util/List;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeading", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselSubHeader;", "getSubHeading", "Ljava/util/List;", "getElements", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUICarouselContainer implements SDUITripsComposableElement {

    @NotNull
    private final List<SDUITripsComposableElement> elements;
    private final String heading;
    private final SDUIImpressionAnalytics impressionAnalytics;
    private final SDUICarouselSubHeader subHeading;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(new C56347h(Reflection.m123839c(SDUITripsComposableElement.class), new Annotation[0])), null};

    /* compiled from: SDUICarouselContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUICarouselContainer> serializer() {
            return SDUICarouselContainer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUICarouselContainer(int i14, String str, SDUICarouselSubHeader sDUICarouselSubHeader, List list, SDUIImpressionAnalytics sDUIImpressionAnalytics, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUICarouselContainer$$serializer.INSTANCE.getDescriptor());
        }
        this.heading = str;
        this.subHeading = sDUICarouselSubHeader;
        this.elements = list;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUICarouselContainer copy$default(SDUICarouselContainer sDUICarouselContainer, String str, SDUICarouselSubHeader sDUICarouselSubHeader, List list, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUICarouselContainer.heading;
        }
        if ((i14 & 2) != 0) {
            sDUICarouselSubHeader = sDUICarouselContainer.subHeading;
        }
        if ((i14 & 4) != 0) {
            list = sDUICarouselContainer.elements;
        }
        if ((i14 & 8) != 0) {
            sDUIImpressionAnalytics = sDUICarouselContainer.impressionAnalytics;
        }
        return sDUICarouselContainer.copy(str, sDUICarouselSubHeader, list, sDUIImpressionAnalytics);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUICarouselContainer self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.heading);
        output.mo196987z(serialDesc, 1, SDUICarouselSubHeader$$serializer.INSTANCE, self.subHeading);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.elements);
        output.mo196987z(serialDesc, 3, SDUIImpressionAnalytics$$serializer.INSTANCE, self.impressionAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUICarouselSubHeader getSubHeading() {
        return this.subHeading;
    }

    @NotNull
    public final List<SDUITripsComposableElement> component3() {
        return this.elements;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final SDUICarouselContainer copy(String heading, SDUICarouselSubHeader subHeading, @NotNull List<? extends SDUITripsComposableElement> elements, SDUIImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new SDUICarouselContainer(heading, subHeading, elements, impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUICarouselContainer)) {
            return false;
        }
        SDUICarouselContainer sDUICarouselContainer = (SDUICarouselContainer) other;
        return Intrinsics.m123810e(this.heading, sDUICarouselContainer.heading) && Intrinsics.m123810e(this.subHeading, sDUICarouselContainer.subHeading) && Intrinsics.m123810e(this.elements, sDUICarouselContainer.elements) && Intrinsics.m123810e(this.impressionAnalytics, sDUICarouselContainer.impressionAnalytics);
    }

    @NotNull
    public final List<SDUITripsComposableElement> getElements() {
        return this.elements;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final SDUICarouselSubHeader getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDUICarouselSubHeader sDUICarouselSubHeader = this.subHeading;
        int iHashCode2 = (((iHashCode + (sDUICarouselSubHeader == null ? 0 : sDUICarouselSubHeader.hashCode())) * 31) + this.elements.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        return iHashCode2 + (sDUIImpressionAnalytics != null ? sDUIImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUICarouselContainer(heading=" + this.heading + ", subHeading=" + this.subHeading + ", elements=" + this.elements + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUICarouselContainer(String str, SDUICarouselSubHeader sDUICarouselSubHeader, @NotNull List<? extends SDUITripsComposableElement> elements, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.heading = str;
        this.subHeading = sDUICarouselSubHeader;
        this.elements = elements;
        this.impressionAnalytics = sDUIImpressionAnalytics;
    }
}
