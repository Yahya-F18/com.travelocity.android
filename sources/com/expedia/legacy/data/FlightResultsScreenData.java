package com.expedia.legacy.data;

import com.expedia.bookings.data.flights.FlightLeg;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightResultsScreenData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/legacy/data/FlightResultsScreenData;", "", "hasSubPub", "", "mayChargePaymentFees", "obFeesDetails", "", "flightCellData", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "<init>", "(ZZLjava/lang/String;Ljava/util/List;)V", "getHasSubPub", "()Z", "setHasSubPub", "(Z)V", "getMayChargePaymentFees", "setMayChargePaymentFees", "getObFeesDetails", "()Ljava/lang/String;", "setObFeesDetails", "(Ljava/lang/String;)V", "getFlightCellData", "()Ljava/util/List;", "setFlightCellData", "(Ljava/util/List;)V", "flexOWSearchData", "Lcom/expedia/legacy/data/FlexOWSearchData;", "getFlexOWSearchData", "()Lcom/expedia/legacy/data/FlexOWSearchData;", "setFlexOWSearchData", "(Lcom/expedia/legacy/data/FlexOWSearchData;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightResultsScreenData {
    public static final int $stable = 8;
    private FlexOWSearchData flexOWSearchData;

    @NotNull
    private List<? extends FlightLeg> flightCellData;
    private boolean hasSubPub;
    private boolean mayChargePaymentFees;

    @NotNull
    private String obFeesDetails;

    public FlightResultsScreenData(boolean z14, boolean z15, @NotNull String obFeesDetails, @NotNull List<? extends FlightLeg> flightCellData) {
        Intrinsics.checkNotNullParameter(obFeesDetails, "obFeesDetails");
        Intrinsics.checkNotNullParameter(flightCellData, "flightCellData");
        this.hasSubPub = z14;
        this.mayChargePaymentFees = z15;
        this.obFeesDetails = obFeesDetails;
        this.flightCellData = flightCellData;
    }

    public final FlexOWSearchData getFlexOWSearchData() {
        return this.flexOWSearchData;
    }

    @NotNull
    public final List<FlightLeg> getFlightCellData() {
        return this.flightCellData;
    }

    public final boolean getHasSubPub() {
        return this.hasSubPub;
    }

    public final boolean getMayChargePaymentFees() {
        return this.mayChargePaymentFees;
    }

    @NotNull
    public final String getObFeesDetails() {
        return this.obFeesDetails;
    }

    public final void setFlexOWSearchData(FlexOWSearchData flexOWSearchData) {
        this.flexOWSearchData = flexOWSearchData;
    }

    public final void setFlightCellData(@NotNull List<? extends FlightLeg> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightCellData = list;
    }

    public final void setHasSubPub(boolean z14) {
        this.hasSubPub = z14;
    }

    public final void setMayChargePaymentFees(boolean z14) {
        this.mayChargePaymentFees = z14;
    }

    public final void setObFeesDetails(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.obFeesDetails = str;
    }
}
