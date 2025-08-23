package com.expedia.bookings.launch.incentives;

import androidx.view.C4095g1;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class IncentivesActivity_MembersInjector implements InterfaceC53110b<IncentivesActivity> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<UserLoginClosedListener> userLoginClosedListenerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public IncentivesActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.navUtilsWrapperProvider = interfaceC83974a2;
        this.userLoginClosedListenerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<IncentivesActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a3) {
        return new IncentivesActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectNavUtilsWrapper(IncentivesActivity incentivesActivity, INavUtilsWrapper iNavUtilsWrapper) {
        incentivesActivity.navUtilsWrapper = iNavUtilsWrapper;
    }

    public static void injectUserLoginClosedListener(IncentivesActivity incentivesActivity, UserLoginClosedListener userLoginClosedListener) {
        incentivesActivity.userLoginClosedListener = userLoginClosedListener;
    }

    public static void injectViewModelFactory(IncentivesActivity incentivesActivity, C4095g1.c cVar) {
        incentivesActivity.viewModelFactory = cVar;
    }

    public void injectMembers(IncentivesActivity incentivesActivity) {
        injectViewModelFactory(incentivesActivity, this.viewModelFactoryProvider.get());
        injectNavUtilsWrapper(incentivesActivity, this.navUtilsWrapperProvider.get());
        injectUserLoginClosedListener(incentivesActivity, this.userLoginClosedListenerProvider.get());
    }
}
