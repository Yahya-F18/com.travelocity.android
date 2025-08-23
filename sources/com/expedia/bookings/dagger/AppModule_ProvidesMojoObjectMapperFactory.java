package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.mojo.MojoCustomDeserializer;
import ij3.C34830s;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesMojoObjectMapperFactory implements InterfaceC86007c<C34830s> {
    private final InterfaceC83974a<MojoCustomDeserializer> mojoCustomDeserializerProvider;

    public AppModule_ProvidesMojoObjectMapperFactory(InterfaceC83974a<MojoCustomDeserializer> interfaceC83974a) {
        this.mojoCustomDeserializerProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesMojoObjectMapperFactory create(InterfaceC83974a<MojoCustomDeserializer> interfaceC83974a) {
        return new AppModule_ProvidesMojoObjectMapperFactory(interfaceC83974a);
    }

    public static C34830s providesMojoObjectMapper(MojoCustomDeserializer mojoCustomDeserializer) {
        return (C34830s) C86010f.m270122e(AppModule.INSTANCE.providesMojoObjectMapper(mojoCustomDeserializer));
    }

    @Override // xt3.InterfaceC83974a
    public C34830s get() {
        return providesMojoObjectMapper(this.mojoCustomDeserializerProvider.get());
    }
}
