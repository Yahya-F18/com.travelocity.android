package com.expedia.bookings.storefront.searchentry;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AppGlobalNavItemFactoryImpl_Factory implements InterfaceC86007c<AppGlobalNavItemFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringProvider;

    public AppGlobalNavItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringProvider = interfaceC83974a;
    }

    public static AppGlobalNavItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AppGlobalNavItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static AppGlobalNavItemFactoryImpl newInstance(StringSource stringSource) {
        return new AppGlobalNavItemFactoryImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppGlobalNavItemFactoryImpl get() {
        return newInstance(this.stringProvider.get());
    }
}
