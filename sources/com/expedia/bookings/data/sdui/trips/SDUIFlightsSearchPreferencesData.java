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
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u001aJ\u0010\u0010\"\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001e¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "", "", "airline", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;", "cabinClass", "", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsAdvancedFilterTypeEnum;", "advancedFilters", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAirline", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsCabinClassEnum;", "getCabinClass", "Ljava/util/List;", "getAdvancedFilters", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFlightsSearchPreferencesData {
    private final List<SDUIFlightsAdvancedFilterTypeEnum> advancedFilters;
    private final String airline;

    @NotNull
    private final SDUIFlightsCabinClassEnum cabinClass;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUIFlightsCabinClassEnum", SDUIFlightsCabinClassEnum.values()), new C66213f(C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUIFlightsAdvancedFilterTypeEnum", SDUIFlightsAdvancedFilterTypeEnum.values()))};

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFlightsSearchPreferencesData> serializer() {
            return SDUIFlightsSearchPreferencesData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFlightsSearchPreferencesData(int i14, String str, SDUIFlightsCabinClassEnum sDUIFlightsCabinClassEnum, List list, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUIFlightsSearchPreferencesData$$serializer.INSTANCE.getDescriptor());
        }
        this.airline = str;
        this.cabinClass = sDUIFlightsCabinClassEnum;
        this.advancedFilters = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIFlightsSearchPreferencesData copy$default(SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData, String str, SDUIFlightsCabinClassEnum sDUIFlightsCabinClassEnum, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIFlightsSearchPreferencesData.airline;
        }
        if ((i14 & 2) != 0) {
            sDUIFlightsCabinClassEnum = sDUIFlightsSearchPreferencesData.cabinClass;
        }
        if ((i14 & 4) != 0) {
            list = sDUIFlightsSearchPreferencesData.advancedFilters;
        }
        return sDUIFlightsSearchPreferencesData.copy(str, sDUIFlightsCabinClassEnum, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFlightsSearchPreferencesData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.airline);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.cabinClass);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.advancedFilters);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIFlightsCabinClassEnum getCabinClass() {
        return this.cabinClass;
    }

    public final List<SDUIFlightsAdvancedFilterTypeEnum> component3() {
        return this.advancedFilters;
    }

    @NotNull
    public final SDUIFlightsSearchPreferencesData copy(String airline, @NotNull SDUIFlightsCabinClassEnum cabinClass, List<? extends SDUIFlightsAdvancedFilterTypeEnum> advancedFilters) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        return new SDUIFlightsSearchPreferencesData(airline, cabinClass, advancedFilters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFlightsSearchPreferencesData)) {
            return false;
        }
        SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData = (SDUIFlightsSearchPreferencesData) other;
        return Intrinsics.m123810e(this.airline, sDUIFlightsSearchPreferencesData.airline) && this.cabinClass == sDUIFlightsSearchPreferencesData.cabinClass && Intrinsics.m123810e(this.advancedFilters, sDUIFlightsSearchPreferencesData.advancedFilters);
    }

    public final List<SDUIFlightsAdvancedFilterTypeEnum> getAdvancedFilters() {
        return this.advancedFilters;
    }

    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    public final SDUIFlightsCabinClassEnum getCabinClass() {
        return this.cabinClass;
    }

    public int hashCode() {
        String str = this.airline;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.cabinClass.hashCode()) * 31;
        List<SDUIFlightsAdvancedFilterTypeEnum> list = this.advancedFilters;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIFlightsSearchPreferencesData(airline=" + this.airline + ", cabinClass=" + this.cabinClass + ", advancedFilters=" + this.advancedFilters + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUIFlightsSearchPreferencesData(String str, @NotNull SDUIFlightsCabinClassEnum cabinClass, List<? extends SDUIFlightsAdvancedFilterTypeEnum> list) {
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        this.airline = str;
        this.cabinClass = cabinClass;
        this.advancedFilters = list;
    }
}
