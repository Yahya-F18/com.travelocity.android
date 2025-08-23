package com.expedia.flights.shared.tracking;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ResultsExtensionProviderImpl_Factory implements InterfaceC86007c<ResultsExtensionProviderImpl> {
    private final InterfaceC83974a<ExtensionUtil> extensionUtilProvider;
    private final InterfaceC83974a<Map<Component, Map<String, Object>>> extensionsDataProvider;

    public ResultsExtensionProviderImpl_Factory(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        this.extensionsDataProvider = interfaceC83974a;
        this.extensionUtilProvider = interfaceC83974a2;
    }

    public static ResultsExtensionProviderImpl_Factory create(InterfaceC83974a<Map<Component, Map<String, Object>>> interfaceC83974a, InterfaceC83974a<ExtensionUtil> interfaceC83974a2) {
        return new ResultsExtensionProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ResultsExtensionProviderImpl newInstance(Map<Component, Map<String, Object>> map, ExtensionUtil extensionUtil) {
        return new ResultsExtensionProviderImpl(map, extensionUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ResultsExtensionProviderImpl get() {
        return newInstance(this.extensionsDataProvider.get(), this.extensionUtilProvider.get());
    }
}
