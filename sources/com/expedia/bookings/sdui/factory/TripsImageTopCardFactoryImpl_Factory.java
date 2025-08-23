package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsImageTopCardFactoryImpl_Factory implements InterfaceC86007c<TripsImageTopCardFactoryImpl> {
    private final InterfaceC83974a<EGClickListenerFactory> clickListenerFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsImageTopCardFactoryImpl_Factory(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.clickListenerFactoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static TripsImageTopCardFactoryImpl_Factory create(InterfaceC83974a<EGClickListenerFactory> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new TripsImageTopCardFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsImageTopCardFactoryImpl newInstance(EGClickListenerFactory eGClickListenerFactory, StringSource stringSource) {
        return new TripsImageTopCardFactoryImpl(eGClickListenerFactory, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsImageTopCardFactoryImpl get() {
        return newInstance(this.clickListenerFactoryProvider.get(), this.stringSourceProvider.get());
    }
}
