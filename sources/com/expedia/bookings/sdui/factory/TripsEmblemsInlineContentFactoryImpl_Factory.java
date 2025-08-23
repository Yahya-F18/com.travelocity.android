package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsEmblemsInlineContentFactoryImpl_Factory implements InterfaceC86007c<TripsEmblemsInlineContentFactoryImpl> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<TripsEmblemFactory> tripsEmblemFactoryProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public TripsEmblemsInlineContentFactoryImpl_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmblemFactory> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.tripsEmblemFactoryProvider = interfaceC83974a2;
        this.fetchResourcesProvider = interfaceC83974a3;
    }

    public static TripsEmblemsInlineContentFactoryImpl_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<TripsEmblemFactory> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        return new TripsEmblemsInlineContentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsEmblemsInlineContentFactoryImpl newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, TripsEmblemFactory tripsEmblemFactory, IFetchResources iFetchResources) {
        return new TripsEmblemsInlineContentFactoryImpl(eGCTypographyItemFactory, tripsEmblemFactory, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public TripsEmblemsInlineContentFactoryImpl get() {
        return newInstance(this.typographyFactoryProvider.get(), this.tripsEmblemFactoryProvider.get(), this.fetchResourcesProvider.get());
    }
}
