package com.expedia.bookings.universallogin;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import t03.InterfaceC71300b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniversalLoginConfigurationProvider_Factory implements InterfaceC86007c<UniversalLoginConfigurationProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<InterfaceC71300b> exposureInputsProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public UniversalLoginConfigurationProvider_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a3, InterfaceC83974a<InterfaceC71300b> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.currencyCodeProvider = interfaceC83974a3;
        this.exposureInputsProvider = interfaceC83974a4;
        this.contextProvider = interfaceC83974a5;
        this.endpointProvider = interfaceC83974a6;
    }

    public static UniversalLoginConfigurationProvider_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a3, InterfaceC83974a<InterfaceC71300b> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6) {
        return new UniversalLoginConfigurationProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static UniversalLoginConfigurationProvider newInstance(PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, CurrencyCodeProvider currencyCodeProvider, InterfaceC71300b interfaceC71300b, Context context, EndpointProviderInterface endpointProviderInterface) {
        return new UniversalLoginConfigurationProvider(pointOfSaleSource, deviceUserAgentIdProvider, currencyCodeProvider, interfaceC71300b, context, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginConfigurationProvider get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.deviceUserAgentIdProvider.get(), this.currencyCodeProvider.get(), this.exposureInputsProvider.get(), this.contextProvider.get(), this.endpointProvider.get());
    }
}
