package com.expedia.dealdiscovery.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealDiscoveryKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/dealdiscovery/performance/DealDiscoveryKeyComponents;", "", "<init>", "()V", "getKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealDiscoveryKeyComponents {
    public static final int $stable = 0;

    @NotNull
    public final Set<KeyComponent> getKeyComponents() {
        return DealDiscoveryKeyComponentsKt.dealDiscoveryKeyComponents();
    }
}
