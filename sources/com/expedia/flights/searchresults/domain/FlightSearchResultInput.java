package com.expedia.flights.searchresults.domain;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\r\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\t\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/FlightSearchResultInput;", "", FlightsConstants.LEG_NUMBER, "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", "testCount", "<init>", "(II)V", "getLegNumber", "()I", "getTestCount", "setTestCount", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchResultInput {
    public static final int $stable = 8;
    private final int legNumber;
    private int testCount;

    /* JADX WARN: Illegal instructions before constructor call */
    public FlightSearchResultInput() {
        int i14 = 0;
        this(i14, i14, 3, null);
    }

    public static /* synthetic */ FlightSearchResultInput copy$default(FlightSearchResultInput flightSearchResultInput, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = flightSearchResultInput.legNumber;
        }
        if ((i16 & 2) != 0) {
            i15 = flightSearchResultInput.testCount;
        }
        return flightSearchResultInput.copy(i14, i15);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLegNumber() {
        return this.legNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTestCount() {
        return this.testCount;
    }

    @NotNull
    public final FlightSearchResultInput copy(int legNumber, int testCount) {
        return new FlightSearchResultInput(legNumber, testCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchResultInput)) {
            return false;
        }
        FlightSearchResultInput flightSearchResultInput = (FlightSearchResultInput) other;
        return this.legNumber == flightSearchResultInput.legNumber && this.testCount == flightSearchResultInput.testCount;
    }

    public final int getLegNumber() {
        return this.legNumber;
    }

    public final int getTestCount() {
        return this.testCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.legNumber) * 31) + Integer.hashCode(this.testCount);
    }

    public final void setTestCount(int i14) {
        this.testCount = i14;
    }

    @NotNull
    public String toString() {
        return "FlightSearchResultInput(legNumber=" + this.legNumber + ", testCount=" + this.testCount + ")";
    }

    public FlightSearchResultInput(int i14, int i15) {
        this.legNumber = i14;
        this.testCount = i15;
    }

    public /* synthetic */ FlightSearchResultInput(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15);
    }
}
