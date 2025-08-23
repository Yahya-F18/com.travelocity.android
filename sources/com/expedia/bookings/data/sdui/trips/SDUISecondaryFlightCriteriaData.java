package com.expedia.bookings.data.sdui.trips;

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

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254BW\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eBk\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJj\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b1\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b2\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b3\u0010\u001e¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "", "", "Lcom/expedia/bookings/data/sdui/trips/BooleanData;", "booleans", "Lcom/expedia/bookings/data/sdui/trips/CountData;", "counts", "Lcom/expedia/bookings/data/sdui/trips/DateData;", "dates", "Lcom/expedia/bookings/data/sdui/trips/RangeData;", "ranges", "Lcom/expedia/bookings/data/sdui/trips/SelectionData;", "selections", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBooleans", "getCounts", "getDates", "getRanges", "getSelections", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUISecondaryFlightCriteriaData {
    private final List<BooleanData> booleans;
    private final List<CountData> counts;
    private final List<DateData> dates;
    private final List<RangeData> ranges;
    private final List<SelectionData> selections;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(BooleanData$$serializer.INSTANCE), new C66213f(CountData$$serializer.INSTANCE), new C66213f(DateData$$serializer.INSTANCE), new C66213f(RangeData$$serializer.INSTANCE), new C66213f(SelectionData$$serializer.INSTANCE)};

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUISecondaryFlightCriteriaData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUISecondaryFlightCriteriaData> serializer() {
            return SDUISecondaryFlightCriteriaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUISecondaryFlightCriteriaData(int i14, List list, List list2, List list3, List list4, List list5, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUISecondaryFlightCriteriaData$$serializer.INSTANCE.getDescriptor());
        }
        this.booleans = list;
        this.counts = list2;
        this.dates = list3;
        this.ranges = list4;
        this.selections = list5;
    }

    public static /* synthetic */ SDUISecondaryFlightCriteriaData copy$default(SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData, List list, List list2, List list3, List list4, List list5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUISecondaryFlightCriteriaData.booleans;
        }
        if ((i14 & 2) != 0) {
            list2 = sDUISecondaryFlightCriteriaData.counts;
        }
        if ((i14 & 4) != 0) {
            list3 = sDUISecondaryFlightCriteriaData.dates;
        }
        if ((i14 & 8) != 0) {
            list4 = sDUISecondaryFlightCriteriaData.ranges;
        }
        if ((i14 & 16) != 0) {
            list5 = sDUISecondaryFlightCriteriaData.selections;
        }
        List list6 = list5;
        List list7 = list3;
        return sDUISecondaryFlightCriteriaData.copy(list, list2, list7, list4, list6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUISecondaryFlightCriteriaData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.booleans);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.counts);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.dates);
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.ranges);
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.selections);
    }

    public final List<BooleanData> component1() {
        return this.booleans;
    }

    public final List<CountData> component2() {
        return this.counts;
    }

    public final List<DateData> component3() {
        return this.dates;
    }

    public final List<RangeData> component4() {
        return this.ranges;
    }

    public final List<SelectionData> component5() {
        return this.selections;
    }

    @NotNull
    public final SDUISecondaryFlightCriteriaData copy(List<BooleanData> booleans, List<CountData> counts, List<DateData> dates, List<RangeData> ranges, List<SelectionData> selections) {
        return new SDUISecondaryFlightCriteriaData(booleans, counts, dates, ranges, selections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISecondaryFlightCriteriaData)) {
            return false;
        }
        SDUISecondaryFlightCriteriaData sDUISecondaryFlightCriteriaData = (SDUISecondaryFlightCriteriaData) other;
        return Intrinsics.m123810e(this.booleans, sDUISecondaryFlightCriteriaData.booleans) && Intrinsics.m123810e(this.counts, sDUISecondaryFlightCriteriaData.counts) && Intrinsics.m123810e(this.dates, sDUISecondaryFlightCriteriaData.dates) && Intrinsics.m123810e(this.ranges, sDUISecondaryFlightCriteriaData.ranges) && Intrinsics.m123810e(this.selections, sDUISecondaryFlightCriteriaData.selections);
    }

    public final List<BooleanData> getBooleans() {
        return this.booleans;
    }

    public final List<CountData> getCounts() {
        return this.counts;
    }

    public final List<DateData> getDates() {
        return this.dates;
    }

    public final List<RangeData> getRanges() {
        return this.ranges;
    }

    public final List<SelectionData> getSelections() {
        return this.selections;
    }

    public int hashCode() {
        List<BooleanData> list = this.booleans;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<CountData> list2 = this.counts;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DateData> list3 = this.dates;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<RangeData> list4 = this.ranges;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<SelectionData> list5 = this.selections;
        return iHashCode4 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUISecondaryFlightCriteriaData(booleans=" + this.booleans + ", counts=" + this.counts + ", dates=" + this.dates + ", ranges=" + this.ranges + ", selections=" + this.selections + ")";
    }

    public SDUISecondaryFlightCriteriaData(List<BooleanData> list, List<CountData> list2, List<DateData> list3, List<RangeData> list4, List<SelectionData> list5) {
        this.booleans = list;
        this.counts = list2;
        this.dates = list3;
        this.ranges = list4;
        this.selections = list5;
    }
}
