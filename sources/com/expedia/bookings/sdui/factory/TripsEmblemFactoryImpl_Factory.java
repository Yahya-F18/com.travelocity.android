package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEmblemFactoryImpl_Factory implements InterfaceC86007c<TripsEmblemFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public TripsEmblemFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.resourceFinderProvider = interfaceC83974a;
    }

    public static TripsEmblemFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new TripsEmblemFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsEmblemFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new TripsEmblemFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEmblemFactoryImpl get() {
        return newInstance(this.resourceFinderProvider.get());
    }
}
