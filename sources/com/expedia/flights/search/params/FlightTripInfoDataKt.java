package com.expedia.flights.search.params;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightTripInfoDataInput;
import md0.p01;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightTripInfoData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightTripInfoData;", "Lmd0/jz0;", "toFlightTripInfoDataInput", "(Lcom/expedia/flights/search/params/FlightTripInfoData;)Lmd0/jz0;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightTripInfoDataKt {
    @NotNull
    public static final FlightTripInfoDataInput toFlightTripInfoDataInput(@NotNull FlightTripInfoData flightTripInfoData) {
        String upperCase;
        Intrinsics.checkNotNullParameter(flightTripInfoData, "<this>");
        String ancillaryType = flightTripInfoData.getAncillaryType();
        if (ancillaryType != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            upperCase = ancillaryType.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        AbstractC46506w0 abstractC46506w0M146518b = Intrinsics.m123810e(upperCase, "SEATS") ? AbstractC46506w0.INSTANCE.m146518b(p01.f197417j) : Intrinsics.m123810e(upperCase, "BAGS") ? AbstractC46506w0.INSTANCE.m146518b(p01.f197415h) : AbstractC46506w0.INSTANCE.m146517a();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightTripInfoDataInput(abstractC46506w0M146518b, companion.m146519c(String.valueOf(flightTripInfoData.getLegNumber())), companion.m146518b(flightTripInfoData.getProductId()), companion.m146518b(flightTripInfoData.getTripViewId()));
    }
}
