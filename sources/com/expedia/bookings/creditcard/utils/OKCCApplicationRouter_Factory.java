package com.expedia.bookings.creditcard.utils;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OKCCApplicationRouter_Factory implements InterfaceC86007c<OKCCApplicationRouter> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<NavigationTypeEvaluator> navigationTypeEvaluatorProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public OKCCApplicationRouter_Factory(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3, InterfaceC83974a<CoroutineContext> interfaceC83974a4, InterfaceC83974a<NavigationTypeEvaluator> interfaceC83974a5) {
        this.userLoginStateChangeListenerProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.signInLauncherProvider = interfaceC83974a3;
        this.coroutineContextProvider = interfaceC83974a4;
        this.navigationTypeEvaluatorProvider = interfaceC83974a5;
    }

    public static OKCCApplicationRouter_Factory create(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<SignInLauncher> interfaceC83974a3, InterfaceC83974a<CoroutineContext> interfaceC83974a4, InterfaceC83974a<NavigationTypeEvaluator> interfaceC83974a5) {
        return new OKCCApplicationRouter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static OKCCApplicationRouter newInstance(UserLoginStateChangeListener userLoginStateChangeListener, UserState userState, SignInLauncher signInLauncher, CoroutineContext coroutineContext, NavigationTypeEvaluator navigationTypeEvaluator) {
        return new OKCCApplicationRouter(userLoginStateChangeListener, userState, signInLauncher, coroutineContext, navigationTypeEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public OKCCApplicationRouter get() {
        return newInstance(this.userLoginStateChangeListenerProvider.get(), this.userStateProvider.get(), this.signInLauncherProvider.get(), this.coroutineContextProvider.get(), this.navigationTypeEvaluatorProvider.get());
    }
}
