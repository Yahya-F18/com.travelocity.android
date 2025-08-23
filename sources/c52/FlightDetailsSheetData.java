package c52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySummaryLoadedData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lc52/b;", "", "", "legIndex", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbarData", "", "selectedId", "<init>", "(ILcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getLegIndex", "b", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "()Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c52.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDetailsSheetData {

    /* renamed from: d */
    public static final int f38806d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int legIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbarData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String selectedId;

    public FlightDetailsSheetData(int i14, @NotNull Toolbar toolbarData, String str) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        this.legIndex = i14;
        this.toolbarData = toolbarData;
        this.selectedId = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getSelectedId() {
        return this.selectedId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Toolbar getToolbarData() {
        return this.toolbarData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDetailsSheetData)) {
            return false;
        }
        FlightDetailsSheetData flightDetailsSheetData = (FlightDetailsSheetData) other;
        return this.legIndex == flightDetailsSheetData.legIndex && Intrinsics.m123810e(this.toolbarData, flightDetailsSheetData.toolbarData) && Intrinsics.m123810e(this.selectedId, flightDetailsSheetData.selectedId);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.legIndex) * 31) + this.toolbarData.hashCode()) * 31;
        String str = this.selectedId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FlightDetailsSheetData(legIndex=" + this.legIndex + ", toolbarData=" + this.toolbarData + ", selectedId=" + this.selectedId + ")";
    }
}
