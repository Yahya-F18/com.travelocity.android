package com.expedia.bookings.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsContentFactoryImpl_Factory implements InterfaceC86007c<TripsContentFactoryImpl> {
    private final InterfaceC83974a<TripsContentColumnsFactory> columnsFactoryProvider;
    private final InterfaceC83974a<TripsContentListFactory> contentListFactoryProvider;
    private final InterfaceC83974a<TripsEmblemsInlineContentFactory> emblemsFactoryProvider;
    private final InterfaceC83974a<TripsEmbeddedContentListFactory> tripsEmbeddedContentListFactoryProvider;

    public TripsContentFactoryImpl_Factory(InterfaceC83974a<TripsContentListFactory> interfaceC83974a, InterfaceC83974a<TripsContentColumnsFactory> interfaceC83974a2, InterfaceC83974a<TripsEmblemsInlineContentFactory> interfaceC83974a3, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a4) {
        this.contentListFactoryProvider = interfaceC83974a;
        this.columnsFactoryProvider = interfaceC83974a2;
        this.emblemsFactoryProvider = interfaceC83974a3;
        this.tripsEmbeddedContentListFactoryProvider = interfaceC83974a4;
    }

    public static TripsContentFactoryImpl_Factory create(InterfaceC83974a<TripsContentListFactory> interfaceC83974a, InterfaceC83974a<TripsContentColumnsFactory> interfaceC83974a2, InterfaceC83974a<TripsEmblemsInlineContentFactory> interfaceC83974a3, InterfaceC83974a<TripsEmbeddedContentListFactory> interfaceC83974a4) {
        return new TripsContentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsContentFactoryImpl newInstance(TripsContentListFactory tripsContentListFactory, TripsContentColumnsFactory tripsContentColumnsFactory, TripsEmblemsInlineContentFactory tripsEmblemsInlineContentFactory, TripsEmbeddedContentListFactory tripsEmbeddedContentListFactory) {
        return new TripsContentFactoryImpl(tripsContentListFactory, tripsContentColumnsFactory, tripsEmblemsInlineContentFactory, tripsEmbeddedContentListFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsContentFactoryImpl get() {
        return newInstance(this.contentListFactoryProvider.get(), this.columnsFactoryProvider.get(), this.emblemsFactoryProvider.get(), this.tripsEmbeddedContentListFactoryProvider.get());
    }
}
