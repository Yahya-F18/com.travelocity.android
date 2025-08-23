package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BrandNameProvider_Factory implements InterfaceC86007c<BrandNameProvider> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public BrandNameProvider_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static BrandNameProvider_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new BrandNameProvider_Factory(interfaceC83974a);
    }

    public static BrandNameProvider newInstance(StringSource stringSource) {
        return new BrandNameProvider(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public BrandNameProvider get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
