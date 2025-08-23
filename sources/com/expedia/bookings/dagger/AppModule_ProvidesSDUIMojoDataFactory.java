package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesSDUIMojoDataFactory implements InterfaceC86007c<SDUIMojoDataFactory> {
    private final InterfaceC83974a<SDUIMojoDataFactoryImpl> implProvider;

    public AppModule_ProvidesSDUIMojoDataFactory(InterfaceC83974a<SDUIMojoDataFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesSDUIMojoDataFactory create(InterfaceC83974a<SDUIMojoDataFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesSDUIMojoDataFactory(interfaceC83974a);
    }

    public static SDUIMojoDataFactory providesSDUIMojoData(SDUIMojoDataFactoryImpl sDUIMojoDataFactoryImpl) {
        return (SDUIMojoDataFactory) C86010f.m270122e(AppModule.INSTANCE.providesSDUIMojoData(sDUIMojoDataFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUIMojoDataFactory get() {
        return providesSDUIMojoData(this.implProvider.get());
    }
}
