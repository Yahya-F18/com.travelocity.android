package com.expedia.bookings.dagger;

import com.expedia.bookings.tracking.AuthenticationTracking;
import com.expedia.bookings.tracking.AuthenticationTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAuthenticationTrackingFactory implements InterfaceC86007c<AuthenticationTracking> {
    private final InterfaceC83974a<AuthenticationTrackingImpl> implProvider;

    public AppModule_ProvideAuthenticationTrackingFactory(InterfaceC83974a<AuthenticationTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAuthenticationTrackingFactory create(InterfaceC83974a<AuthenticationTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideAuthenticationTrackingFactory(interfaceC83974a);
    }

    public static AuthenticationTracking provideAuthenticationTracking(AuthenticationTrackingImpl authenticationTrackingImpl) {
        return (AuthenticationTracking) C86010f.m270122e(AppModule.INSTANCE.provideAuthenticationTracking(authenticationTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AuthenticationTracking get() {
        return provideAuthenticationTracking(this.implProvider.get());
    }
}
