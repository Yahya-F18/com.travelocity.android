package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.packages.udp.PackageXPageIDInterceptor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InterceptorModule_ProvidePackageXPageIDInterceptorFactory implements InterfaceC86007c<InterfaceC6282a> {
    private final InterfaceC83974a<PackageXPageIDInterceptor> implProvider;

    public InterceptorModule_ProvidePackageXPageIDInterceptorFactory(InterfaceC83974a<PackageXPageIDInterceptor> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterceptorModule_ProvidePackageXPageIDInterceptorFactory create(InterfaceC83974a<PackageXPageIDInterceptor> interfaceC83974a) {
        return new InterceptorModule_ProvidePackageXPageIDInterceptorFactory(interfaceC83974a);
    }

    public static InterfaceC6282a providePackageXPageIDInterceptor(PackageXPageIDInterceptor packageXPageIDInterceptor) {
        return (InterfaceC6282a) C86010f.m270122e(InterceptorModule.INSTANCE.providePackageXPageIDInterceptor(packageXPageIDInterceptor));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC6282a get() {
        return providePackageXPageIDInterceptor(this.implProvider.get());
    }
}
