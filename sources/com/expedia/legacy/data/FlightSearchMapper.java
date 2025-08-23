package com.expedia.legacy.data;

import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.flights.FlightMultiDestinationSearchParam;
import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightSearchMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0004\b\u0015\u0010\u0016R%\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00070\u00070\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\f\"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/legacy/data/FlightSearchMapper;", "", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "getTripType", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "getFlightSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "", "isSearchParamsInitialized", "()Z", "", "maxStay", "maxRange", "", "selectedOutboundLegId", "buildParamsForInboundSearch", "(IILjava/lang/String;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", "", "getRegionIdList", "()Ljava/util/List;", "Lvt3/b;", "kotlin.jvm.PlatformType", "clientSearchParams", "Lvt3/b;", "getClientSearchParams", "()Lvt3/b;", "flightSearchParams", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "isFirstVisit", "Z", "setFirstVisit", "(Z)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchMapper {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<FlightSearchParams> clientSearchParams;
    private FlightSearchParams flightSearchParams;
    private boolean isFirstVisit;

    /* compiled from: FlightSearchMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightSearchParams.TripType.MULTI_DEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightSearchMapper() {
        C78332b<FlightSearchParams> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.clientSearchParams = c78332bM246056c;
        this.isFirstVisit = true;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.data.FlightSearchMapper.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightSearchParams flightSearchParams) {
                FlightSearchMapper.this.flightSearchParams = flightSearchParams;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRegionIdList$lambda$0(FlightMultiDestinationSearchParam flightMultiDestinationSearchParam) {
        return flightMultiDestinationSearchParam.getArrivalAirport().gaiaId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRegionIdList$lambda$1(Function1 function1, Object obj) {
        return (String) function1.invoke(obj);
    }

    @NotNull
    public final FlightSearchParams buildParamsForInboundSearch(int maxStay, int maxRange, String selectedOutboundLegId) {
        FlightSearchParams.Builder builderSelectedLegID = new FlightSearchParams.Builder(maxStay, maxRange).tripType(FlightSearchParams.TripType.RETURN).legNo(1).selectedLegID(selectedOutboundLegId);
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        FlightSearchParams flightSearchParams2 = null;
        if (flightSearchParams == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams = null;
        }
        FlightSearchParams.Builder builderFlightCabinClass = builderSelectedLegID.flightCabinClass(flightSearchParams.getFlightCabinClass());
        FlightSearchParams flightSearchParams3 = this.flightSearchParams;
        if (flightSearchParams3 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams3 = null;
        }
        FlightSearchParams.Builder featureOverride = builderFlightCabinClass.setFeatureOverride(flightSearchParams3.getFeatureOverride());
        FlightSearchParams flightSearchParams4 = this.flightSearchParams;
        if (flightSearchParams4 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams4 = null;
        }
        BaseSearchParams.Builder builderInfantSeatingInLap = featureOverride.infantSeatingInLap(flightSearchParams4.getInfantSeatingInLap());
        FlightSearchParams flightSearchParams5 = this.flightSearchParams;
        if (flightSearchParams5 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams5 = null;
        }
        BaseSearchParams.Builder builderOrigin = builderInfantSeatingInLap.origin(flightSearchParams5.getDepartureAirport());
        FlightSearchParams flightSearchParams6 = this.flightSearchParams;
        if (flightSearchParams6 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams6 = null;
        }
        BaseSearchParams.Builder builderDestination = builderOrigin.destination(flightSearchParams6.getArrivalAirport());
        FlightSearchParams flightSearchParams7 = this.flightSearchParams;
        if (flightSearchParams7 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams7 = null;
        }
        BaseSearchParams.Builder builderStartDate = builderDestination.startDate(flightSearchParams7.getDepartureDate());
        FlightSearchParams flightSearchParams8 = this.flightSearchParams;
        if (flightSearchParams8 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams8 = null;
        }
        BaseSearchParams.Builder builderEndDate = builderStartDate.endDate(flightSearchParams8.getReturnDate());
        FlightSearchParams flightSearchParams9 = this.flightSearchParams;
        if (flightSearchParams9 == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams9 = null;
        }
        BaseSearchParams.Builder builderAdults = builderEndDate.adults(flightSearchParams9.getAdults());
        FlightSearchParams flightSearchParams10 = this.flightSearchParams;
        if (flightSearchParams10 == null) {
            Intrinsics.m123828w("flightSearchParams");
        } else {
            flightSearchParams2 = flightSearchParams10;
        }
        BaseSearchParams baseSearchParamsBuild = builderAdults.children(flightSearchParams2.getChildren()).build();
        Intrinsics.m123813h(baseSearchParamsBuild, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams");
        return (FlightSearchParams) baseSearchParamsBuild;
    }

    @NotNull
    public final C78332b<FlightSearchParams> getClientSearchParams() {
        return this.clientSearchParams;
    }

    @NotNull
    public final FlightSearchParams getFlightSearchParams() {
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        if (flightSearchParams != null) {
            return flightSearchParams;
        }
        Intrinsics.m123828w("flightSearchParams");
        return null;
    }

    @NotNull
    public final List<String> getRegionIdList() {
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        FlightSearchParams flightSearchParams2 = null;
        if (flightSearchParams == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams = null;
        }
        FlightSearchParams.TripType tripType = flightSearchParams.getTripType();
        int i14 = tripType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
        if (i14 == 1) {
            FlightSearchParams flightSearchParams3 = this.flightSearchParams;
            if (flightSearchParams3 == null) {
                Intrinsics.m123828w("flightSearchParams");
            } else {
                flightSearchParams2 = flightSearchParams3;
            }
            return C41062e.m123518e(flightSearchParams2.getArrivalAirport().gaiaId);
        }
        if (i14 == 2) {
            FlightSearchParams flightSearchParams4 = this.flightSearchParams;
            if (flightSearchParams4 == null) {
                Intrinsics.m123828w("flightSearchParams");
                flightSearchParams4 = null;
            }
            String str = flightSearchParams4.getArrivalAirport().gaiaId;
            FlightSearchParams flightSearchParams5 = this.flightSearchParams;
            if (flightSearchParams5 == null) {
                Intrinsics.m123828w("flightSearchParams");
            } else {
                flightSearchParams2 = flightSearchParams5;
            }
            return C41063f.m123530q(str, flightSearchParams2.getDepartureAirport().gaiaId);
        }
        if (i14 != 3) {
            return C41063f.m123527n();
        }
        FlightSearchParams flightSearchParams6 = this.flightSearchParams;
        if (flightSearchParams6 == null) {
            Intrinsics.m123828w("flightSearchParams");
        } else {
            flightSearchParams2 = flightSearchParams6;
        }
        List<FlightMultiDestinationSearchParam> trips = flightSearchParams2.getTrips();
        Intrinsics.m123812g(trips);
        Stream<FlightMultiDestinationSearchParam> stream = trips.stream();
        final Function1 function1 = new Function1() { // from class: com.expedia.legacy.data.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightSearchMapper.getRegionIdList$lambda$0((FlightMultiDestinationSearchParam) obj);
            }
        };
        Object objCollect = stream.map(new Function() { // from class: com.expedia.legacy.data.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FlightSearchMapper.getRegionIdList$lambda$1(function1, obj);
            }
        }).collect(Collectors.toList());
        Intrinsics.m123812g(objCollect);
        return (List) objCollect;
    }

    @NotNull
    public final FlightSearchParams.TripType getTripType() {
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        if (flightSearchParams == null) {
            Intrinsics.m123828w("flightSearchParams");
            flightSearchParams = null;
        }
        FlightSearchParams.TripType tripType = flightSearchParams.getTripType();
        return tripType == null ? FlightSearchParams.TripType.RETURN : tripType;
    }

    /* renamed from: isFirstVisit, reason: from getter */
    public final boolean getIsFirstVisit() {
        return this.isFirstVisit;
    }

    public final boolean isSearchParamsInitialized() {
        return this.flightSearchParams != null;
    }

    public final void setFirstVisit(boolean z14) {
        this.isFirstVisit = z14;
    }
}
