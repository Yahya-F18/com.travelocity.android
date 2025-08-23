package com.expedia.flights.network.extensions;

import kotlin.Metadata;
import p415lq.FlightsInformationResponse;
import p714wr.FlightJourneyDetailsFragment;
import p714wr.FlightsExperienceActionLinkFragment;
import p714wr.FlightsExperienceDialogTriggerFragment;
import p714wr.FlightsJourneySummaryJourneyInformationFragment;
import p714wr.FlightsStandardFareSelectedJourneyDetails;

/* compiled from: FlightsRateDetailsGraphqlExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Llq/t7$f;", "Lwr/f7;", "getFlightDetailsLink", "(Llq/t7$f;)Lwr/f7;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsGraphqlExtensionsKt {
    public static final FlightsExperienceActionLinkFragment getFlightDetailsLink(FlightsInformationResponse.FlightsSelectedJourneyDetail flightsSelectedJourneyDetail) {
        FlightsStandardFareSelectedJourneyDetails flightsStandardFareSelectedJourneyDetails;
        FlightsStandardFareSelectedJourneyDetails.FlightsJourneyInformation flightsJourneyInformation;
        FlightsJourneySummaryJourneyInformationFragment flightsJourneySummaryJourneyInformationFragment;
        FlightsJourneySummaryJourneyInformationFragment.FlightJourneyDetails flightJourneyDetails;
        FlightJourneyDetailsFragment flightJourneyDetailsFragment;
        FlightJourneyDetailsFragment.Trigger trigger;
        FlightsExperienceDialogTriggerFragment flightsExperienceDialogTriggerFragment;
        FlightsExperienceDialogTriggerFragment.Trigger trigger2;
        if (flightsSelectedJourneyDetail == null || (flightsStandardFareSelectedJourneyDetails = flightsSelectedJourneyDetail.getFlightsStandardFareSelectedJourneyDetails()) == null || (flightsJourneyInformation = flightsStandardFareSelectedJourneyDetails.getFlightsJourneyInformation()) == null || (flightsJourneySummaryJourneyInformationFragment = flightsJourneyInformation.getFlightsJourneySummaryJourneyInformationFragment()) == null || (flightJourneyDetails = flightsJourneySummaryJourneyInformationFragment.getFlightJourneyDetails()) == null || (flightJourneyDetailsFragment = flightJourneyDetails.getFlightJourneyDetailsFragment()) == null || (trigger = flightJourneyDetailsFragment.getTrigger()) == null || (flightsExperienceDialogTriggerFragment = trigger.getFlightsExperienceDialogTriggerFragment()) == null || (trigger2 = flightsExperienceDialogTriggerFragment.getTrigger()) == null) {
            return null;
        }
        return trigger2.getFlightsExperienceActionLinkFragment();
    }
}
