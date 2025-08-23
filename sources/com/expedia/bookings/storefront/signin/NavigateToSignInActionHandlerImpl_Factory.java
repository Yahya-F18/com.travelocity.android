package com.expedia.bookings.storefront.signin;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.launch.signin.SignInCardTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NavigateToSignInActionHandlerImpl_Factory implements InterfaceC86007c<NavigateToSignInActionHandlerImpl> {
    private final InterfaceC83974a<SignInLauncher> launcherProvider;
    private final InterfaceC83974a<SignInCardTracking> trackingProvider;

    public NavigateToSignInActionHandlerImpl_Factory(InterfaceC83974a<SignInCardTracking> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2) {
        this.trackingProvider = interfaceC83974a;
        this.launcherProvider = interfaceC83974a2;
    }

    public static NavigateToSignInActionHandlerImpl_Factory create(InterfaceC83974a<SignInCardTracking> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2) {
        return new NavigateToSignInActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NavigateToSignInActionHandlerImpl newInstance(SignInCardTracking signInCardTracking, SignInLauncher signInLauncher) {
        return new NavigateToSignInActionHandlerImpl(signInCardTracking, signInLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToSignInActionHandlerImpl get() {
        return newInstance(this.trackingProvider.get(), this.launcherProvider.get());
    }
}
