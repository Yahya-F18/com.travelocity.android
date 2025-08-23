package com.expedia.flights.results.recyclerView.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsBargainFareOffer;
import p714wr.FlightsDetailsAndFaresContent;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsFareInformationCard;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsStandardOffer;

/* compiled from: FareInformationCardExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwr/l3;", "", "Lwr/l7;", "getFlightsFareInformationCards", "(Lwr/l3;)Ljava/util/List;", "Lwr/cf;", "Lwr/z5$d;", "getSections", "(Lwr/cf;)Ljava/util/List;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "shouldAddDividerAt", "(Ljava/util/List;I)Z", "hasFlightsJourneyWithDetails", "(Lwr/z5$d;)Z", "", "getAccessibilityInfo", "(Lwr/l3;)Ljava/lang/String;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FareInformationCardExtensionsKt {
    public static final String getAccessibilityInfo(@NotNull FlightsBargainFareOffer flightsBargainFareOffer) {
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares;
        FlightsDetailsAndFaresContent flightsDetailsAndFaresContent;
        List<FlightsDetailsAndFaresContent.Section> listM255616f;
        FlightsFaresInformation flightsFaresInformation;
        Intrinsics.checkNotNullParameter(flightsBargainFareOffer, "<this>");
        FlightsBargainFareOffer.DetailsAndFares detailsAndFares = flightsBargainFareOffer.m254550g().get(0).getDetailsAndFares();
        if (detailsAndFares != null && (flightsDetailsAndFaresPresentation = detailsAndFares.getFlightsDetailsAndFaresPresentation()) != null && (flightsDetailsAndFares = flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares()) != null && (flightsDetailsAndFaresContent = flightsDetailsAndFares.getFlightsDetailsAndFaresContent()) != null && (listM255616f = flightsDetailsAndFaresContent.m255616f()) != null) {
            Iterator<T> it = listM255616f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    flightsFaresInformation = null;
                    break;
                }
                flightsFaresInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
                if (flightsFaresInformation != null) {
                    break;
                }
            }
            if (flightsFaresInformation != null) {
                return flightsFaresInformation.getAccessibility();
            }
        }
        return null;
    }

    @NotNull
    public static final List<FlightsFareInformationCard> getFlightsFareInformationCards(@NotNull FlightsBargainFareOffer flightsBargainFareOffer) {
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares;
        FlightsDetailsAndFaresContent flightsDetailsAndFaresContent;
        List<FlightsDetailsAndFaresContent.Section> listM255616f;
        List<FlightsFaresInformation.Fare> listM255402c;
        Intrinsics.checkNotNullParameter(flightsBargainFareOffer, "<this>");
        FlightsBargainFareOffer.DetailsAndFares detailsAndFares = flightsBargainFareOffer.m254550g().get(0).getDetailsAndFares();
        if (detailsAndFares != null && (flightsDetailsAndFaresPresentation = detailsAndFares.getFlightsDetailsAndFaresPresentation()) != null && (flightsDetailsAndFares = flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares()) != null && (flightsDetailsAndFaresContent = flightsDetailsAndFares.getFlightsDetailsAndFaresContent()) != null && (listM255616f = flightsDetailsAndFaresContent.m255616f()) != null) {
            Iterator<T> it = listM255616f.iterator();
            do {
                listM255402c = null;
                if (!it.hasNext()) {
                    break;
                }
                FlightsFaresInformation flightsFaresInformation = ((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsFaresInformation();
                if (flightsFaresInformation != null) {
                    listM255402c = flightsFaresInformation.m255402c();
                }
            } while (listM255402c == null);
            if (listM255402c != null) {
                List<FlightsFaresInformation.Fare> list = listM255402c;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((FlightsFaresInformation.Fare) it4.next()).getFlightsFareInformationCard());
                }
                return arrayList;
            }
        }
        return C41063f.m123527n();
    }

    @NotNull
    public static final List<FlightsDetailsAndFaresContent.Section> getSections(@NotNull FlightsStandardOffer flightsStandardOffer) {
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        FlightsDetailsAndFaresPresentation.FlightsDetailsAndFares flightsDetailsAndFares;
        FlightsDetailsAndFaresContent flightsDetailsAndFaresContent;
        List<FlightsDetailsAndFaresContent.Section> listM255616f;
        Intrinsics.checkNotNullParameter(flightsStandardOffer, "<this>");
        FlightsStandardOffer.DetailsAndFares detailsAndFares = flightsStandardOffer.m253850f().get(0).getDetailsAndFares();
        return (detailsAndFares == null || (flightsDetailsAndFaresPresentation = detailsAndFares.getFlightsDetailsAndFaresPresentation()) == null || (flightsDetailsAndFares = flightsDetailsAndFaresPresentation.getFlightsDetailsAndFares()) == null || (flightsDetailsAndFaresContent = flightsDetailsAndFares.getFlightsDetailsAndFaresContent()) == null || (listM255616f = flightsDetailsAndFaresContent.m255616f()) == null) ? C41063f.m123527n() : listM255616f;
    }

    public static final boolean hasFlightsJourneyWithDetails(@NotNull FlightsDetailsAndFaresContent.Section section) {
        Intrinsics.checkNotNullParameter(section, "<this>");
        return section.getFlightsDetailsAndFaresSection().getFlightsJourneyWithDetails() != null;
    }

    public static final boolean shouldAddDividerAt(@NotNull List<FlightsDetailsAndFaresContent.Section> list, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i15 = i14 - 1;
        return i15 >= 0 && hasFlightsJourneyWithDetails(list.get(i15));
    }
}
