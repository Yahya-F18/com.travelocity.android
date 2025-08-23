package com.expedia.profile.fragment;

import androidx.view.C4095g1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class BasicInfoEditFragment_MembersInjector implements InterfaceC53110b<BasicInfoEditFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<SignInComponentActionHandlerImpl> signInActionHandlerProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public BasicInfoEditFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<IUserStateManager> interfaceC83974a6, InterfaceC83974a<C4095g1.c> interfaceC83974a7) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.upContextProvider = interfaceC83974a3;
        this.signInActionHandlerProvider = interfaceC83974a4;
        this.userLoginStateChangeListenerProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
        this.viewModelProvider = interfaceC83974a7;
    }

    public static InterfaceC53110b<BasicInfoEditFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<IUserStateManager> interfaceC83974a6, InterfaceC83974a<C4095g1.c> interfaceC83974a7) {
        return new BasicInfoEditFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectContextInputProvider(BasicInfoEditFragment basicInfoEditFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        basicInfoEditFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectSignInActionHandler(BasicInfoEditFragment basicInfoEditFragment, SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        basicInfoEditFragment.signInActionHandler = signInComponentActionHandlerImpl;
    }

    public static void injectUpContextProvider(BasicInfoEditFragment basicInfoEditFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        basicInfoEditFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUserLoginStateChangeListener(BasicInfoEditFragment basicInfoEditFragment, UserLoginStateChangeListener userLoginStateChangeListener) {
        basicInfoEditFragment.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public static void injectUserStateManager(BasicInfoEditFragment basicInfoEditFragment, IUserStateManager iUserStateManager) {
        basicInfoEditFragment.userStateManager = iUserStateManager;
    }

    public static void injectViewModelProvider(BasicInfoEditFragment basicInfoEditFragment, C4095g1.c cVar) {
        basicInfoEditFragment.viewModelProvider = cVar;
    }

    public void injectMembers(BasicInfoEditFragment basicInfoEditFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(basicInfoEditFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(basicInfoEditFragment, this.contextInputProvider.get());
        injectUpContextProvider(basicInfoEditFragment, this.upContextProvider.get());
        injectSignInActionHandler(basicInfoEditFragment, this.signInActionHandlerProvider.get());
        injectUserLoginStateChangeListener(basicInfoEditFragment, this.userLoginStateChangeListenerProvider.get());
        injectUserStateManager(basicInfoEditFragment, this.userStateManagerProvider.get());
        injectViewModelProvider(basicInfoEditFragment, this.viewModelProvider.get());
    }
}
