package com.expedia.packages.udp.performance;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUDPKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/udp/performance/PackagesUDPKeyComponents;", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getComponentsIds", "", "", "getComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "isUDPPerformanceEnabled", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPKeyComponents {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PackagesUDPKeyComponents(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final Set<KeyComponent> getComponents() {
        Set setM123626b = C41080w.m123626b();
        if (!isUDPPerformanceEnabled()) {
            setM123626b.add(new KeyComponent(ScreenId.PACKAGES_UDP, PackagesUDPComponentId.PACKAGE_DETAILS, C41062e.m123518e(PackagesUDPComponentRequest.PACKAGE_DETAILS_REQUEST.getRequestName()), null, 8, null));
        }
        setM123626b.add(new KeyComponent(ScreenId.PACKAGES_UDP, PackagesUDPComponentId.PACKAGE_LODGING_PRODUCT_CARD, C41062e.m123518e(PackagesUDPComponentRequest.PACKAGE_LODGING_PRODUCT_CARD_REQUEST.getRequestName()), null, 8, null));
        return C41080w.m123625a(setM123626b);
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

    public final boolean isUDPPerformanceEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_UDP_PACKAGE_DETAIL_QUERY_SPLIT_EXPERIENCE, false, 2, null) && TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_UDP_PERFORMANCE_IMPROVEMENT, false, 2, null);
    }
}
