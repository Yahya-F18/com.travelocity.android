package com.expedia.flights.flightsInfoSite.performance;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;", "", "<init>", "()V", "getComponentsIds", "", "", "getComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public final Set<KeyComponent> getComponents() {
        ScreenId screenId = ScreenId.FLIGHTS_INFOSITE;
        int i14 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        KeyComponentValidator keyComponentValidator = null;
        return C41081x.m123634j(new KeyComponent(screenId, FlightsInfoSiteComponentId.FLIGHT_JOURNEY_SUMMARY, C41062e.m123518e(FlightsInfoSiteComponentRequest.FLIGHT_JOURNEY_SUMMARY.getRequestName()), null, 8, null), new KeyComponent(screenId, FlightsInfoSiteComponentId.FLIGHT_ONE_CLICK_FARE_UPGRADE, C41062e.m123518e(FlightsInfoSiteComponentRequest.FLIGHT_ONE_CLICK_FARE_UPGRADE.getRequestName()), keyComponentValidator, i14, defaultConstructorMarker), new KeyComponent(screenId, FlightsInfoSiteComponentId.FLIGHT_PRICE_SUMMARY, C41062e.m123518e(FlightsInfoSiteComponentRequest.FLIGHT_PRICE_SUMMARY.getRequestName()), keyComponentValidator, i14, defaultConstructorMarker));
    }

    @NotNull
    public final List<String> getComponentsIds() {
        Set<KeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(components, 10));
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
