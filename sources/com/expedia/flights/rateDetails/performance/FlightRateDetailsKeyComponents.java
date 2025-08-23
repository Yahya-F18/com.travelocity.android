package com.expedia.flights.rateDetails.performance;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p452nq.FlightsJourneySummaryLoadedQuery;
import p603sq.FlightsOneClickFareUpgradeLoadedQuery;

/* compiled from: FlightRateDetailsComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/performance/FlightRateDetailsKeyComponents;", "", "<init>", "()V", "flightRateDetailsComponentIds", "", "", "flightRateDetailsComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightRateDetailsKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public final List<String> flightRateDetailsComponentIds() {
        Set<KeyComponent> setFlightRateDetailsComponents = flightRateDetailsComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setFlightRateDetailsComponents, 10));
        Iterator<T> it = setFlightRateDetailsComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public final Set<KeyComponent> flightRateDetailsComponents() {
        ScreenId screenId = ScreenId.FLIGHTS_INFOSITE;
        return C41081x.m123634j(new KeyComponent(screenId, FlightRateDetailsComponentId.FLIGHT_JOURNEY_SUMMARY, C41062e.m123518e("androidFlightsRateDetailFlightsDetailLoaded"), null, 8, null), new KeyComponent(screenId, FlightRateDetailsComponentId.FLIGHT_SHARED_UI_JOURNEY_SUMMARY, C41062e.m123518e("FlightsJourneySummaryLoadedQuery"), new KeyComponentValidator() { // from class: com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents.flightRateDetailsComponents.1
            @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
            public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                return operation instanceof FlightsJourneySummaryLoadedQuery;
            }
        }), new KeyComponent(screenId, FlightRateDetailsComponentId.FLIGHT_ONE_CLICK_FARE_UPGRADE, C41062e.m123518e("FlightsOneClickFareUpgradeLoadedQuery"), new KeyComponentValidator() { // from class: com.expedia.flights.rateDetails.performance.FlightRateDetailsKeyComponents.flightRateDetailsComponents.2
            @Override // com.expedia.bookings.androidcommon.performance.KeyComponentValidator
            public <D extends InterfaceC46502u0.a> boolean isValid(InterfaceC46502u0<D> operation) {
                return operation instanceof FlightsOneClickFareUpgradeLoadedQuery;
            }
        }));
    }
}
