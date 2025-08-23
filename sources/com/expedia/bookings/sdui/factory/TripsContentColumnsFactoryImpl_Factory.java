package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContentColumnsFactoryImpl_Factory implements InterfaceC86007c<TripsContentColumnsFactoryImpl> {
    private final InterfaceC83974a<TripsContentListFactory> contentListFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsContentColumnsFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsContentListFactory> interfaceC83974a2) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.contentListFactoryProvider = interfaceC83974a2;
    }

    public static TripsContentColumnsFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsContentListFactory> interfaceC83974a2) {
        return new TripsContentColumnsFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsContentColumnsFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsContentListFactory tripsContentListFactory) {
        return new TripsContentColumnsFactoryImpl(eGCTypographyItemFactory, tripsContentListFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsContentColumnsFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.contentListFactoryProvider.get());
    }
}
