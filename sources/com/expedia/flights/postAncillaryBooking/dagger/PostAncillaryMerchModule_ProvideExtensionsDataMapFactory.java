package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PostAncillaryMerchModule_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {
    private final PostAncillaryMerchModule module;

    public PostAncillaryMerchModule_ProvideExtensionsDataMapFactory(PostAncillaryMerchModule postAncillaryMerchModule) {
        this.module = postAncillaryMerchModule;
    }

    public static PostAncillaryMerchModule_ProvideExtensionsDataMapFactory create(PostAncillaryMerchModule postAncillaryMerchModule) {
        return new PostAncillaryMerchModule_ProvideExtensionsDataMapFactory(postAncillaryMerchModule);
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap(PostAncillaryMerchModule postAncillaryMerchModule) {
        return (Map) C86010f.m270122e(postAncillaryMerchModule.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap(this.module);
    }
}
