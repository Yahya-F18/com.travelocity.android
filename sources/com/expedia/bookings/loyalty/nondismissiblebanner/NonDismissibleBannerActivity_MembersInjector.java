package com.expedia.bookings.loyalty.nondismissiblebanner;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class NonDismissibleBannerActivity_MembersInjector implements InterfaceC53110b<NonDismissibleBannerActivity> {
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<NonDismissibleBannerViewModel> nonDismissibleBannerViewModelProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;

    public NonDismissibleBannerActivity_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<NonDismissibleBannerViewModel> interfaceC83974a2, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.nonDismissibleBannerViewModelProvider = interfaceC83974a2;
        this.navUtilsWrapperProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<NonDismissibleBannerActivity> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<NonDismissibleBannerViewModel> interfaceC83974a2, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a3) {
        return new NonDismissibleBannerActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectNavUtilsWrapper(NonDismissibleBannerActivity nonDismissibleBannerActivity, NavUtilsWrapper navUtilsWrapper) {
        nonDismissibleBannerActivity.navUtilsWrapper = navUtilsWrapper;
    }

    public static void injectNonDismissibleBannerViewModelProvider(NonDismissibleBannerActivity nonDismissibleBannerActivity, InterfaceC83974a<NonDismissibleBannerViewModel> interfaceC83974a) {
        nonDismissibleBannerActivity.nonDismissibleBannerViewModelProvider = interfaceC83974a;
    }

    public static void injectViewModelFactory(NonDismissibleBannerActivity nonDismissibleBannerActivity, ViewModelFactory viewModelFactory) {
        nonDismissibleBannerActivity.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(NonDismissibleBannerActivity nonDismissibleBannerActivity) {
        injectViewModelFactory(nonDismissibleBannerActivity, this.viewModelFactoryProvider.get());
        injectNonDismissibleBannerViewModelProvider(nonDismissibleBannerActivity, this.nonDismissibleBannerViewModelProvider);
        injectNavUtilsWrapper(nonDismissibleBannerActivity, this.navUtilsWrapperProvider.get());
    }
}
