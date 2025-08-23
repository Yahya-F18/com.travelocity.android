package com.expedia.account.handler;

import com.expedia.account.tracking.SignInTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SignInTrackingHandler_Factory implements InterfaceC86007c<SignInTrackingHandler> {
    private final InterfaceC83974a<SignInTracking> signInTrackingProvider;

    public SignInTrackingHandler_Factory(InterfaceC83974a<SignInTracking> interfaceC83974a) {
        this.signInTrackingProvider = interfaceC83974a;
    }

    public static SignInTrackingHandler_Factory create(InterfaceC83974a<SignInTracking> interfaceC83974a) {
        return new SignInTrackingHandler_Factory(interfaceC83974a);
    }

    public static SignInTrackingHandler newInstance(SignInTracking signInTracking) {
        return new SignInTrackingHandler(signInTracking);
    }

    @Override // xt3.InterfaceC83974a
    public SignInTrackingHandler get() {
        return newInstance(this.signInTrackingProvider.get());
    }
}
