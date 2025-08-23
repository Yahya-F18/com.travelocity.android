package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTypographyLinkItemFactoryImpl_Factory implements InterfaceC86007c<TripsTypographyLinkItemFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripsTypographyLinkItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static TripsTypographyLinkItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new TripsTypographyLinkItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsTypographyLinkItemFactoryImpl newInstance(StringSource stringSource) {
        return new TripsTypographyLinkItemFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTypographyLinkItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
