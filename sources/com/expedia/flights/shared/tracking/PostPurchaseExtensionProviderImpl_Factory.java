package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostPurchaseExtensionProviderImpl_Factory implements InterfaceC86007c<PostPurchaseExtensionProviderImpl> {
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionDataProvider;
    private final InterfaceC83974a<ExtensionUtil> extensionUtilProvider;

    public PostPurchaseExtensionProviderImpl_Factory(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        this.extensionDataProvider = interfaceC83974a;
        this.extensionUtilProvider = interfaceC83974a2;
    }

    public static PostPurchaseExtensionProviderImpl_Factory create(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        return new PostPurchaseExtensionProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PostPurchaseExtensionProviderImpl newInstance(Map<Component, Map<String, Object>> map, ExtensionUtil extensionUtil) {
        return new PostPurchaseExtensionProviderImpl(map, extensionUtil);
    }

    @Override // xt3.InterfaceC83974a
    public PostPurchaseExtensionProviderImpl get() {
        return newInstance(this.extensionDataProvider.get(), this.extensionUtilProvider.get());
    }
}
