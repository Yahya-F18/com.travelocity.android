package com.expedia.flights.search.utils;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.FlightClassType;
import com.expedia.flights.data.JourneyCriteria;
import com.expedia.flights.data.JourneySearchCriteria;
import com.expedia.flights.data.TravelerDetails;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsTravelerDetailsInput;
import md0.t11;
import md0.td1;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneySearchCriteriaExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/data/JourneySearchCriteria;", "", "Lmd0/j51;", "getJourneyCriteria", "(Lcom/expedia/flights/data/JourneySearchCriteria;)Ljava/util/List;", "Lmd0/qd1;", "getTravelerDetails", "Lmd0/v91;", "getSearchPreferences", "(Lcom/expedia/flights/data/JourneySearchCriteria;)Lmd0/v91;", "", "cabinClass", "Lmd0/t11;", "getFlightsCabinClass", "(Ljava/lang/String;)Lmd0/t11;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lmd0/td1;", "getTravelerType", "(Ljava/lang/String;)Lmd0/td1;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class JourneySearchCriteriaExtensionsKt {
    private static final t11 getFlightsCabinClass(String str) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.m123810e(lowerCase, FlightClassType.CabinCode.PREMIUM_COACH.getCabinClassCode()) ? t11.f201228k : Intrinsics.m123810e(lowerCase, FlightClassType.CabinCode.BUSINESS.getCabinClassCode()) ? t11.f201225h : Intrinsics.m123810e(lowerCase, FlightClassType.CabinCode.FIRST.getCabinClassCode()) ? t11.f201227j : t11.f201226i;
    }

    @NotNull
    public static final List<FlightsJourneyCriteriaInput> getJourneyCriteria(@NotNull JourneySearchCriteria journeySearchCriteria) {
        Intrinsics.checkNotNullParameter(journeySearchCriteria, "<this>");
        ArrayList arrayList = new ArrayList();
        for (JourneyCriteria journeyCriteria : journeySearchCriteria.getJourneyCriteria()) {
            String origin = journeyCriteria.getOrigin();
            arrayList.add(new FlightsJourneyCriteriaInput(null, new DateInput(journeyCriteria.getDepartureDate().getDayOfMonth(), journeyCriteria.getDepartureDate().getMonthOfYear(), journeyCriteria.getDepartureDate().getYear()), journeyCriteria.getDestination(), null, AbstractC46506w0.INSTANCE.m146519c(getFlightsCabinClass(journeySearchCriteria.getSearchPreferences().getCabinClass())), origin, null, 73, null));
        }
        return arrayList;
    }

    @NotNull
    public static final FlightsSearchPreferencesInput getSearchPreferences(@NotNull JourneySearchCriteria journeySearchCriteria) {
        Intrinsics.checkNotNullParameter(journeySearchCriteria, "<this>");
        return new FlightsSearchPreferencesInput(null, null, getFlightsCabinClass(journeySearchCriteria.getSearchPreferences().getCabinClass()), 3, null);
    }

    @NotNull
    public static final List<FlightsTravelerDetailsInput> getTravelerDetails(@NotNull JourneySearchCriteria journeySearchCriteria) {
        Intrinsics.checkNotNullParameter(journeySearchCriteria, "<this>");
        ArrayList arrayList = new ArrayList();
        for (TravelerDetails travelerDetails : journeySearchCriteria.getTravelerDetails()) {
            arrayList.add(new FlightsTravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetails.getAges()), travelerDetails.getCount(), getTravelerType(travelerDetails.getTravelerType())));
        }
        return arrayList;
    }

    private static final td1 getTravelerType(String str) {
        td1 td1Var = td1.f201453g;
        if (Intrinsics.m123810e(str, td1Var.getRawValue())) {
            return td1Var;
        }
        td1 td1Var2 = td1.f201454h;
        if (Intrinsics.m123810e(str, td1Var2.getRawValue())) {
            return td1Var2;
        }
        td1 td1Var3 = td1.f201455i;
        if (Intrinsics.m123810e(str, td1Var3.getRawValue())) {
            return td1Var3;
        }
        td1 td1Var4 = td1.f201456j;
        return Intrinsics.m123810e(str, td1Var4.getRawValue()) ? td1Var4 : td1.f201457k;
    }
}
