package com.expedia.analytics.clickstream;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClickstreamAppContextProvider_Factory implements InterfaceC86007c<ClickstreamAppContextProvider> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;

    public ClickstreamAppContextProvider_Factory(InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5) {
        this.brandNameSourceProvider = interfaceC83974a;
        this.currencyCodeProvider = interfaceC83974a2;
        this.posSourceProvider = interfaceC83974a3;
        this.buildConfigProvider = interfaceC83974a4;
        this.duaidProvider = interfaceC83974a5;
    }

    public static ClickstreamAppContextProvider_Factory create(InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5) {
        return new ClickstreamAppContextProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ClickstreamAppContextProvider newInstance(BrandNameSource brandNameSource, CurrencyCodeProvider currencyCodeProvider, PointOfSaleSource pointOfSaleSource, BuildConfigProvider buildConfigProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new ClickstreamAppContextProvider(brandNameSource, currencyCodeProvider, pointOfSaleSource, buildConfigProvider, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamAppContextProvider get() {
        return newInstance(this.brandNameSourceProvider.get(), this.currencyCodeProvider.get(), this.posSourceProvider.get(), this.buildConfigProvider.get(), this.duaidProvider.get());
    }
}
