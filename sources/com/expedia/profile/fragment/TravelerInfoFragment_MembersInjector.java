package com.expedia.profile.fragment;

import androidx.view.C4095g1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.profilebase.TravelerInfoActionHandlerImpl;
import mr3.InterfaceC53110b;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class TravelerInfoFragment_MembersInjector implements InterfaceC53110b<TravelerInfoFragment> {
    private final InterfaceC83974a<TravelerInfoActionHandlerImpl> actionHandlerProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<SignInComponentActionHandlerImpl> signInActionHandlerProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public TravelerInfoFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<TravelerInfoActionHandlerImpl> interfaceC83974a4, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<IUserStateManager> interfaceC83974a7, InterfaceC83974a<InterfaceC77835d> interfaceC83974a8, InterfaceC83974a<C4095g1.c> interfaceC83974a9) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.upContextProvider = interfaceC83974a3;
        this.actionHandlerProvider = interfaceC83974a4;
        this.signInActionHandlerProvider = interfaceC83974a5;
        this.userLoginStateChangeListenerProvider = interfaceC83974a6;
        this.userStateManagerProvider = interfaceC83974a7;
        this.signalProvider = interfaceC83974a8;
        this.viewModelProvider = interfaceC83974a9;
    }

    public static InterfaceC53110b<TravelerInfoFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<TravelerInfoActionHandlerImpl> interfaceC83974a4, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<IUserStateManager> interfaceC83974a7, InterfaceC83974a<InterfaceC77835d> interfaceC83974a8, InterfaceC83974a<C4095g1.c> interfaceC83974a9) {
        return new TravelerInfoFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectActionHandler(TravelerInfoFragment travelerInfoFragment, TravelerInfoActionHandlerImpl travelerInfoActionHandlerImpl) {
        travelerInfoFragment.actionHandler = travelerInfoActionHandlerImpl;
    }

    public static void injectContextInputProvider(TravelerInfoFragment travelerInfoFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        travelerInfoFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectSignInActionHandler(TravelerInfoFragment travelerInfoFragment, SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        travelerInfoFragment.signInActionHandler = signInComponentActionHandlerImpl;
    }

    public static void injectSignalProvider(TravelerInfoFragment travelerInfoFragment, InterfaceC77835d interfaceC77835d) {
        travelerInfoFragment.signalProvider = interfaceC77835d;
    }

    public static void injectUpContextProvider(TravelerInfoFragment travelerInfoFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        travelerInfoFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUserLoginStateChangeListener(TravelerInfoFragment travelerInfoFragment, UserLoginStateChangeListener userLoginStateChangeListener) {
        travelerInfoFragment.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public static void injectUserStateManager(TravelerInfoFragment travelerInfoFragment, IUserStateManager iUserStateManager) {
        travelerInfoFragment.userStateManager = iUserStateManager;
    }

    public static void injectViewModelProvider(TravelerInfoFragment travelerInfoFragment, C4095g1.c cVar) {
        travelerInfoFragment.viewModelProvider = cVar;
    }

    public void injectMembers(TravelerInfoFragment travelerInfoFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(travelerInfoFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(travelerInfoFragment, this.contextInputProvider.get());
        injectUpContextProvider(travelerInfoFragment, this.upContextProvider.get());
        injectActionHandler(travelerInfoFragment, this.actionHandlerProvider.get());
        injectSignInActionHandler(travelerInfoFragment, this.signInActionHandlerProvider.get());
        injectUserLoginStateChangeListener(travelerInfoFragment, this.userLoginStateChangeListenerProvider.get());
        injectUserStateManager(travelerInfoFragment, this.userStateManagerProvider.get());
        injectSignalProvider(travelerInfoFragment, this.signalProvider.get());
        injectViewModelProvider(travelerInfoFragment, this.viewModelProvider.get());
    }
}
