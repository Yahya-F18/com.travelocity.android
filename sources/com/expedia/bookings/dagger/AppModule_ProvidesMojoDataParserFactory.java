package com.expedia.bookings.dagger;

import com.expedia.bookings.storefront.mojo.MojoQueryDataParser;
import com.expedia.bookings.storefront.mojo.MojoQueryDataParserImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesMojoDataParserFactory implements InterfaceC86007c<MojoQueryDataParser> {
    private final InterfaceC83974a<MojoQueryDataParserImpl> implProvider;

    public AppModule_ProvidesMojoDataParserFactory(InterfaceC83974a<MojoQueryDataParserImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesMojoDataParserFactory create(InterfaceC83974a<MojoQueryDataParserImpl> interfaceC83974a) {
        return new AppModule_ProvidesMojoDataParserFactory(interfaceC83974a);
    }

    public static MojoQueryDataParser providesMojoDataParser(MojoQueryDataParserImpl mojoQueryDataParserImpl) {
        return (MojoQueryDataParser) C86010f.m270122e(AppModule.INSTANCE.providesMojoDataParser(mojoQueryDataParserImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MojoQueryDataParser get() {
        return providesMojoDataParser(this.implProvider.get());
    }
}
