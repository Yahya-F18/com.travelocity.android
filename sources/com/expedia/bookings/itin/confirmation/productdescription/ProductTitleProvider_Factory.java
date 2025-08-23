package com.expedia.bookings.itin.confirmation.productdescription;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProductTitleProvider_Factory implements InterfaceC86007c<ProductTitleProvider> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ProductTitleProvider_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static ProductTitleProvider_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new ProductTitleProvider_Factory(interfaceC83974a);
    }

    public static ProductTitleProvider newInstance(StringSource stringSource) {
        return new ProductTitleProvider(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleProvider get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
