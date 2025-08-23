package com.expedia.offline.dagger;

import com.expedia.offline.template.OfflineTripsTemplateManager;
import com.expedia.offline.template.OfflineTripsTemplateManagerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsOfflineModule_ProvideOfflineTripsTemplateManagerFactory implements InterfaceC86007c<OfflineTripsTemplateManager> {
    private final InterfaceC83974a<OfflineTripsTemplateManagerImpl> implProvider;
    private final TripsOfflineModule module;

    public TripsOfflineModule_ProvideOfflineTripsTemplateManagerFactory(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<OfflineTripsTemplateManagerImpl> interfaceC83974a) {
        this.module = tripsOfflineModule;
        this.implProvider = interfaceC83974a;
    }

    public static TripsOfflineModule_ProvideOfflineTripsTemplateManagerFactory create(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<OfflineTripsTemplateManagerImpl> interfaceC83974a) {
        return new TripsOfflineModule_ProvideOfflineTripsTemplateManagerFactory(tripsOfflineModule, interfaceC83974a);
    }

    public static OfflineTripsTemplateManager provideOfflineTripsTemplateManager(TripsOfflineModule tripsOfflineModule, OfflineTripsTemplateManagerImpl offlineTripsTemplateManagerImpl) {
        return (OfflineTripsTemplateManager) C86010f.m270122e(tripsOfflineModule.provideOfflineTripsTemplateManager(offlineTripsTemplateManagerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public OfflineTripsTemplateManager get() {
        return provideOfflineTripsTemplateManager(this.module, this.implProvider.get());
    }
}
