package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.merch.MerchItemFactory;
import com.expedia.bookings.androidcommon.merch.MerchItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesMerchItemFactoryFactory implements InterfaceC86007c<MerchItemFactory> {
    private final InterfaceC83974a<MerchItemFactoryImpl> implProvider;

    public AppModule_ProvidesMerchItemFactoryFactory(InterfaceC83974a<MerchItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesMerchItemFactoryFactory create(InterfaceC83974a<MerchItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesMerchItemFactoryFactory(interfaceC83974a);
    }

    public static MerchItemFactory providesMerchItemFactory(MerchItemFactoryImpl merchItemFactoryImpl) {
        return (MerchItemFactory) C86010f.m270122e(AppModule.INSTANCE.providesMerchItemFactory(merchItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MerchItemFactory get() {
        return providesMerchItemFactory(this.implProvider.get());
    }
}
