package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIContainerTheme;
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
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUISectionContainer.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BO\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001dJ\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b$\u0010%Jb\u0010&\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010\u001fJ\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b4\u0010\u001dR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b5\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010%¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "elements", "", "heading", "subHeadings", "subTexts", "Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "theme", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "signal", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "component6", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;)Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getElements", "Ljava/lang/String;", "getHeading", "getSubHeadings", "getSubTexts", "Lcom/expedia/bookings/data/sdui/SDUIContainerTheme;", "getTheme", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignal;", "getSignal", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUISectionContainer implements SDUITripsComposableElement {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<SDUITripsComposableElement> elements;
    private final String heading;
    private final SDUITripsSignal signal;

    @NotNull
    private final List<String> subHeadings;

    @NotNull
    private final List<String> subTexts;

    @NotNull
    private final SDUIContainerTheme theme;

    /* compiled from: SDUISectionContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUISectionContainer> serializer() {
            return SDUISectionContainer$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66213f c66213f = new C66213f(new C56347h(Reflection.m123839c(SDUITripsComposableElement.class), new Annotation[0]));
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{c66213f, null, new C66213f(c66302x2), new C66213f(c66302x2), C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIContainerTheme", SDUIContainerTheme.values()), null};
    }

    public /* synthetic */ SDUISectionContainer(int i14, List list, String str, List list2, List list3, SDUIContainerTheme sDUIContainerTheme, SDUITripsSignal sDUITripsSignal, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUISectionContainer$$serializer.INSTANCE.getDescriptor());
        }
        this.elements = list;
        this.heading = str;
        this.subHeadings = list2;
        this.subTexts = list3;
        this.theme = sDUIContainerTheme;
        if ((i14 & 32) == 0) {
            this.signal = null;
        } else {
            this.signal = sDUITripsSignal;
        }
    }

    public static /* synthetic */ SDUISectionContainer copy$default(SDUISectionContainer sDUISectionContainer, List list, String str, List list2, List list3, SDUIContainerTheme sDUIContainerTheme, SDUITripsSignal sDUITripsSignal, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUISectionContainer.elements;
        }
        if ((i14 & 2) != 0) {
            str = sDUISectionContainer.heading;
        }
        if ((i14 & 4) != 0) {
            list2 = sDUISectionContainer.subHeadings;
        }
        if ((i14 & 8) != 0) {
            list3 = sDUISectionContainer.subTexts;
        }
        if ((i14 & 16) != 0) {
            sDUIContainerTheme = sDUISectionContainer.theme;
        }
        if ((i14 & 32) != 0) {
            sDUITripsSignal = sDUISectionContainer.signal;
        }
        SDUIContainerTheme sDUIContainerTheme2 = sDUIContainerTheme;
        SDUITripsSignal sDUITripsSignal2 = sDUITripsSignal;
        return sDUISectionContainer.copy(list, str, list2, list3, sDUIContainerTheme2, sDUITripsSignal2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUISectionContainer self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.elements);
        output.mo196987z(serialDesc, 1, C66302x2.f265857a, self.heading);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.subHeadings);
        output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.subTexts);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.theme);
        if (!output.mo196960F(serialDesc, 5) && self.signal == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, SDUITripsSignal$$serializer.INSTANCE, self.signal);
    }

    @NotNull
    public final List<SDUITripsComposableElement> component1() {
        return this.elements;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<String> component3() {
        return this.subHeadings;
    }

    @NotNull
    public final List<String> component4() {
        return this.subTexts;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SDUIContainerTheme getTheme() {
        return this.theme;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final SDUISectionContainer copy(@NotNull List<? extends SDUITripsComposableElement> elements, String heading, @NotNull List<String> subHeadings, @NotNull List<String> subTexts, @NotNull SDUIContainerTheme theme, SDUITripsSignal signal) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(subHeadings, "subHeadings");
        Intrinsics.checkNotNullParameter(subTexts, "subTexts");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return new SDUISectionContainer(elements, heading, subHeadings, subTexts, theme, signal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISectionContainer)) {
            return false;
        }
        SDUISectionContainer sDUISectionContainer = (SDUISectionContainer) other;
        return Intrinsics.m123810e(this.elements, sDUISectionContainer.elements) && Intrinsics.m123810e(this.heading, sDUISectionContainer.heading) && Intrinsics.m123810e(this.subHeadings, sDUISectionContainer.subHeadings) && Intrinsics.m123810e(this.subTexts, sDUISectionContainer.subTexts) && this.theme == sDUISectionContainer.theme && Intrinsics.m123810e(this.signal, sDUISectionContainer.signal);
    }

    @NotNull
    public final List<SDUITripsComposableElement> getElements() {
        return this.elements;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final SDUITripsSignal getSignal() {
        return this.signal;
    }

    @NotNull
    public final List<String> getSubHeadings() {
        return this.subHeadings;
    }

    @NotNull
    public final List<String> getSubTexts() {
        return this.subTexts;
    }

    @NotNull
    public final SDUIContainerTheme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.subHeadings.hashCode()) * 31) + this.subTexts.hashCode()) * 31) + this.theme.hashCode()) * 31;
        SDUITripsSignal sDUITripsSignal = this.signal;
        return iHashCode2 + (sDUITripsSignal != null ? sDUITripsSignal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUISectionContainer(elements=" + this.elements + ", heading=" + this.heading + ", subHeadings=" + this.subHeadings + ", subTexts=" + this.subTexts + ", theme=" + this.theme + ", signal=" + this.signal + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUISectionContainer(@NotNull List<? extends SDUITripsComposableElement> elements, String str, @NotNull List<String> subHeadings, @NotNull List<String> subTexts, @NotNull SDUIContainerTheme theme, SDUITripsSignal sDUITripsSignal) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(subHeadings, "subHeadings");
        Intrinsics.checkNotNullParameter(subTexts, "subTexts");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.elements = elements;
        this.heading = str;
        this.subHeadings = subHeadings;
        this.subTexts = subTexts;
        this.theme = theme;
        this.signal = sDUITripsSignal;
    }

    public /* synthetic */ SDUISectionContainer(List list, String str, List list2, List list3, SDUIContainerTheme sDUIContainerTheme, SDUITripsSignal sDUITripsSignal, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, list2, list3, sDUIContainerTheme, (i14 & 32) != 0 ? null : sDUITripsSignal);
    }
}
