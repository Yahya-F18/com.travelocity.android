package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.search.utils.SearchFormHelper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavModule_ProvidesLXNavigatorFactory implements InterfaceC86007c<LXNavigator> {
    private final NavModule module;
    private final InterfaceC83974a<SearchFormHelper> searchFormHelperProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;

    public NavModule_ProvidesLXNavigatorFactory(NavModule navModule, InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        this.module = navModule;
        this.signInLauncherProvider = interfaceC83974a;
        this.searchFormHelperProvider = interfaceC83974a2;
    }

    public static NavModule_ProvidesLXNavigatorFactory create(NavModule navModule, InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<SearchFormHelper> interfaceC83974a2) {
        return new NavModule_ProvidesLXNavigatorFactory(navModule, interfaceC83974a, interfaceC83974a2);
    }

    public static LXNavigator providesLXNavigator(NavModule navModule, SignInLauncher signInLauncher, SearchFormHelper searchFormHelper) {
        return (LXNavigator) C86010f.m270122e(navModule.providesLXNavigator(signInLauncher, searchFormHelper));
    }

    @Override // xt3.InterfaceC83974a
    public LXNavigator get() {
        return providesLXNavigator(this.module, this.signInLauncherProvider.get(), this.searchFormHelperProvider.get());
    }
}
