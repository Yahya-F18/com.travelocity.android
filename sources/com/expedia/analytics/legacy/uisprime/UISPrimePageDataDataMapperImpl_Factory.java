package com.expedia.analytics.legacy.uisprime;

import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UISPrimePageDataDataMapperImpl_Factory implements InterfaceC86007c<UISPrimePageDataDataMapperImpl> {
    private final InterfaceC83974a<ParentViewProvider> parentViewProvider;

    public UISPrimePageDataDataMapperImpl_Factory(InterfaceC83974a<ParentViewProvider> interfaceC83974a) {
        this.parentViewProvider = interfaceC83974a;
    }

    public static UISPrimePageDataDataMapperImpl_Factory create(InterfaceC83974a<ParentViewProvider> interfaceC83974a) {
        return new UISPrimePageDataDataMapperImpl_Factory(interfaceC83974a);
    }

    public static UISPrimePageDataDataMapperImpl newInstance(ParentViewProvider parentViewProvider) {
        return new UISPrimePageDataDataMapperImpl(parentViewProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimePageDataDataMapperImpl get() {
        return newInstance(this.parentViewProvider.get());
    }
}
