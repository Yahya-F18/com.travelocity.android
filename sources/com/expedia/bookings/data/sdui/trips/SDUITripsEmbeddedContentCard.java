package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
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
import rw3.C66199c0;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsEmbeddedContentCard.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u000287B5\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBI\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$JD\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u001eJ\u0010\u0010(\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010$¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItem;", "", "primary", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "items", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/Double;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/Double;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "component4", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;Ljava/lang/Double;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPrimary", "Ljava/util/List;", "getItems", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getImpressionAnalytics", "Ljava/lang/Double;", "getGrow", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsEmbeddedContentCard implements SDUITripsComposableElement, SDUITripsCard, SDUITripsFlexContainerItem {
    private final Double grow;
    private final SDUIImpressionAnalytics impressionAnalytics;

    @NotNull
    private final List<SDUITripsContent.TripsEmbeddedContentList> items;
    private final String primary;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(SDUITripsContent$TripsEmbeddedContentList$$serializer.INSTANCE), null, null};

    /* compiled from: SDUITripsEmbeddedContentCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentCard;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsEmbeddedContentCard> serializer() {
            return SDUITripsEmbeddedContentCard$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsEmbeddedContentCard(int i14, String str, List list, SDUIImpressionAnalytics sDUIImpressionAnalytics, Double d14, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripsEmbeddedContentCard$$serializer.INSTANCE.getDescriptor());
        }
        this.primary = str;
        this.items = list;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        if ((i14 & 8) == 0) {
            this.grow = null;
        } else {
            this.grow = d14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsEmbeddedContentCard copy$default(SDUITripsEmbeddedContentCard sDUITripsEmbeddedContentCard, String str, List list, SDUIImpressionAnalytics sDUIImpressionAnalytics, Double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsEmbeddedContentCard.primary;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsEmbeddedContentCard.items;
        }
        if ((i14 & 4) != 0) {
            sDUIImpressionAnalytics = sDUITripsEmbeddedContentCard.impressionAnalytics;
        }
        if ((i14 & 8) != 0) {
            d14 = sDUITripsEmbeddedContentCard.grow;
        }
        return sDUITripsEmbeddedContentCard.copy(str, list, sDUIImpressionAnalytics, d14);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsEmbeddedContentCard self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.primary);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.items);
        output.mo196987z(serialDesc, 2, SDUIImpressionAnalytics$$serializer.INSTANCE, self.getImpressionAnalytics());
        if (!output.mo196960F(serialDesc, 3) && self.getGrow() == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, C66199c0.f265698a, self.getGrow());
    }

    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<SDUITripsContent.TripsEmbeddedContentList> component2() {
        return this.items;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getGrow() {
        return this.grow;
    }

    @NotNull
    public final SDUITripsEmbeddedContentCard copy(String primary, @NotNull List<SDUITripsContent.TripsEmbeddedContentList> items, SDUIImpressionAnalytics impressionAnalytics, Double grow) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new SDUITripsEmbeddedContentCard(primary, items, impressionAnalytics, grow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsEmbeddedContentCard)) {
            return false;
        }
        SDUITripsEmbeddedContentCard sDUITripsEmbeddedContentCard = (SDUITripsEmbeddedContentCard) other;
        return Intrinsics.m123810e(this.primary, sDUITripsEmbeddedContentCard.primary) && Intrinsics.m123810e(this.items, sDUITripsEmbeddedContentCard.items) && Intrinsics.m123810e(this.impressionAnalytics, sDUITripsEmbeddedContentCard.impressionAnalytics) && Intrinsics.m123810e(this.grow, sDUITripsEmbeddedContentCard.grow);
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerItem
    public Double getGrow() {
        return this.grow;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCard
    public SDUIImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final List<SDUITripsContent.TripsEmbeddedContentList> getItems() {
        return this.items;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.items.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (sDUIImpressionAnalytics == null ? 0 : sDUIImpressionAnalytics.hashCode())) * 31;
        Double d14 = this.grow;
        return iHashCode2 + (d14 != null ? d14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsEmbeddedContentCard(primary=" + this.primary + ", items=" + this.items + ", impressionAnalytics=" + this.impressionAnalytics + ", grow=" + this.grow + ")";
    }

    public SDUITripsEmbeddedContentCard(String str, @NotNull List<SDUITripsContent.TripsEmbeddedContentList> items, SDUIImpressionAnalytics sDUIImpressionAnalytics, Double d14) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.primary = str;
        this.items = items;
        this.impressionAnalytics = sDUIImpressionAnalytics;
        this.grow = d14;
    }

    public /* synthetic */ SDUITripsEmbeddedContentCard(String str, List list, SDUIImpressionAnalytics sDUIImpressionAnalytics, Double d14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, sDUIImpressionAnalytics, (i14 & 8) != 0 ? null : d14);
    }
}
