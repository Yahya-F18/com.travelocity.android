package com.expedia.flights.details;

import com.expedia.flights.rateDetails.JourneyDetails;
import com.expedia.flights.shared.FlightsConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsJourneyAvailableFares;
import p714wr.FlightsStandardOffer;

/* compiled from: FlightsDetailsFragmentDataHandler.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00052\f\b\u0002\u0010\r\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001d\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010!\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u0004\u0018\u00010\u001f2\f\b\u0002\u0010\r\u001a\u00060\u000bj\u0002`\f¢\u0006\u0004\b#\u0010$R0\u0010&\u001a\u001e\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010(\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R$\u0010)\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "", "<init>", "()V", "", "Lwr/e9;", "getSelectedFlightDetails", "()[Lwr/e9;", "Lcom/expedia/flights/rateDetails/JourneyDetails;", "getJourneyDetails", "()[Lcom/expedia/flights/rateDetails/JourneyDetails;", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "journeyDetails", "", "setJourneyDetails", "(ILcom/expedia/flights/rateDetails/JourneyDetails;)V", "getFlightDetailsData", "(I)Lwr/e9;", "resetJourneyDetails", "(I)V", "position", "setSelectedPosition", "(II)V", "", "fareChoices", "", "bargainFares", "setFlightDetailsData", "(ILjava/util/Map;Z)V", "Lwr/cf$l;", "hygieneAmenityPresentation", "setCovidHygieneData", "(ILwr/cf$l;)V", "getCovidHygieneData", "(I)Lwr/cf$l;", "", "selectedFlightsDetailsFareInformation", "Ljava/util/Map;", "selectedJourneyDetailsInfo", "selectedPositionForLegNumber", "covidHygieneInfoArray", "[Lwr/cf$l;", "", "flightResultIdentifier", "Ljava/lang/String;", "getFlightResultIdentifier", "()Ljava/lang/String;", "setFlightResultIdentifier", "(Ljava/lang/String;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsDetailsFragmentDataHandler {
    public static final int $stable = 8;

    @NotNull
    private final FlightsStandardOffer.HygieneAmenitiesPresentation[] covidHygieneInfoArray;
    private String flightResultIdentifier;

    @NotNull
    private final Map<Integer, Map<Integer, FlightsJourneyAvailableFares>> selectedFlightsDetailsFareInformation = new LinkedHashMap();

    @NotNull
    private final Map<Integer, JourneyDetails> selectedJourneyDetailsInfo = new LinkedHashMap();

    @NotNull
    private final Map<Integer, Integer> selectedPositionForLegNumber = new LinkedHashMap();

    public FlightsDetailsFragmentDataHandler() {
        FlightsStandardOffer.HygieneAmenitiesPresentation[] hygieneAmenitiesPresentationArr = new FlightsStandardOffer.HygieneAmenitiesPresentation[5];
        for (int i14 = 0; i14 < 5; i14++) {
            hygieneAmenitiesPresentationArr[i14] = null;
        }
        this.covidHygieneInfoArray = hygieneAmenitiesPresentationArr;
    }

    public static /* synthetic */ FlightsStandardOffer.HygieneAmenitiesPresentation getCovidHygieneData$default(FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return flightsDetailsFragmentDataHandler.getCovidHygieneData(i14);
    }

    public static /* synthetic */ FlightsJourneyAvailableFares getFlightDetailsData$default(FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        return flightsDetailsFragmentDataHandler.getFlightDetailsData(i14);
    }

    public final FlightsStandardOffer.HygieneAmenitiesPresentation getCovidHygieneData(int legNumber) {
        return this.covidHygieneInfoArray[legNumber];
    }

    public final FlightsJourneyAvailableFares getFlightDetailsData(int legNumber) {
        Map<Integer, FlightsJourneyAvailableFares> map = this.selectedFlightsDetailsFareInformation.get(Integer.valueOf(legNumber));
        if (map != null) {
            return map.get(this.selectedPositionForLegNumber.get(Integer.valueOf(legNumber)));
        }
        return null;
    }

    public final String getFlightResultIdentifier() {
        return this.flightResultIdentifier;
    }

    @NotNull
    public final JourneyDetails[] getJourneyDetails() {
        return (JourneyDetails[]) this.selectedJourneyDetailsInfo.values().toArray(new JourneyDetails[0]);
    }

    @NotNull
    public final FlightsJourneyAvailableFares[] getSelectedFlightDetails() {
        FlightsJourneyAvailableFares[] flightsJourneyAvailableFaresArr = new FlightsJourneyAvailableFares[5];
        for (int i14 = 0; i14 < 5; i14++) {
            flightsJourneyAvailableFaresArr[i14] = null;
        }
        for (Map.Entry<Integer, Integer> entry : this.selectedPositionForLegNumber.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            Map<Integer, FlightsJourneyAvailableFares> map = this.selectedFlightsDetailsFareInformation.get(Integer.valueOf(iIntValue));
            flightsJourneyAvailableFaresArr[iIntValue] = map != null ? map.get(Integer.valueOf(iIntValue2)) : null;
        }
        return flightsJourneyAvailableFaresArr;
    }

    public final void resetJourneyDetails(int legNumber) {
        int size = this.selectedJourneyDetailsInfo.size();
        while (legNumber < size) {
            this.selectedJourneyDetailsInfo.remove(Integer.valueOf(legNumber));
            legNumber++;
        }
    }

    public final void setCovidHygieneData(int legNumber, FlightsStandardOffer.HygieneAmenitiesPresentation hygieneAmenityPresentation) {
        this.covidHygieneInfoArray[legNumber] = hygieneAmenityPresentation;
    }

    public final void setFlightDetailsData(int legNumber, @NotNull Map<Integer, FlightsJourneyAvailableFares> fareChoices, boolean bargainFares) {
        Intrinsics.checkNotNullParameter(fareChoices, "fareChoices");
        if (!bargainFares) {
            this.selectedFlightsDetailsFareInformation.put(Integer.valueOf(legNumber), fareChoices);
            return;
        }
        Map<Integer, FlightsJourneyAvailableFares> mapM123590j = this.selectedFlightsDetailsFareInformation.get(Integer.valueOf(legNumber));
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        Map<Integer, FlightsJourneyAvailableFares> mapM123597q = C41077t.m123597q(fareChoices, mapM123590j);
        this.selectedFlightsDetailsFareInformation.put(Integer.valueOf(legNumber), mapM123597q);
    }

    public final void setFlightResultIdentifier(String str) {
        this.flightResultIdentifier = str;
    }

    public final void setJourneyDetails(int legNumber, @NotNull JourneyDetails journeyDetails) {
        Intrinsics.checkNotNullParameter(journeyDetails, "journeyDetails");
        this.selectedJourneyDetailsInfo.put(Integer.valueOf(legNumber), journeyDetails);
    }

    public final void setSelectedPosition(int legNumber, int position) {
        this.selectedPositionForLegNumber.put(Integer.valueOf(legNumber), Integer.valueOf(position));
        while (true) {
            legNumber++;
            if (legNumber >= 5) {
                return;
            }
            this.selectedPositionForLegNumber.remove(Integer.valueOf(legNumber));
            this.selectedFlightsDetailsFareInformation.remove(Integer.valueOf(legNumber));
            this.selectedJourneyDetailsInfo.remove(Integer.valueOf(legNumber));
        }
    }
}
