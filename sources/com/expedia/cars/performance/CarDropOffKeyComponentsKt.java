package com.expedia.cars.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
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

/* compiled from: CarDropOffKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, m122960d2 = {"carDropOffKeyComponentIds", "", "", "carDropOffKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDropOffKeyComponentsKt {
    @NotNull
    public static final List<String> carDropOffKeyComponentIds() {
        Set<KeyComponent> setCarDropOffKeyComponents = carDropOffKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(setCarDropOffKeyComponents, 10));
        Iterator<T> it = setCarDropOffKeyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public static final Set<KeyComponent> carDropOffKeyComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.CARS_DROP_OFF, CarDropOffKeyComponentId.CARS_DROP_OFF_VIEW, C41062e.m123518e("CarDropOffSearch"), null, 8, null));
    }
}
