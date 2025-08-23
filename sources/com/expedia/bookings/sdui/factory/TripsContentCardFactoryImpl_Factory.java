package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContentCardFactoryImpl_Factory implements InterfaceC86007c<TripsContentCardFactoryImpl> {
    private final InterfaceC83974a<TripsContentFactory> contentFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsContentCardFactoryImpl_Factory(InterfaceC83974a<TripsContentFactory> interfaceC83974a, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a2) {
        this.contentFactoryProvider = interfaceC83974a;
        this.typographyFactoryProvider = interfaceC83974a2;
    }

    public static TripsContentCardFactoryImpl_Factory create(InterfaceC83974a<TripsContentFactory> interfaceC83974a, InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a2) {
        return new TripsContentCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsContentCardFactoryImpl newInstance(TripsContentFactory tripsContentFactory, EGCTypographyItemFactory eGCTypographyItemFactory) {
        return new TripsContentCardFactoryImpl(tripsContentFactory, eGCTypographyItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsContentCardFactoryImpl get() {
        return newInstance(this.contentFactoryProvider.get(), this.typographyFactoryProvider.get());
    }
}
