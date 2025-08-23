package com.expedia.bookings.utils.currency;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CurrencyCodeProvider_Factory implements InterfaceC86007c<CurrencyCodeProvider> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;

    public CurrencyCodeProvider_Factory(InterfaceC83974a<BrandNameSource> interfaceC83974a) {
        this.brandNameSourceProvider = interfaceC83974a;
    }

    public static CurrencyCodeProvider_Factory create(InterfaceC83974a<BrandNameSource> interfaceC83974a) {
        return new CurrencyCodeProvider_Factory(interfaceC83974a);
    }

    public static CurrencyCodeProvider newInstance(BrandNameSource brandNameSource) {
        return new CurrencyCodeProvider(brandNameSource);
    }

    @Override // xt3.InterfaceC83974a
    public CurrencyCodeProvider get() {
        return newInstance(this.brandNameSourceProvider.get());
    }
}
