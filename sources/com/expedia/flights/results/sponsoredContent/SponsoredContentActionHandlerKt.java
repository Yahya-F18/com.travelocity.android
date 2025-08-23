package com.expedia.flights.results.sponsoredContent;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsFaresInformation;

/* compiled from: SponsoredContentActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwr/k6;", "", "getSponsoredFareIndex", "(Lwr/k6;)I", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SponsoredContentActionHandlerKt {
    public static final int getSponsoredFareIndex(@NotNull FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        List<FlightsFaresInformation.Fare> listM255402c;
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresPresentation, "<this>");
        Iterator<T> it = flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares().getFlightsDetailsAndFaresContent().m255616f().iterator();
        while (true) {
            int i14 = 0;
            if (!it.hasNext()) {
                return 0;
            }
            FlightsFaresInformation flightsFaresInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
            if (flightsFaresInformation != null && (listM255402c = flightsFaresInformation.m255402c()) != null) {
                for (Object obj : listM255402c) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    if (((FlightsFaresInformation.Fare) obj).getFlightsFareInformationCard().getIsSponsored()) {
                        return i14;
                    }
                    i14 = i15;
                }
            }
        }
    }
}
