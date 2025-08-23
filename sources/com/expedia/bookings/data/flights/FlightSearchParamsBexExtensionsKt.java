package com.expedia.bookings.data.flights;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsTravelerDetailsInput;
import md0.PrimaryFlightCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.TripsProductSearchCriteriaInput;
import md0.TripsSaveItemInput;
import md0.fp3;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: FlightSearchParamsBexExtensions.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0017\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001c\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00010\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010#\u001a\u00020\"*\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010&\u001a\u00020%*\u00020\u00002\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0001*\u00020\u0000¢\u0006\u0004\b-\u0010\u0004¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightSearchParams;", "", "Lmd0/j51;", "toBexJourneyCriteria", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)Ljava/util/List;", "Lmd0/qd1;", "getBexTravelerDetails", "Lmd0/v91;", "getBexSearchPreferences", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)Lmd0/v91;", "Lorg/joda/time/LocalDate;", "Lmd0/fc0;", "toDateInput", "(Lorg/joda/time/LocalDate;)Lmd0/fc0;", "flightSearchParams", "Lmd0/t11;", "getFlightsCabinClass", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)Lmd0/t11;", "Lcom/expedia/bookings/data/SuggestionV4;", "currentLegOrigin", "currentLegDestination", "currentLegDepartureDate", "flightsCabinClass", "getFlightsJourneyCriteriaInput", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lmd0/t11;)Lmd0/j51;", "", "children", "Lkotlin/Triple;", "getChildrenGroups", "(Ljava/util/List;)Lkotlin/Triple;", "", "anchorPrice", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "Lmd0/n04;", "toTripsSaveItemInput", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Ljava/lang/String;Lmd0/ge3;)Lmd0/n04;", "Lmd0/uy0;", "createSearchCriteriaInput", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lmd0/ge3;)Lmd0/uy0;", "flightsTravelerDetailsInput", "Lmd0/fp3;", "convertToTravelerDetailsType", "(Lmd0/qd1;)Lmd0/fp3;", "Lmd0/dp3;", "getTravelerDetailsInput", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightSearchParamsBexExtensionsKt {

    /* compiled from: FlightSearchParamsBexExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[td1.values().length];
            try {
                iArr[td1.f201453g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[td1.f201454h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[td1.f201455i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[td1.f201456j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[td1.f201457k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final fp3 convertToTravelerDetailsType(FlightsTravelerDetailsInput flightsTravelerDetailsInput) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightsTravelerDetailsInput.getTravelerType().ordinal()];
        if (i14 == 1) {
            return fp3.f191230g;
        }
        if (i14 == 2) {
            return fp3.f191231h;
        }
        if (i14 == 3) {
            return fp3.f191232i;
        }
        if (i14 == 4) {
            return fp3.f191233j;
        }
        if (i14 == 5) {
            return fp3.f191234k;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.Collection] */
    @NotNull
    public static final FlightSearchCriteriaInput createSearchCriteriaInput(@NotNull FlightSearchParams flightSearchParams, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        ud1 tripType;
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        List<FlightsJourneyCriteriaInput> bexJourneyCriteria = toBexJourneyCriteria(flightSearchParams);
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(flightSearchParams.getSearchPreferences());
        List<TravelerDetailsInput> travelerDetailsInput = getTravelerDetailsInput(flightSearchParams);
        FlightSearchParams.TripType tripType2 = flightSearchParams.getTripType();
        if (tripType2 == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202152j;
        }
        PrimaryFlightCriteriaInput primaryFlightCriteriaInput = new PrimaryFlightCriteriaInput(bexJourneyCriteria, present, travelerDetailsInput, tripType);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b = null;
        if (shoppingSearchCriteriaInput != null) {
            List<SelectedValueInput> listM146515a = shoppingSearchCriteriaInput.m150482g().m146515a();
            if (listM146515a != null) {
                ?? arrayList = new ArrayList();
                for (Object obj : listM146515a) {
                    SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
                    if (!Intrinsics.m123810e(selectedValueInput.getId(), "mode") || !Intrinsics.m123810e(selectedValueInput.getValue(), ClickstreamConstants.SEARCH_CATEGORY)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    shoppingSearchCriteriaInputM150476b = arrayList;
                }
            }
            shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, companion.m146519c(shoppingSearchCriteriaInputM150476b), 15, null);
        }
        return new FlightSearchCriteriaInput(primaryFlightCriteriaInput, companion.m146519c(shoppingSearchCriteriaInputM150476b));
    }

    public static /* synthetic */ FlightSearchCriteriaInput createSearchCriteriaInput$default(FlightSearchParams flightSearchParams, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shoppingSearchCriteriaInput = null;
        }
        return createSearchCriteriaInput(flightSearchParams, shoppingSearchCriteriaInput);
    }

    @NotNull
    public static final FlightsSearchPreferencesInput getBexSearchPreferences(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        return new FlightsSearchPreferencesInput(null, null, getFlightsCabinClass(flightSearchParams), 3, null);
    }

    @NotNull
    public static final List<FlightsTravelerDetailsInput> getBexTravelerDetails(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        ArrayList arrayList = new ArrayList();
        int adults = flightSearchParams.getAdults();
        Triple<List<Integer>, List<Integer>, List<Integer>> childrenGroups = getChildrenGroups(flightSearchParams.getChildren());
        List<Integer> listM122985a = childrenGroups.m122985a();
        List<Integer> listM122986b = childrenGroups.m122986b();
        List<Integer> listM122987c = childrenGroups.m122987c();
        arrayList.add(new FlightsTravelerDetailsInput(null, adults, td1.f201453g, 1, null));
        if (!listM122985a.isEmpty()) {
            arrayList.add(new FlightsTravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(listM122985a), listM122985a.size(), flightSearchParams.getInfantSeatingInLap() ? td1.f201455i : td1.f201456j));
        }
        if (listM122986b.isEmpty() && listM122987c.isEmpty()) {
            return arrayList;
        }
        arrayList.add(new FlightsTravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123319V0(listM122986b, listM122987c)), listM122986b.size() + listM122987c.size(), td1.f201454h));
        return arrayList;
    }

    private static final Triple<List<Integer>, List<Integer>, List<Integer>> getChildrenGroups(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < 2) {
                arrayList3.add(Integer.valueOf(iIntValue));
            } else if (iIntValue < 12) {
                arrayList2.add(Integer.valueOf(iIntValue));
            } else {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        return new Triple<>(arrayList3, arrayList2, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final md0.t11 getFlightsCabinClass(com.expedia.bookings.data.flights.FlightSearchParams r4) {
        /*
            com.expedia.bookings.utils.FlightClassType r0 = new com.expedia.bookings.utils.FlightClassType
            r0.<init>()
            java.lang.String r4 = r4.getFlightCabinClass()
            java.lang.String r1 = "toLowerCase(...)"
            java.lang.String r2 = "getDefault(...)"
            if (r4 == 0) goto L1f
            java.util.Locale r3 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            java.lang.String r4 = r4.toLowerCase(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            if (r4 != 0) goto L33
        L1f:
            md0.t11 r4 = md0.t11.f201226i
            java.lang.String r4 = r4.getRawValue()
            java.util.Locale r3 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            java.lang.String r4 = r4.toLowerCase(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
        L33:
            java.lang.String r4 = r0.getCabinClass(r4)
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.PREMIUM_COACH
            java.lang.String r0 = r0.getCabinClassCode()
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r0)
            if (r0 == 0) goto L46
            md0.t11 r4 = md0.t11.f201228k
            return r4
        L46:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.BUSINESS
            java.lang.String r0 = r0.getCabinClassCode()
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r0)
            if (r0 == 0) goto L55
            md0.t11 r4 = md0.t11.f201225h
            return r4
        L55:
            com.expedia.bookings.utils.FlightClassType$CabinCode r0 = com.expedia.bookings.utils.FlightClassType.CabinCode.FIRST
            java.lang.String r0 = r0.getCabinClassCode()
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r0)
            if (r4 == 0) goto L64
            md0.t11 r4 = md0.t11.f201227j
            return r4
        L64:
            md0.t11 r4 = md0.t11.f201226i
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.flights.FlightSearchParamsBexExtensionsKt.getFlightsCabinClass(com.expedia.bookings.data.flights.FlightSearchParams):md0.t11");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c A[PHI: r3
  0x001c: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v8 java.lang.String) binds: [B:22:0x002b, B:14:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final md0.FlightsJourneyCriteriaInput getFlightsJourneyCriteriaInput(com.expedia.bookings.data.SuggestionV4 r14, com.expedia.bookings.data.SuggestionV4 r15, org.joda.time.LocalDate r16, md0.t11 r17) {
        /*
            java.lang.String r1 = ""
            r2 = 0
            if (r14 == 0) goto L1e
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r3 = r14.hierarchyInfo
            if (r3 == 0) goto L1e
            com.expedia.bookings.data.SuggestionV4$Airport r3 = r3.airport
            if (r3 == 0) goto L1e
            java.lang.String r3 = r3.airportCode
            if (r3 == 0) goto L1e
            int r4 = r3.length()
            if (r4 <= 0) goto L18
            goto L19
        L18:
            r3 = r2
        L19:
            if (r3 != 0) goto L1c
            goto L1e
        L1c:
            r10 = r3
            goto L2e
        L1e:
            if (r14 == 0) goto L2a
            com.expedia.bookings.data.SuggestionV4$RegionNames r14 = r14.regionNames
            if (r14 == 0) goto L2a
            java.lang.String r14 = r14.getAnyAvailableName()
            r3 = r14
            goto L2b
        L2a:
            r3 = r2
        L2b:
            if (r3 != 0) goto L1c
            r10 = r1
        L2e:
            if (r15 == 0) goto L49
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r14 = r15.hierarchyInfo
            if (r14 == 0) goto L49
            com.expedia.bookings.data.SuggestionV4$Airport r14 = r14.airport
            if (r14 == 0) goto L49
            java.lang.String r14 = r14.airportCode
            if (r14 == 0) goto L49
            int r3 = r14.length()
            if (r3 <= 0) goto L43
            goto L44
        L43:
            r14 = r2
        L44:
            if (r14 != 0) goto L47
            goto L49
        L47:
            r7 = r14
            goto L58
        L49:
            if (r15 == 0) goto L53
            com.expedia.bookings.data.SuggestionV4$RegionNames r14 = r15.regionNames
            if (r14 == 0) goto L53
            java.lang.String r2 = r14.getAnyAvailableName()
        L53:
            if (r2 != 0) goto L57
            r7 = r1
            goto L58
        L57:
            r7 = r2
        L58:
            md0.fc0 r6 = toDateInput(r16)
            md0.j51 r4 = new md0.j51
            ma.w0$b r14 = ma.AbstractC46506w0.INSTANCE
            r0 = r17
            ma.w0 r9 = r14.m146519c(r0)
            r12 = 73
            r13 = 0
            r5 = 0
            r8 = 0
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.flights.FlightSearchParamsBexExtensionsKt.getFlightsJourneyCriteriaInput(com.expedia.bookings.data.SuggestionV4, com.expedia.bookings.data.SuggestionV4, org.joda.time.LocalDate, md0.t11):md0.j51");
    }

    @NotNull
    public static final List<TravelerDetailsInput> getTravelerDetailsInput(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        ArrayList arrayList = new ArrayList();
        for (FlightsTravelerDetailsInput flightsTravelerDetailsInput : getBexTravelerDetails(flightSearchParams)) {
            List<Integer> listM146515a = flightsTravelerDetailsInput.m156148a().m146515a();
            if (listM146515a != null) {
                Iterator<T> it = listM146515a.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TravelerDetailsInput(new AbstractC46506w0.Present(Integer.valueOf(((Number) it.next()).intValue())), convertToTravelerDetailsType(flightsTravelerDetailsInput)));
                }
            } else {
                Iterator<Integer> it4 = C41123b.m123986x(flightsTravelerDetailsInput.getCount(), 1).iterator();
                while (it4.hasNext()) {
                    ((IntIterator) it4).nextInt();
                    arrayList.add(new TravelerDetailsInput(null, convertToTravelerDetailsType(flightsTravelerDetailsInput), 1, null));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<FlightsJourneyCriteriaInput> toBexJourneyCriteria(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        ArrayList arrayList = new ArrayList();
        int numberOfLegs = flightSearchParams.getNumberOfLegs();
        for (int i14 = 0; i14 < numberOfLegs; i14++) {
            arrayList.add(getFlightsJourneyCriteriaInput(flightSearchParams.getDepartureAirport(i14), flightSearchParams.getArrivalAirport(i14), flightSearchParams.getTravelDate(i14), getFlightsCabinClass(flightSearchParams)));
        }
        return arrayList;
    }

    @NotNull
    public static final DateInput toDateInput(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthOfYear(), localDate.getYear());
    }

    @NotNull
    public static final TripsSaveItemInput toTripsSaveItemInput(@NotNull FlightSearchParams flightSearchParams, String str, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new TripsSaveItemInput(companion.m146519c(str), new TripsProductSearchCriteriaInput(companion.m146519c(createSearchCriteriaInput(flightSearchParams, shoppingSearchCriteriaInput)), null, null, 6, null));
    }

    public static /* synthetic */ TripsSaveItemInput toTripsSaveItemInput$default(FlightSearchParams flightSearchParams, String str, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            shoppingSearchCriteriaInput = null;
        }
        return toTripsSaveItemInput(flightSearchParams, str, shoppingSearchCriteriaInput);
    }
}
