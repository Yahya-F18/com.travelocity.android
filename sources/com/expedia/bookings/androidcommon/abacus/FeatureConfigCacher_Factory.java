package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FeatureConfigCacher_Factory implements InterfaceC86007c<FeatureConfigCacher> {
    private final InterfaceC83974a<PersistenceProvider> featureConfigPreferencesProvider;

    public FeatureConfigCacher_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.featureConfigPreferencesProvider = interfaceC83974a;
    }

    public static FeatureConfigCacher_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new FeatureConfigCacher_Factory(interfaceC83974a);
    }

    public static FeatureConfigCacher newInstance(PersistenceProvider persistenceProvider) {
        return new FeatureConfigCacher(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FeatureConfigCacher get() {
        return newInstance(this.featureConfigPreferencesProvider.get());
    }
}
