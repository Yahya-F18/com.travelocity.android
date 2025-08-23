package com.expedia.flights.detailsAndFares.utils;

import c52.C7528h;
import com.expedia.flights.shared.FlightsConstants;
import ge.EgdsStandardBadge;
import ge.EgdsStandardLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsInformationResponse;
import p714wr.FlightJourneyDetailsFragment;
import p714wr.FlightsStandardBadgeFragment;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import p714wr.FlightsStandardLinkFragment;

/* compiled from: SustainabilityExtensions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Llq/t7;", "", FlightsConstants.LEG_NUMBER, "Lwr/ee$k;", "getFlightsSustainabilityInfo", "(Llq/t7;I)Lwr/ee$k;", "Lge/r7;", "getEgdsBadge", "(Lwr/ee$k;)Lge/r7;", "Lge/x7;", "getEgdsStandardLink", "(Lwr/ee$k;)Lge/x7;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SustainabilityExtensionsKt {
    public static final EgdsStandardBadge getEgdsBadge(@NotNull FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation) {
        FlightJourneyDetailsFragment.Badge1 badge;
        FlightsStandardBadgeFragment flightsStandardBadgeFragment;
        Intrinsics.checkNotNullParameter(flightsJourneyInformation, "<this>");
        FlightJourneyDetailsFragment.Badge badge2 = flightsJourneyInformation.getFlightsJourneySummaryJourneyInformationFragment().getFlightJourneyDetails().getFlightJourneyDetailsFragment().getBadge();
        if (badge2 == null || (badge = badge2.getBadge()) == null || (flightsStandardBadgeFragment = badge.getFlightsStandardBadgeFragment()) == null) {
            return null;
        }
        return C7528h.m31504m(flightsStandardBadgeFragment);
    }

    public static final EgdsStandardLink getEgdsStandardLink(@NotNull FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation) {
        FlightJourneyDetailsFragment.Link link;
        FlightsStandardLinkFragment flightsStandardLinkFragment;
        Intrinsics.checkNotNullParameter(flightsJourneyInformation, "<this>");
        FlightJourneyDetailsFragment.Badge badge = flightsJourneyInformation.getFlightsJourneySummaryJourneyInformationFragment().getFlightJourneyDetails().getFlightJourneyDetailsFragment().getBadge();
        if (badge == null || (link = badge.getLink()) == null || (flightsStandardLinkFragment = link.getFlightsStandardLinkFragment()) == null) {
            return null;
        }
        return C7528h.m31505n(flightsStandardLinkFragment);
    }

    public static final FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation getFlightsSustainabilityInfo(@NotNull FlightsInformationResponse flightsInformationResponse, int i14) {
        FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail;
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;
        Intrinsics.checkNotNullParameter(flightsInformationResponse, "<this>");
        List<FlightsInformationResponse.FlightsSelectedJourneyDetail> listM141739d = flightsInformationResponse.m141739d();
        if (listM141739d == null || (flightsSelectedJourneyDetail = (FlightsInformationResponse.FlightsSelectedJourneyDetail) CollectionsKt.m123365x0(listM141739d, i14)) == null || (flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails()) == null) {
            return null;
        }
        return flightsStandardFareSelectedJourneyDetails.getFlightsJourneyInformation();
    }
}
