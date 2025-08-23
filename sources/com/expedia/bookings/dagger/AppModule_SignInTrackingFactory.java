package com.expedia.bookings.dagger;

import com.expedia.account.tracking.SignInTracking;
import com.expedia.bookings.tracking.SignInTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_SignInTrackingFactory implements InterfaceC86007c<SignInTracking> {
    private final InterfaceC83974a<SignInTrackingImpl> implProvider;

    public AppModule_SignInTrackingFactory(InterfaceC83974a<SignInTrackingImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_SignInTrackingFactory create(InterfaceC83974a<SignInTrackingImpl> interfaceC83974a) {
        return new AppModule_SignInTrackingFactory(interfaceC83974a);
    }

    public static SignInTracking signInTracking(SignInTrackingImpl signInTrackingImpl) {
        return (SignInTracking) C86010f.m270122e(AppModule.INSTANCE.signInTracking(signInTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SignInTracking get() {
        return signInTracking(this.implProvider.get());
    }
}
