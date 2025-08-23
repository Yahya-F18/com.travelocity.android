package com.expedia.bookings.androidcommon.splashscreen;

import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SplashScreenLaunchListenerImpl_Factory implements InterfaceC86007c<SplashScreenLaunchListenerImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;

    public SplashScreenLaunchListenerImpl_Factory(InterfaceC83974a<CoroutineContext> interfaceC83974a) {
        this.coroutineContextProvider = interfaceC83974a;
    }

    public static SplashScreenLaunchListenerImpl_Factory create(InterfaceC83974a<CoroutineContext> interfaceC83974a) {
        return new SplashScreenLaunchListenerImpl_Factory(interfaceC83974a);
    }

    public static SplashScreenLaunchListenerImpl newInstance(CoroutineContext coroutineContext) {
        return new SplashScreenLaunchListenerImpl(coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public SplashScreenLaunchListenerImpl get() {
        return newInstance(this.coroutineContextProvider.get());
    }
}
