package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RequiredTextHelper_Factory implements InterfaceC86007c<RequiredTextHelper> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;

    public RequiredTextHelper_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.fetchResourcesProvider = interfaceC83974a;
    }

    public static RequiredTextHelper_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new RequiredTextHelper_Factory(interfaceC83974a);
    }

    public static RequiredTextHelper newInstance(IFetchResources iFetchResources) {
        return new RequiredTextHelper(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public RequiredTextHelper get() {
        return newInstance(this.fetchResourcesProvider.get());
    }
}
