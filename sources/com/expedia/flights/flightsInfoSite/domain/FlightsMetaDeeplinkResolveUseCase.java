package com.expedia.flights.flightsInfoSite.domain;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.ChildTraveler;
import com.expedia.bookings.data.Location;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.C14424R;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository;
import com.expedia.flights.search.utils.FlightSearchFragmentJourneyHelper;
import com.expedia.legacy.data.FlightSearchLeg;
import com.expedia.legacy.utils.FlightsDataUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import xv3.AbstractC84087k0;

/* compiled from: FlightsMetaDeeplinkResolveUseCase.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0001B+\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/domain/FlightsMetaDeeplinkResolveUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkQueryInputs;", "Law3/i;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "flightsMetaDeeplinkResolveRepository", "Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;", "flightSearchFragmentJourneyHelper", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lxv3/k0;)V", "Lcom/expedia/flights/search/params/FlightSearchParams;", "searchParams", "convertToFormParams", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lcom/expedia/bookings/data/SuggestionV4;", "getDepartureSuggestion", "(Lcom/expedia/flights/search/params/FlightSearchParams;)Lcom/expedia/bookings/data/SuggestionV4;", "getArrivalSuggestion", "", "airportCode", "airportCodeToSuggestion", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "input", "doWork", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkQueryInputs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "Lcom/expedia/flights/search/utils/FlightSearchFragmentJourneyHelper;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsMetaDeeplinkResolveUseCase extends UseCase<FlightsMetaDeeplinkQueryInputs, InterfaceC5604i<? extends FlightSearchParams>> {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper;

    @NotNull
    private final FlightsMetaDeeplinkResolveRepository flightsMetaDeeplinkResolveRepository;

    /* compiled from: FlightsMetaDeeplinkResolveUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase", m123675f = "FlightsMetaDeeplinkResolveUseCase.kt", m123676l = {27}, m123677m = "doWork")
    /* renamed from: com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$1 */
    public static final class C144831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C144831(Continuation<? super C144831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsMetaDeeplinkResolveUseCase.this.doWork2((FlightsMetaDeeplinkQueryInputs) null, (Continuation<? super InterfaceC5604i<FlightSearchParams>>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsMetaDeeplinkResolveUseCase(@NotNull FlightsMetaDeeplinkResolveRepository flightsMetaDeeplinkResolveRepository, @NotNull FlightSearchFragmentJourneyHelper flightSearchFragmentJourneyHelper, @NotNull IFetchResources fetchResources, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(flightsMetaDeeplinkResolveRepository, "flightsMetaDeeplinkResolveRepository");
        Intrinsics.checkNotNullParameter(flightSearchFragmentJourneyHelper, "flightSearchFragmentJourneyHelper");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightsMetaDeeplinkResolveRepository = flightsMetaDeeplinkResolveRepository;
        this.flightSearchFragmentJourneyHelper = flightSearchFragmentJourneyHelper;
        this.fetchResources = fetchResources;
    }

    private final SuggestionV4 airportCodeToSuggestion(String airportCode) {
        return FlightsDataUtil.INSTANCE.getSuggestionFromDeeplinkLocation(airportCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightSearchParams convertToFormParams(com.expedia.flights.search.params.FlightSearchParams searchParams) {
        FlightSearchParams.Builder builder = new FlightSearchParams.Builder(this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight), this.fetchResources.mo279873int(C14424R.integer.calendar_max_duration_range_flight));
        List<FlightSearchLeg> queryLegs = searchParams.getQueryLegs();
        Intrinsics.checkNotNullExpressionValue(queryLegs, "getQueryLegs(...)");
        ArrayList<FlightSearchLeg> arrayList = new ArrayList();
        for (Object obj : queryLegs) {
            FlightSearchLeg flightSearchLeg = (FlightSearchLeg) obj;
            if (flightSearchLeg.getArrivalLocation() != null && flightSearchLeg.getDepartureLocation() != null && flightSearchLeg.getDepartureDate() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (FlightSearchLeg flightSearchLeg2 : arrayList) {
            String destinationId = flightSearchLeg2.getArrivalLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion = airportCodeToSuggestion(destinationId);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion);
            String destinationId2 = flightSearchLeg2.getDepartureLocation().getDestinationId();
            Intrinsics.checkNotNullExpressionValue(destinationId2, "getDestinationId(...)");
            SuggestionV4 suggestionV4AirportCodeToSuggestion2 = airportCodeToSuggestion(destinationId2);
            Intrinsics.m123812g(suggestionV4AirportCodeToSuggestion2);
            LocalDate departureDate = flightSearchLeg2.getDepartureDate();
            Intrinsics.checkNotNullExpressionValue(departureDate, "getDepartureDate(...)");
            arrayList2.add(new FlightMultiDestinationSearchParam(suggestionV4AirportCodeToSuggestion, suggestionV4AirportCodeToSuggestion2, departureDate));
        }
        FlightSearchParams.Builder builderTrips = builder.trips(arrayList2);
        FlightSearchParams.TripType tripType = searchParams.getTripType();
        if (tripType == null) {
            tripType = (searchParams.getDepartureDate() == null || searchParams.getReturnDate() != null) ? FlightSearchParams.TripType.RETURN : FlightSearchParams.TripType.ONE_WAY;
        }
        BaseSearchParams.Builder builderAdults = builderTrips.tripType(tripType).flightCabinClass(searchParams.getFlightCabinClass()).infantSeatingInLap(searchParams.getInfantSeatingInLap()).startDate(searchParams.getDepartureDate()).endDate(searchParams.getReturnDate()).origin(getDepartureSuggestion(searchParams)).destination(getArrivalSuggestion(searchParams)).adults(searchParams.getNumAdults());
        List<ChildTraveler> children = searchParams.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        List<ChildTraveler> list = children;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((ChildTraveler) it.next()).getAge()));
        }
        BaseSearchParams.Builder builderChildren = builderAdults.children(CollectionsKt.m123352q1(arrayList3));
        if (!builderChildren.areRequiredParamsFilled() || !builderChildren.hasValidDateDuration()) {
            return null;
        }
        BaseSearchParams baseSearchParamsBuild = builderChildren.build();
        Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams");
        return (FlightSearchParams) baseSearchParamsBuild;
    }

    private final SuggestionV4 getArrivalSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location arrivalLocation = flightSearchParams.getArrivalLocation();
        if (arrivalLocation == null || (destinationId = arrivalLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    private final SuggestionV4 getDepartureSuggestion(com.expedia.flights.search.params.FlightSearchParams flightSearchParams) {
        String destinationId;
        Location departureLocation = flightSearchParams.getDepartureLocation();
        if (departureLocation == null || (destinationId = departureLocation.getDestinationId()) == null) {
            return null;
        }
        return airportCodeToSuggestion(destinationId);
    }

    @Override // com.expedia.flights.flightsInfoSite.domain.UseCase
    public /* bridge */ /* synthetic */ Object doWork(FlightsMetaDeeplinkQueryInputs flightsMetaDeeplinkQueryInputs, Continuation<? super InterfaceC5604i<? extends FlightSearchParams>> continuation) {
        return doWork2(flightsMetaDeeplinkQueryInputs, (Continuation<? super InterfaceC5604i<FlightSearchParams>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: doWork, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork2(@org.jetbrains.annotations.NotNull final com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<com.expedia.bookings.data.flights.FlightSearchParams>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase.C144831
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$1 r0 = (com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase.C144831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$1 r0 = new com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.L$1
            r5 = r4
            com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs r5 = (com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs) r5
            java.lang.Object r4 = r0.L$0
            com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase r4 = (com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase) r4
            kotlin.ResultKt.m122984b(r6)
            goto L50
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository r6 = r4.flightsMetaDeeplinkResolveRepository
            java.lang.String r2 = r5.getJourneyContinuationId()
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.fetchFlightsMetaDeeplinkData(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$$inlined$map$1 r0 = new com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase$doWork$$inlined$map$1
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.domain.FlightsMetaDeeplinkResolveUseCase.doWork2(com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkQueryInputs, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
