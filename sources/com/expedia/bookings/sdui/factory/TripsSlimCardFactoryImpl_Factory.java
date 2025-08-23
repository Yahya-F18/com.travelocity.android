package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsSlimCardFactoryImpl_Factory implements InterfaceC86007c<TripsSlimCardFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<GraphicDrawableResIdHolderFactory> graphicFactoryProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsSlimCardFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<GraphicDrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<ResourceFinder> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.graphicFactoryProvider = interfaceC83974a2;
        this.resourceFinderProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
    }

    public static TripsSlimCardFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<GraphicDrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<ResourceFinder> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4) {
        return new TripsSlimCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsSlimCardFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, GraphicDrawableResIdHolderFactory graphicDrawableResIdHolderFactory, ResourceFinder resourceFinder, StringSource stringSource) {
        return new TripsSlimCardFactoryImpl(eGClickListenerFactory, graphicDrawableResIdHolderFactory, resourceFinder, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsSlimCardFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.graphicFactoryProvider.get(), this.resourceFinderProvider.get(), this.stringSourceProvider.get());
    }
}
