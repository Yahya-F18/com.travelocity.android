package com.expedia.shopping.flights.search.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.performance.SearchComponentId;
import com.expedia.search.performance.SearchOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightLaunchKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/performance/FlightLaunchKeyComponents;", "", "<init>", "()V", "getKeyComponentsIds", "", "", "getKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightLaunchKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public final Set<KeyComponent> getKeyComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.FLIGHT_LAUNCH, SearchComponentId.FLIGHT_SEARCH, C41062e.m123518e(SearchOperation.FLIGHT_SEARCH.getOperation()), null, 8, null));
    }

    @NotNull
    public final List<String> getKeyComponentsIds() {
        Set<KeyComponent> keyComponents = getKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(keyComponents, 10));
        Iterator<T> it = keyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
