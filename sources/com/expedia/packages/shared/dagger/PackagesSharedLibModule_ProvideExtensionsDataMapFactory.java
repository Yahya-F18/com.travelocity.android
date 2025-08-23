package com.expedia.packages.shared.dagger;

import com.expedia.analytics.tracking.uisPrime.Component;
import java.util.Map;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideExtensionsDataMapFactory implements InterfaceC86007c<Map<Component, Map<String, Object>>> {
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideExtensionsDataMapFactory(PackagesSharedLibModule packagesSharedLibModule) {
        this.module = packagesSharedLibModule;
    }

    public static PackagesSharedLibModule_ProvideExtensionsDataMapFactory create(PackagesSharedLibModule packagesSharedLibModule) {
        return new PackagesSharedLibModule_ProvideExtensionsDataMapFactory(packagesSharedLibModule);
    }

    public static Map<Component, Map<String, Object>> provideExtensionsDataMap(PackagesSharedLibModule packagesSharedLibModule) {
        return (Map) C86010f.m270122e(packagesSharedLibModule.provideExtensionsDataMap());
    }

    @Override // xt3.InterfaceC83974a
    public Map<Component, Map<String, Object>> get() {
        return provideExtensionsDataMap(this.module);
    }
}
