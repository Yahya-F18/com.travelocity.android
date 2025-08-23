package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingListConfigProvider_Factory implements InterfaceC86007c<LodgingListConfigProvider> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LodgingListConfigProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.productFlavourFeatureConfigProvider = interfaceC83974a2;
        this.deviceTypeProvider = interfaceC83974a3;
    }

    public static LodgingListConfigProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        return new LodgingListConfigProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LodgingListConfigProvider newInstance(TnLEvaluator tnLEvaluator, ProductFlavourFeatureConfig productFlavourFeatureConfig, DeviceTypeProvider deviceTypeProvider) {
        return new LodgingListConfigProvider(tnLEvaluator, productFlavourFeatureConfig, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingListConfigProvider get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.deviceTypeProvider.get());
    }
}
