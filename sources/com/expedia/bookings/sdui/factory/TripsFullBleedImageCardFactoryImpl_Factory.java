package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsFullBleedImageCardFactoryImpl_Factory implements InterfaceC86007c<TripsFullBleedImageCardFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<DrawableResIdHolderFactory> iconFactoryProvider;
    private final InterfaceC83974a<ResourceFinder> resourceFinderProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsFullBleedImageCardFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ResourceFinder> interfaceC83974a4) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.iconFactoryProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.resourceFinderProvider = interfaceC83974a4;
    }

    public static TripsFullBleedImageCardFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<ResourceFinder> interfaceC83974a4) {
        return new TripsFullBleedImageCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsFullBleedImageCardFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, DrawableResIdHolderFactory drawableResIdHolderFactory, StringSource stringSource, ResourceFinder resourceFinder) {
        return new TripsFullBleedImageCardFactoryImpl(eGClickListenerFactory, drawableResIdHolderFactory, stringSource, resourceFinder);
    }

    @Override // xt3.InterfaceC83974a
    public TripsFullBleedImageCardFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.iconFactoryProvider.get(), this.stringSourceProvider.get(), this.resourceFinderProvider.get());
    }
}
