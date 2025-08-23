package com.expedia.hotels.infosite.performance;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdpKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/infosite/performance/PdpKeyComponents;", "", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;)V", "isTopPdpRedesignEnabled", "", "isGuestChoiceV2Enabled", "isTablet", "getKeyComponents", "", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "getPdpKeyComponentsIds", "", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PdpKeyComponents {
    public static final int $stable = 8;
    private final boolean isGuestChoiceV2Enabled;
    private final boolean isTablet;
    private final boolean isTopPdpRedesignEnabled;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    public PdpKeyComponents(@NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull TnLEvaluator tnLEvaluator, @NotNull DeviceTypeProvider deviceTypeProvider) {
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.isTopPdpRedesignEnabled = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.TOP_OF_PDP_REDESIGN, false, 2, null);
        this.isGuestChoiceV2Enabled = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
        this.isTablet = deviceTypeProvider.isTablet();
    }

    @NotNull
    public final Set<ScreenKeyComponent> getKeyComponents() {
        return this.productFlavourFeatureConfig.getPdpKeyComponents(false, false, this.isGuestChoiceV2Enabled, this.isTopPdpRedesignEnabled, this.isTablet, PdpNTTIComponentListTypes.NTTI_LEGACY);
    }

    @NotNull
    public final List<String> getPdpKeyComponentsIds() {
        Set<ScreenKeyComponent> keyComponents = getKeyComponents();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(keyComponents, 10));
        Iterator<T> it = keyComponents.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScreenKeyComponent) it.next()).getComponentId().getId());
        }
        return arrayList;
    }
}
