package com.expedia.productsearchresults.presentation.components.lodging;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingListBaseDataProvider_Factory implements InterfaceC86007c<LodgingListBaseDataProvider> {
    private final InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> footerProviderFactoryProvider;

    public LodgingListBaseDataProvider_Factory(InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> interfaceC83974a) {
        this.footerProviderFactoryProvider = interfaceC83974a;
    }

    public static LodgingListBaseDataProvider_Factory create(InterfaceC83974a<LodgingPropertySearchFooterProviderFactory> interfaceC83974a) {
        return new LodgingListBaseDataProvider_Factory(interfaceC83974a);
    }

    public static LodgingListBaseDataProvider newInstance(LodgingPropertySearchFooterProviderFactory lodgingPropertySearchFooterProviderFactory) {
        return new LodgingListBaseDataProvider(lodgingPropertySearchFooterProviderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingListBaseDataProvider get() {
        return newInstance(this.footerProviderFactoryProvider.get());
    }
}
