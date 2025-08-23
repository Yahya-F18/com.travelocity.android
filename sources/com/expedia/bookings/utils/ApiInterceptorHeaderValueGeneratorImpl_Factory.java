package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ApiInterceptorHeaderValueGeneratorImpl_Factory implements InterfaceC86007c<ApiInterceptorHeaderValueGeneratorImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<UserAgentStringProvider> userAgentStringProvider;

    public ApiInterceptorHeaderValueGeneratorImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<LocationProvider> interfaceC83974a2, InterfaceC83974a<UserAgentStringProvider> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.locationProvider = interfaceC83974a2;
        this.userAgentStringProvider = interfaceC83974a3;
    }

    public static ApiInterceptorHeaderValueGeneratorImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<LocationProvider> interfaceC83974a2, InterfaceC83974a<UserAgentStringProvider> interfaceC83974a3) {
        return new ApiInterceptorHeaderValueGeneratorImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ApiInterceptorHeaderValueGeneratorImpl newInstance(Context context, LocationProvider locationProvider, UserAgentStringProvider userAgentStringProvider) {
        return new ApiInterceptorHeaderValueGeneratorImpl(context, locationProvider, userAgentStringProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ApiInterceptorHeaderValueGeneratorImpl get() {
        return newInstance(this.contextProvider.get(), this.locationProvider.get(), this.userAgentStringProvider.get());
    }
}
