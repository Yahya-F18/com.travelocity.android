package com.expedia.bookings.launch;

import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchUISPrimePageDataProviderImpl_Factory implements InterfaceC86007c<LaunchUISPrimePageDataProviderImpl> {
    private final InterfaceC83974a<UUIDProvider> uuidProvider;

    public LaunchUISPrimePageDataProviderImpl_Factory(InterfaceC83974a<UUIDProvider> interfaceC83974a) {
        this.uuidProvider = interfaceC83974a;
    }

    public static LaunchUISPrimePageDataProviderImpl_Factory create(InterfaceC83974a<UUIDProvider> interfaceC83974a) {
        return new LaunchUISPrimePageDataProviderImpl_Factory(interfaceC83974a);
    }

    public static LaunchUISPrimePageDataProviderImpl newInstance(UUIDProvider uUIDProvider) {
        return new LaunchUISPrimePageDataProviderImpl(uUIDProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchUISPrimePageDataProviderImpl get() {
        return newInstance(this.uuidProvider.get());
    }
}
