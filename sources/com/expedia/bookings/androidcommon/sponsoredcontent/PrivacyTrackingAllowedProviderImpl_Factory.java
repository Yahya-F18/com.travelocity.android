package com.expedia.bookings.androidcommon.sponsoredcontent;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PrivacyTrackingAllowedProviderImpl_Factory implements InterfaceC86007c<PrivacyTrackingAllowedProviderImpl> {
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public PrivacyTrackingAllowedProviderImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        this.persistenceProvider = interfaceC83974a;
    }

    public static PrivacyTrackingAllowedProviderImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a) {
        return new PrivacyTrackingAllowedProviderImpl_Factory(interfaceC83974a);
    }

    public static PrivacyTrackingAllowedProviderImpl newInstance(PersistenceProvider persistenceProvider) {
        return new PrivacyTrackingAllowedProviderImpl(persistenceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PrivacyTrackingAllowedProviderImpl get() {
        return newInstance(this.persistenceProvider.get());
    }
}
