package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingMapSearchResults_Factory implements InterfaceC86007c<LodgingMapSearchResults> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<EGMapMemoryLogger> egMapMemoryLoggerProvider;
    private final InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> footerProviderFactoryProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LodgingMapSearchResults_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a4, InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.egMapMemoryLoggerProvider = interfaceC83974a2;
        this.productFlavourFeatureConfigProvider = interfaceC83974a3;
        this.deviceTypeProvider = interfaceC83974a4;
        this.footerProviderFactoryProvider = interfaceC83974a5;
    }

    public static LodgingMapSearchResults_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<EGMapMemoryLogger> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a4, InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> interfaceC83974a5) {
        return new LodgingMapSearchResults_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static LodgingMapSearchResults newInstance(TnLEvaluator tnLEvaluator, EGMapMemoryLogger eGMapMemoryLogger, ProductFlavourFeatureConfig productFlavourFeatureConfig, DeviceTypeProvider deviceTypeProvider, LodgingPropertySearchFooterProviderFactory lodgingPropertySearchFooterProviderFactory) {
        return new LodgingMapSearchResults(tnLEvaluator, eGMapMemoryLogger, productFlavourFeatureConfig, deviceTypeProvider, lodgingPropertySearchFooterProviderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingMapSearchResults get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.egMapMemoryLoggerProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.deviceTypeProvider.get(), this.footerProviderFactoryProvider.get());
    }
}
