package com.expedia.hotels.infosite.performance;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PdpKeyComponents_Factory implements InterfaceC86007c<PdpKeyComponents> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PdpKeyComponents_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        this.productFlavourFeatureConfigProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.deviceTypeProvider = interfaceC83974a3;
    }

    public static PdpKeyComponents_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a3) {
        return new PdpKeyComponents_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PdpKeyComponents newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig, TnLEvaluator tnLEvaluator, DeviceTypeProvider deviceTypeProvider) {
        return new PdpKeyComponents(productFlavourFeatureConfig, tnLEvaluator, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PdpKeyComponents get() {
        return newInstance(this.productFlavourFeatureConfigProvider.get(), this.tnLEvaluatorProvider.get(), this.deviceTypeProvider.get());
    }
}
