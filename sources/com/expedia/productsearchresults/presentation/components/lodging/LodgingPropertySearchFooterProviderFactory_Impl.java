package com.expedia.productsearchresults.presentation.components.lodging;

import td2.LodgingPropertiesInputState;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes6.dex */
public final class LodgingPropertySearchFooterProviderFactory_Impl implements LodgingPropertySearchFooterProviderFactory {
    private final LodgingPropertySearchFooterProvider_Factory delegateFactory;

    public LodgingPropertySearchFooterProviderFactory_Impl(LodgingPropertySearchFooterProvider_Factory lodgingPropertySearchFooterProvider_Factory) {
        this.delegateFactory = lodgingPropertySearchFooterProvider_Factory;
    }

    public static InterfaceC86011g<LodgingPropertySearchFooterProviderFactory> createFactoryProvider(LodgingPropertySearchFooterProvider_Factory lodgingPropertySearchFooterProvider_Factory) {
        return C86008d.m270113a(new LodgingPropertySearchFooterProviderFactory_Impl(lodgingPropertySearchFooterProvider_Factory));
    }

    @Override // com.expedia.productsearchresults.presentation.components.lodging.LodgingPropertySearchFooterProviderFactory
    public LodgingPropertySearchFooterProvider create(LodgingPropertiesInputState lodgingPropertiesInputState) {
        return this.delegateFactory.get(lodgingPropertiesInputState);
    }

    public static InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> create(LodgingPropertySearchFooterProvider_Factory lodgingPropertySearchFooterProvider_Factory) {
        return C86008d.m270113a(new LodgingPropertySearchFooterProviderFactory_Impl(lodgingPropertySearchFooterProvider_Factory));
    }
}
