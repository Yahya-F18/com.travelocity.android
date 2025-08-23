package com.expedia.flights.results.performance;

import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightResultsKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001\u001a\u001a\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\f¨\u0006\r"}, m122960d2 = {"flightResultsKeyComponentIds", "", "", "screenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "flightResultsKeyComponents", "Lcom/expedia/performance/tracker/model/KeyComponent;", "getFlightResultsScreenId", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightResultsKeyComponentsKt {

    /* compiled from: FlightResultsKeyComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.MULTI_DEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final List<String> flightResultsKeyComponentIds(@NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        List<KeyComponent> listFlightResultsKeyComponents = flightResultsKeyComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFlightResultsKeyComponents) {
            if (((KeyComponent) obj).getScreenId() == screenId) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList2;
    }

    @NotNull
    public static final List<KeyComponent> flightResultsKeyComponents() {
        List listM123530q = C41063f.m123530q(ScreenId.FLIGHTS_SRP_ONEWAY, ScreenId.FLIGHTS_SRP_RETURN_OUT, ScreenId.FLIGHTS_SRP_RETURN_IN, ScreenId.FLIGHTS_SRP_MULTI_0, ScreenId.FLIGHTS_SRP_MULTI_1, ScreenId.FLIGHTS_SRP_MULTI_2, ScreenId.FLIGHTS_SRP_MULTI_3, ScreenId.FLIGHTS_SRP_MULTI_4);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123530q, 10));
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            arrayList.add(new KeyComponent((ScreenId) it.next(), FlightResultsComponentId.FLIGHTS_LISTING, C41062e.m123518e("androidFlightsResultsFlightsSearch"), null, 8, null));
        }
        return arrayList;
    }

    @NotNull
    public static final ScreenId getFlightResultsScreenId(@NotNull FlightSearchParams.TripType tripType, int i14) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        int i15 = WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
        return i15 != 1 ? i15 != 2 ? ScreenId.FLIGHTS_SRP_ONEWAY : i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? ScreenId.FLIGHTS_SRP_MULTI_4 : ScreenId.FLIGHTS_SRP_MULTI_3 : ScreenId.FLIGHTS_SRP_MULTI_2 : ScreenId.FLIGHTS_SRP_MULTI_1 : ScreenId.FLIGHTS_SRP_MULTI_0 : i14 == 0 ? ScreenId.FLIGHTS_SRP_RETURN_OUT : ScreenId.FLIGHTS_SRP_RETURN_IN;
    }
}
