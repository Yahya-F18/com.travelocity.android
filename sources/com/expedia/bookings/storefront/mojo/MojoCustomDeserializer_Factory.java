package com.expedia.bookings.storefront.mojo;

import ij3.C34830s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MojoCustomDeserializer_Factory implements InterfaceC86007c<MojoCustomDeserializer> {
    private final InterfaceC83974a<C34830s> objectMapperProvider;

    public MojoCustomDeserializer_Factory(InterfaceC83974a<C34830s> interfaceC83974a) {
        this.objectMapperProvider = interfaceC83974a;
    }

    public static MojoCustomDeserializer_Factory create(InterfaceC83974a<C34830s> interfaceC83974a) {
        return new MojoCustomDeserializer_Factory(interfaceC83974a);
    }

    public static MojoCustomDeserializer newInstance(C34830s c34830s) {
        return new MojoCustomDeserializer(c34830s);
    }

    @Override // xt3.InterfaceC83974a
    public MojoCustomDeserializer get() {
        return newInstance(this.objectMapperProvider.get());
    }
}
