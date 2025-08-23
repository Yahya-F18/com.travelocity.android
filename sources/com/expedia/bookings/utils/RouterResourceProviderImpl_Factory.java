package com.expedia.bookings.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RouterResourceProviderImpl_Factory implements InterfaceC86007c<RouterResourceProviderImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;

    public RouterResourceProviderImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        this.brandNameProvider = interfaceC83974a;
    }

    public static RouterResourceProviderImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a) {
        return new RouterResourceProviderImpl_Factory(interfaceC83974a);
    }

    public static RouterResourceProviderImpl newInstance(BrandNameProvider brandNameProvider) {
        return new RouterResourceProviderImpl(brandNameProvider);
    }

    @Override // xt3.InterfaceC83974a
    public RouterResourceProviderImpl get() {
        return newInstance(this.brandNameProvider.get());
    }
}
