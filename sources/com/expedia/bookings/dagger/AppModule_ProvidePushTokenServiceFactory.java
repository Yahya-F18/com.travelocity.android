package com.expedia.bookings.dagger;

import com.expedia.bookings.deviceRegistry.FirebasePushTokenService;
import com.expedia.bookings.deviceRegistry.PushTokenService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePushTokenServiceFactory implements InterfaceC86007c<PushTokenService> {
    private final InterfaceC83974a<FirebasePushTokenService> firebasePushTokenServiceProvider;

    public AppModule_ProvidePushTokenServiceFactory(InterfaceC83974a<FirebasePushTokenService> interfaceC83974a) {
        this.firebasePushTokenServiceProvider = interfaceC83974a;
    }

    public static AppModule_ProvidePushTokenServiceFactory create(InterfaceC83974a<FirebasePushTokenService> interfaceC83974a) {
        return new AppModule_ProvidePushTokenServiceFactory(interfaceC83974a);
    }

    public static PushTokenService providePushTokenService(FirebasePushTokenService firebasePushTokenService) {
        return (PushTokenService) C86010f.m270122e(AppModule.INSTANCE.providePushTokenService(firebasePushTokenService));
    }

    @Override // xt3.InterfaceC83974a
    public PushTokenService get() {
        return providePushTokenService(this.firebasePushTokenServiceProvider.get());
    }
}
