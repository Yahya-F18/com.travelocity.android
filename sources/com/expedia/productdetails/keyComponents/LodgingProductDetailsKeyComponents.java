package com.expedia.productdetails.keyComponents;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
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

/* compiled from: LodgingProductDetailsKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/productdetails/keyComponents/LodgingProductDetailsKeyComponents;", "Lcom/expedia/productdetails/keyComponents/ProductDetailLoBKeyComponents;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "isTemplatingEnabled", "", "isTopPdpRedesignEnabled", "isGuestChoiceV2Enabled", "isTablet", "getScreenId", "Lcom/expedia/performance/tracker/model/ScreenId;", "getComponentsIds", "", "", "nttiComponentListTypes", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "getComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingProductDetailsKeyComponents implements ProductDetailLoBKeyComponents {
    public static final int $stable = 8;
    private final boolean isGuestChoiceV2Enabled;
    private final boolean isTablet;
    private final boolean isTemplatingEnabled;
    private final boolean isTopPdpRedesignEnabled;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public LodgingProductDetailsKeyComponents(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull TnLEvaluator tnLEvaluator, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.isTemplatingEnabled = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.LODGING_PDP_CONTAINER_REMOTE_TEMPLATE, false, 2, null);
        this.isTopPdpRedesignEnabled = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.TOP_OF_PDP_REDESIGN, false, 2, null);
        this.isGuestChoiceV2Enabled = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
        this.isTablet = deviceTypeProvider.isTablet();
    }

    public static /* synthetic */ Set getComponents$default(LodgingProductDetailsKeyComponents lodgingProductDetailsKeyComponents, PdpNTTIComponentListTypes pdpNTTIComponentListTypes, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            pdpNTTIComponentListTypes = PdpNTTIComponentListTypes.APP_LAUNCH;
        }
        return lodgingProductDetailsKeyComponents.getComponents(pdpNTTIComponentListTypes);
    }

    @NotNull
    public final Set<ScreenKeyComponent> getComponents(@NotNull PdpNTTIComponentListTypes nttiComponentListTypes) {
        Intrinsics.checkNotNullParameter(nttiComponentListTypes, "nttiComponentListTypes");
        return this.productFlavourFeatureConfig.getPdpKeyComponents(true, this.isTemplatingEnabled, this.isGuestChoiceV2Enabled, this.isTopPdpRedesignEnabled, this.isTablet, nttiComponentListTypes);
    }

    @Override // com.expedia.keyComponents.LobKeyComponents
    @NotNull
    public List<String> getComponentsIds(@NotNull PdpNTTIComponentListTypes nttiComponentListTypes) {
        Intrinsics.checkNotNullParameter(nttiComponentListTypes, "nttiComponentListTypes");
        Set<ScreenKeyComponent> components = getComponents(nttiComponentListTypes);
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
        return ScreenId.UNIVERSAL_LODGING_PDP;
    }
}
