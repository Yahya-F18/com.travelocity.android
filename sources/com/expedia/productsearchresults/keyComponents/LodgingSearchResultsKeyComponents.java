package com.expedia.productsearchresults.keyComponents;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchResultsKeyComponents.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/productsearchresults/keyComponents/LodgingSearchResultsKeyComponents;", "Lcom/expedia/productsearchresults/keyComponents/SearchResultsLoBKeyComponents;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "getScreenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "getComponentsIds", "", "", "nttiComponentListTypes", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "getComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingSearchResultsKeyComponents implements SearchResultsLoBKeyComponents {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public LodgingSearchResultsKeyComponents(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    @NotNull
    public final Set<ScreenKeyComponent> getComponents() {
        return this.productFlavourFeatureConfig.getSrpKeyComponents(true);
    }

    @Override // com.expedia.keyComponents.LobKeyComponents
    @NotNull
    public List<String> getComponentsIds(@NotNull PdpNTTIComponentListTypes nttiComponentListTypes) {
        Intrinsics.checkNotNullParameter(nttiComponentListTypes, "nttiComponentListTypes");
        Set<ScreenKeyComponent> components = getComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(components, 10));
        Iterator<T> it = components.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScreenKeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }

    @Override // com.expedia.keyComponents.LobKeyComponents
    @NotNull
    public ScreenId getScreenId() {
        return ScreenId.UNIVERSAL_LODGING_SRP;
    }
}
