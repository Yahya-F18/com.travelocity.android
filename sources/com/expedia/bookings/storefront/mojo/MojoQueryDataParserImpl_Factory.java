package com.expedia.bookings.storefront.mojo;

import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MojoQueryDataParserImpl_Factory implements InterfaceC86007c<MojoQueryDataParserImpl> {
    private final InterfaceC83974a<SDUIMojoDataFactory> mojoFactoryProvider;

    public MojoQueryDataParserImpl_Factory(InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a) {
        this.mojoFactoryProvider = interfaceC83974a;
    }

    public static MojoQueryDataParserImpl_Factory create(InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a) {
        return new MojoQueryDataParserImpl_Factory(interfaceC83974a);
    }

    public static MojoQueryDataParserImpl newInstance(SDUIMojoDataFactory sDUIMojoDataFactory) {
        return new MojoQueryDataParserImpl(sDUIMojoDataFactory);
    }

    @Override // xt3.InterfaceC83974a
    public MojoQueryDataParserImpl get() {
        return newInstance(this.mojoFactoryProvider.get());
    }
}
