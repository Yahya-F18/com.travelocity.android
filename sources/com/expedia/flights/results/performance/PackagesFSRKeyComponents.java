package com.expedia.flights.results.performance;

import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.flights.shared.FlightsConstants;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesFSRKeyComponents.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001c\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/results/performance/PackagesFSRKeyComponents;", "", "<init>", "()V", "getComponentsIds", "", "", "screenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "getComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "getPackagesFlightResultsScreenId", "tripType", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", FlightsConstants.LEG_NUMBER, "", "Lcom/expedia/flights/results/LegNumber;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackagesFSRKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesFSRKeyComponents INSTANCE = new PackagesFSRKeyComponents();

    private PackagesFSRKeyComponents() {
    }

    @NotNull
    public final Set<KeyComponent> getComponents() {
        Set<ScreenId> setM123634j = C41081x.m123634j(ScreenId.PACKAGES_FLIGHTS_SRP_RETURN_IN, ScreenId.PACKAGES_FLIGHTS_SRP_RETURN_OUT);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setM123634j, 10));
        for (ScreenId screenId : setM123634j) {
            int i14 = 8;
            DefaultConstructorMarker defaultConstructorMarker = null;
            KeyComponentValidator keyComponentValidator = null;
            arrayList.add(C41081x.m123634j(new KeyComponent(screenId, PackagesFSRComponentId.PACKAGES_FLIGHTS_LISTING, C41062e.m123518e("androidFlightsResultsFlightsSearch"), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, PackagesFSRComponentId.PACKAGES_STEP_INDICATOR, C41062e.m123518e("androidMultiItemStepIndicator"), keyComponentValidator, i14, defaultConstructorMarker)));
        }
        return CollectionsKt.m123362v1(C41064g.m123538A(arrayList));
    }

    @NotNull
    public final List<String> getComponentsIds(@NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Set<KeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : components) {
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

    public final ScreenId getPackagesFlightResultsScreenId(@NotNull FlightSearchParams.TripType tripType, int legNumber) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        if (tripType == FlightSearchParams.TripType.RETURN) {
            return legNumber == 0 ? ScreenId.PACKAGES_FLIGHTS_SRP_RETURN_OUT : ScreenId.PACKAGES_FLIGHTS_SRP_RETURN_IN;
        }
        return null;
    }
}
