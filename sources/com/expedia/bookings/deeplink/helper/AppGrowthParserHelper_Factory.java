package com.expedia.bookings.deeplink.helper;

import com.expedia.bookings.p076di.RAFProviderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppGrowthParserHelper_Factory implements InterfaceC86007c<AppGrowthParserHelper> {
    private final InterfaceC83974a<RAFProviderSource> rafProvider;

    public AppGrowthParserHelper_Factory(InterfaceC83974a<RAFProviderSource> interfaceC83974a) {
        this.rafProvider = interfaceC83974a;
    }

    public static AppGrowthParserHelper_Factory create(InterfaceC83974a<RAFProviderSource> interfaceC83974a) {
        return new AppGrowthParserHelper_Factory(interfaceC83974a);
    }

    public static AppGrowthParserHelper newInstance(RAFProviderSource rAFProviderSource) {
        return new AppGrowthParserHelper(rAFProviderSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppGrowthParserHelper get() {
        return newInstance(this.rafProvider.get());
    }
}
