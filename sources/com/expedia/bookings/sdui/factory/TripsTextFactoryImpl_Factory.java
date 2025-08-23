package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTextFactoryImpl_Factory implements InterfaceC86007c<TripsTextFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public TripsTextFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.resourceFinderProvider = interfaceC83974a;
    }

    public static TripsTextFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new TripsTextFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsTextFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new TripsTextFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTextFactoryImpl get() {
        return newInstance(this.resourceFinderProvider.get());
    }
}
