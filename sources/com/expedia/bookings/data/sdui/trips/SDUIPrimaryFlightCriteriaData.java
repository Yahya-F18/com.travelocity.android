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

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!JF\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b.\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b1\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010!¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "", "", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "journeyCriterias", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "searchPreferences", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "travelers", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;", "tripType", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;)Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getJourneyCriterias", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsSearchPreferencesData;", "getSearchPreferences", "getTravelers", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;", "getTripType", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIPrimaryFlightCriteriaData {

    @NotNull
    private final List<SDUIFlightsJourneyCriteriaData> journeyCriterias;
    private final SDUIFlightsSearchPreferencesData searchPreferences;

    @NotNull
    private final List<SDUITravelerDetailsData> travelers;

    @NotNull
    private final SDUIFlightsTripTypeEnum tripType;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(SDUIFlightsJourneyCriteriaData$$serializer.INSTANCE), null, new C66213f(SDUITravelerDetailsData$$serializer.INSTANCE), C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUIFlightsTripTypeEnum", SDUIFlightsTripTypeEnum.values())};

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIPrimaryFlightCriteriaData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIPrimaryFlightCriteriaData> serializer() {
            return SDUIPrimaryFlightCriteriaData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIPrimaryFlightCriteriaData(int i14, List list, SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData, List list2, SDUIFlightsTripTypeEnum sDUIFlightsTripTypeEnum, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUIPrimaryFlightCriteriaData$$serializer.INSTANCE.getDescriptor());
        }
        this.journeyCriterias = list;
        this.searchPreferences = sDUIFlightsSearchPreferencesData;
        this.travelers = list2;
        this.tripType = sDUIFlightsTripTypeEnum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIPrimaryFlightCriteriaData copy$default(SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData, List list, SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData, List list2, SDUIFlightsTripTypeEnum sDUIFlightsTripTypeEnum, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUIPrimaryFlightCriteriaData.journeyCriterias;
        }
        if ((i14 & 2) != 0) {
            sDUIFlightsSearchPreferencesData = sDUIPrimaryFlightCriteriaData.searchPreferences;
        }
        if ((i14 & 4) != 0) {
            list2 = sDUIPrimaryFlightCriteriaData.travelers;
        }
        if ((i14 & 8) != 0) {
            sDUIFlightsTripTypeEnum = sDUIPrimaryFlightCriteriaData.tripType;
        }
        return sDUIPrimaryFlightCriteriaData.copy(list, sDUIFlightsSearchPreferencesData, list2, sDUIFlightsTripTypeEnum);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIPrimaryFlightCriteriaData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.journeyCriterias);
        output.mo196987z(serialDesc, 1, SDUIFlightsSearchPreferencesData$$serializer.INSTANCE, self.searchPreferences);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.travelers);
        output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.tripType);
    }

    @NotNull
    public final List<SDUIFlightsJourneyCriteriaData> component1() {
        return this.journeyCriterias;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIFlightsSearchPreferencesData getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    public final List<SDUITravelerDetailsData> component3() {
        return this.travelers;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUIFlightsTripTypeEnum getTripType() {
        return this.tripType;
    }

    @NotNull
    public final SDUIPrimaryFlightCriteriaData copy(@NotNull List<SDUIFlightsJourneyCriteriaData> journeyCriterias, SDUIFlightsSearchPreferencesData searchPreferences, @NotNull List<SDUITravelerDetailsData> travelers, @NotNull SDUIFlightsTripTypeEnum tripType) {
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        return new SDUIPrimaryFlightCriteriaData(journeyCriterias, searchPreferences, travelers, tripType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIPrimaryFlightCriteriaData)) {
            return false;
        }
        SDUIPrimaryFlightCriteriaData sDUIPrimaryFlightCriteriaData = (SDUIPrimaryFlightCriteriaData) other;
        return Intrinsics.m123810e(this.journeyCriterias, sDUIPrimaryFlightCriteriaData.journeyCriterias) && Intrinsics.m123810e(this.searchPreferences, sDUIPrimaryFlightCriteriaData.searchPreferences) && Intrinsics.m123810e(this.travelers, sDUIPrimaryFlightCriteriaData.travelers) && this.tripType == sDUIPrimaryFlightCriteriaData.tripType;
    }

    @NotNull
    public final List<SDUIFlightsJourneyCriteriaData> getJourneyCriterias() {
        return this.journeyCriterias;
    }

    public final SDUIFlightsSearchPreferencesData getSearchPreferences() {
        return this.searchPreferences;
    }

    @NotNull
    public final List<SDUITravelerDetailsData> getTravelers() {
        return this.travelers;
    }

    @NotNull
    public final SDUIFlightsTripTypeEnum getTripType() {
        return this.tripType;
    }

    public int hashCode() {
        int iHashCode = this.journeyCriterias.hashCode() * 31;
        SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData = this.searchPreferences;
        return ((((iHashCode + (sDUIFlightsSearchPreferencesData == null ? 0 : sDUIFlightsSearchPreferencesData.hashCode())) * 31) + this.travelers.hashCode()) * 31) + this.tripType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIPrimaryFlightCriteriaData(journeyCriterias=" + this.journeyCriterias + ", searchPreferences=" + this.searchPreferences + ", travelers=" + this.travelers + ", tripType=" + this.tripType + ")";
    }

    public SDUIPrimaryFlightCriteriaData(@NotNull List<SDUIFlightsJourneyCriteriaData> journeyCriterias, SDUIFlightsSearchPreferencesData sDUIFlightsSearchPreferencesData, @NotNull List<SDUITravelerDetailsData> travelers, @NotNull SDUIFlightsTripTypeEnum tripType) {
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.journeyCriterias = journeyCriterias;
        this.searchPreferences = sDUIFlightsSearchPreferencesData;
        this.travelers = travelers;
        this.tripType = tripType;
    }
}
