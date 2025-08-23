package com.expedia.bookings.dagger;

import com.expedia.bookings.http.DeviceUserAgentIdInterceptor;
import okhttp3.Interceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvideDuaIdFactory implements InterfaceC86007c<Interceptor> {
    private final InterfaceC83974a<DeviceUserAgentIdInterceptor> duaidProvider;

    public InterceptorModule_ProvideDuaIdFactory(InterfaceC83974a<DeviceUserAgentIdInterceptor> interfaceC83974a) {
        this.duaidProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvideDuaIdFactory create(InterfaceC83974a<DeviceUserAgentIdInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvideDuaIdFactory(interfaceC83974a);
    }

    public static Interceptor provideDuaId(DeviceUserAgentIdInterceptor deviceUserAgentIdInterceptor) {
        return (Interceptor) C86010f.m270122e(InterceptorModule.INSTANCE.provideDuaId(deviceUserAgentIdInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public Interceptor get() {
        return provideDuaId(this.duaidProvider.get());
    }
}
