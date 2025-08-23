package com.expedia.bookings.launch.performacentti;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.performance.ComponentId;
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
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\b\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/performacentti/HomeKeyComponents;", "", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "getKeyComponentsIds", "", "", "getKeyComponents", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "isVRBOorHCOMorHomeAway", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HomeKeyComponents {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public HomeKeyComponents(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    private final boolean isVRBOorHCOMorHomeAway() {
        return this.productFlavourFeatureConfig.isVrBrand() || this.productFlavourFeatureConfig.isHomeAwayBrand() || this.productFlavourFeatureConfig.isHcomBrand();
    }

    @NotNull
    public final Set<KeyComponent> getKeyComponents() {
        ScreenId screenId = ScreenId.HOME;
        return C41081x.m123634j(new KeyComponent(screenId, HomeComponentId.LOB_SELECTOR, C41062e.m123518e(HomeComponentOperation.PRODUCT_SELECTOR_QUERY.getOperation()), null, 8, null), new KeyComponent(screenId, SearchComponentId.LODGING_FOCUSED_SEARCH_ENTRY, C41062e.m123518e(SearchOperation.LODGING_FOCUSED_SEARCH_ENTRY.getOperation()), null, 8, null));
    }

    @NotNull
    public final List<String> getKeyComponentsIds() {
        Set<KeyComponent> keyComponents = getKeyComponents();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keyComponents) {
            ComponentId componentId = ((KeyComponent) obj).getComponentId();
            boolean zIsVRBOorHCOMorHomeAway = true;
            if (componentId == HomeComponentId.LOB_SELECTOR) {
                if (isVRBOorHCOMorHomeAway()) {
                    zIsVRBOorHCOMorHomeAway = false;
                }
            } else if (componentId == SearchComponentId.LODGING_FOCUSED_SEARCH_ENTRY) {
                zIsVRBOorHCOMorHomeAway = isVRBOorHCOMorHomeAway();
            }
            if (zIsVRBOorHCOMorHomeAway) {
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
}
