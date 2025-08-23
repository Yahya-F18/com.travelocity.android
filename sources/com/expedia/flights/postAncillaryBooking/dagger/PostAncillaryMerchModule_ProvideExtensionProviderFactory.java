package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.flights.shared.tracking.PostPurchaseExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostAncillaryMerchModule_ProvideExtensionProviderFactory implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PostPurchaseExtensionProviderImpl> implProvider;
    private final PostAncillaryMerchModule module;

    public PostAncillaryMerchModule_ProvideExtensionProviderFactory(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<PostPurchaseExtensionProviderImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.implProvider = interfaceC83974a;
    }

    public static PostAncillaryMerchModule_ProvideExtensionProviderFactory create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<PostPurchaseExtensionProviderImpl> interfaceC83974a) {
        return new PostAncillaryMerchModule_ProvideExtensionProviderFactory(postAncillaryMerchModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PostAncillaryMerchModule postAncillaryMerchModule, PostPurchaseExtensionProviderImpl postPurchaseExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(postAncillaryMerchModule.provideExtensionProvider(postPurchaseExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
