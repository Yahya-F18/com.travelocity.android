package com.expedia.bookings.loyalty.onboarding;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UniversalLoginSection_Factory implements InterfaceC86007c<UniversalLoginSection> {
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public UniversalLoginSection_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<BexTraceProvider> interfaceC83974a3) {
        this.userStateManagerProvider = interfaceC83974a;
        this.signInLauncherProvider = interfaceC83974a2;
        this.traceProvider = interfaceC83974a3;
    }

    public static UniversalLoginSection_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2, InterfaceC83974a<BexTraceProvider> interfaceC83974a3) {
        return new UniversalLoginSection_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UniversalLoginSection newInstance(IUserStateManager iUserStateManager, SignInLauncher signInLauncher, BexTraceProvider bexTraceProvider) {
        return new UniversalLoginSection(iUserStateManager, signInLauncher, bexTraceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginSection get() {
        return newInstance(this.userStateManagerProvider.get(), this.signInLauncherProvider.get(), this.traceProvider.get());
    }
}
