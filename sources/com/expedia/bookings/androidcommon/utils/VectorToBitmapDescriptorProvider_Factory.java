package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class VectorToBitmapDescriptorProvider_Factory implements InterfaceC86007c<VectorToBitmapDescriptorProvider> {
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public VectorToBitmapDescriptorProvider_Factory(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static VectorToBitmapDescriptorProvider_Factory create(InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new VectorToBitmapDescriptorProvider_Factory(interfaceC83974a);
    }

    public static VectorToBitmapDescriptorProvider newInstance(IFetchResources iFetchResources) {
        return new VectorToBitmapDescriptorProvider(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public VectorToBitmapDescriptorProvider get() {
        return newInstance(this.resourcesSourceProvider.get());
    }
}
