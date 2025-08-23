package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEmbeddedContentCardFactoryImpl_Factory implements InterfaceC86007c<TripsEmbeddedContentCardFactoryImpl> {
    private final InterfaceC83974a<TripsEmbeddedContentListFactory> tripsEmbeddedContentListFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsEmbeddedContentCardFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a2) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.tripsEmbeddedContentListFactoryProvider = interfaceC83974a2;
    }

    public static TripsEmbeddedContentCardFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a2) {
        return new TripsEmbeddedContentCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsEmbeddedContentCardFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory) {
        return new TripsEmbeddedContentCardFactoryImpl(eGCTypographyItemFactory, tripsEmbeddedContentListFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEmbeddedContentCardFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.tripsEmbeddedContentListFactoryProvider.get());
    }
}
