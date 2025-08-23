package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsIllustrationCardFactoryImpl_Factory implements InterfaceC86007c<TripsIllustrationCardFactoryImpl> {
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;

    public TripsIllustrationCardFactoryImpl_Factory(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        this.resourceFinderProvider = interfaceC83974a;
    }

    public static TripsIllustrationCardFactoryImpl_Factory create(InterfaceC83974a<ResourceFinder> interfaceC83974a) {
        return new TripsIllustrationCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsIllustrationCardFactoryImpl newInstance(ResourceFinder resourceFinder) {
        return new TripsIllustrationCardFactoryImpl(resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public TripsIllustrationCardFactoryImpl get() {
        return newInstance(this.resourceFinderProvider.get());
    }
}
