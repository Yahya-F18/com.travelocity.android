package com.expedia.bookings.launch.page;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.launch.HomeScreenBottomNavHelper;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenTabbedPageProviderImpl_Factory implements InterfaceC86007c<HomeScreenTabbedPageProviderImpl> {
    private final InterfaceC83974a<HomeScreenBottomNavHelper> bottomNavHelperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public HomeScreenTabbedPageProviderImpl_Factory(InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3) {
        this.bottomNavHelperProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
    }

    public static HomeScreenTabbedPageProviderImpl_Factory create(InterfaceC83974a<HomeScreenBottomNavHelper> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3) {
        return new HomeScreenTabbedPageProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HomeScreenTabbedPageProviderImpl newInstance(HomeScreenBottomNavHelper homeScreenBottomNavHelper, TnLEvaluator tnLEvaluator, IUserStateManager iUserStateManager) {
        return new HomeScreenTabbedPageProviderImpl(homeScreenBottomNavHelper, tnLEvaluator, iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenTabbedPageProviderImpl get() {
        return newInstance(this.bottomNavHelperProvider.get(), this.tnLEvaluatorProvider.get(), this.userStateManagerProvider.get());
    }
}
