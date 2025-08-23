package com.expedia.bookings.activity;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RemoteLoggerInitializer_Factory implements InterfaceC86007c<RemoteLoggerInitializer> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public RemoteLoggerInitializer_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4) {
        this.endpointProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.contextProvider = interfaceC83974a4;
    }

    public static RemoteLoggerInitializer_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4) {
        return new RemoteLoggerInitializer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static RemoteLoggerInitializer newInstance(EndpointProviderInterface endpointProviderInterface, DeviceUserAgentIdProvider deviceUserAgentIdProvider, PointOfSaleSource pointOfSaleSource, Context context) {
        return new RemoteLoggerInitializer(endpointProviderInterface, deviceUserAgentIdProvider, pointOfSaleSource, context);
    }

    @Override // xt3.InterfaceC83974a
    public RemoteLoggerInitializer get() {
        return newInstance(this.endpointProvider.get(), this.duaidProvider.get(), this.pointOfSaleSourceProvider.get(), this.contextProvider.get());
    }
}
