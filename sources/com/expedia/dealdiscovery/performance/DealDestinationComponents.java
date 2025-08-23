package com.expedia.dealdiscovery.performance;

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

/* compiled from: DealDestinationComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/dealdiscovery/performance/DealDestinationComponents;", "", "<init>", "()V", "getComponentsIds", "", "", "getKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DealDestinationComponents {
    public static final int $stable = 0;

    @NotNull
    public static final DealDestinationComponents INSTANCE = new DealDestinationComponents();

    private DealDestinationComponents() {
    }

    @NotNull
    public final List<String> getComponentsIds() {
        Set<KeyComponent> keyComponents = getKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(keyComponents, 10));
        Iterator<T> it = keyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @NotNull
    public final Set<KeyComponent> getKeyComponents() {
        return C41080w.m123628d(new KeyComponent(ScreenId.DEAL_DESTINATION, DealDiscoveryComponentId.DEALS_GROUP, C41062e.m123518e("DealListingResultQuery"), null, 8, null));
    }
}
