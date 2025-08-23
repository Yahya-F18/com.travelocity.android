package com.expedia.bookings.storefront.mojo.mojofactory;

import com.expedia.bookings.storefront.mojo.MojoCustomDeserializer;
import ij3.C34830s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SDUIMojoDataFactoryImpl_Factory implements InterfaceC86007c<SDUIMojoDataFactoryImpl> {
    private final InterfaceC83974a<MojoCustomDeserializer> mojoCustomDeserializerProvider;
    private final InterfaceC83974a<C34830s> objectMapperProvider;

    public SDUIMojoDataFactoryImpl_Factory(InterfaceC83974a<C34830s> interfaceC83974a, InterfaceC83974a<MojoCustomDeserializer> interfaceC83974a2) {
        this.objectMapperProvider = interfaceC83974a;
        this.mojoCustomDeserializerProvider = interfaceC83974a2;
    }

    public static SDUIMojoDataFactoryImpl_Factory create(InterfaceC83974a<C34830s> interfaceC83974a, InterfaceC83974a<MojoCustomDeserializer> interfaceC83974a2) {
        return new SDUIMojoDataFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUIMojoDataFactoryImpl newInstance(C34830s c34830s, MojoCustomDeserializer mojoCustomDeserializer) {
        return new SDUIMojoDataFactoryImpl(c34830s, mojoCustomDeserializer);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIMojoDataFactoryImpl get() {
        return newInstance(this.objectMapperProvider.get(), this.mojoCustomDeserializerProvider.get());
    }
}
