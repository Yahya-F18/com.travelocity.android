package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.mojo.MojoCustomDeserializer;
import ij3.C34830s;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesMojoCustomDeserializerFactory implements InterfaceC86007c<MojoCustomDeserializer> {
    private final InterfaceC83974a<C34830s> objectMapperProvider;

    public AppModule_ProvidesMojoCustomDeserializerFactory(InterfaceC83974a<C34830s> interfaceC83974a) {
        this.objectMapperProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesMojoCustomDeserializerFactory create(InterfaceC83974a<C34830s> interfaceC83974a) {
        return new AppModule_ProvidesMojoCustomDeserializerFactory(interfaceC83974a);
    }

    public static MojoCustomDeserializer providesMojoCustomDeserializer(C34830s c34830s) {
        return (MojoCustomDeserializer) C86010f.m270122e(AppModule.INSTANCE.providesMojoCustomDeserializer(c34830s));
    }

    @Override // xt3.InterfaceC83974a
    public MojoCustomDeserializer get() {
        return providesMojoCustomDeserializer(this.objectMapperProvider.get());
    }
}
