package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.merch.MerchStorefrontHelper;
import com.expedia.bookings.storefront.merch.MerchStorefrontHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesMerchStorefrontHelperFactory implements InterfaceC86007c<MerchStorefrontHelper> {
    private final InterfaceC83974a<MerchStorefrontHelperImpl> implProvider;

    public AppModule_ProvidesMerchStorefrontHelperFactory(InterfaceC83974a<MerchStorefrontHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesMerchStorefrontHelperFactory create(InterfaceC83974a<MerchStorefrontHelperImpl> interfaceC83974a) {
        return new AppModule_ProvidesMerchStorefrontHelperFactory(interfaceC83974a);
    }

    public static MerchStorefrontHelper providesMerchStorefrontHelper(MerchStorefrontHelperImpl merchStorefrontHelperImpl) {
        return (MerchStorefrontHelper) C86010f.m270122e(AppModule.INSTANCE.providesMerchStorefrontHelper(merchStorefrontHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public MerchStorefrontHelper get() {
        return providesMerchStorefrontHelper(this.implProvider.get());
    }
}
