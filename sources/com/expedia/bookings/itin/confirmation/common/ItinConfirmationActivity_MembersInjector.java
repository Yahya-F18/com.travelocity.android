package com.expedia.bookings.itin.confirmation.common;

import androidx.view.C4095g1;
import com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class ItinConfirmationActivity_MembersInjector implements InterfaceC53110b<ItinConfirmationActivity> {
    private final InterfaceC83974a<ItinConfirmationViewModel> p0Provider;
    private final InterfaceC83974a<TnLEvaluator> p0Provider2;
    private final InterfaceC83974a<RedirectMorNavigator> p0Provider3;
    private final InterfaceC83974a<ScreenShotTripsProvider> p0Provider4;
    private final InterfaceC83974a<ItinConfirmationScreenshotSharingHelper> p0Provider5;
    private final InterfaceC83974a<ItinCheckoutUtil> p0Provider6;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public ItinConfirmationActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewModel> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<RedirectMorNavigator> interfaceC83974a4, InterfaceC83974a<ScreenShotTripsProvider> interfaceC83974a5, InterfaceC83974a<ItinConfirmationScreenshotSharingHelper> interfaceC83974a6, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a7) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.p0Provider = interfaceC83974a2;
        this.p0Provider2 = interfaceC83974a3;
        this.p0Provider3 = interfaceC83974a4;
        this.p0Provider4 = interfaceC83974a5;
        this.p0Provider5 = interfaceC83974a6;
        this.p0Provider6 = interfaceC83974a7;
    }

    public static InterfaceC53110b<ItinConfirmationActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ItinConfirmationViewModel> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<RedirectMorNavigator> interfaceC83974a4, InterfaceC83974a<ScreenShotTripsProvider> interfaceC83974a5, InterfaceC83974a<ItinConfirmationScreenshotSharingHelper> interfaceC83974a6, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a7) {
        return new ItinConfirmationActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectSetItinCheckoutUtil(ItinConfirmationActivity itinConfirmationActivity, ItinCheckoutUtil itinCheckoutUtil) {
        itinConfirmationActivity.setItinCheckoutUtil(itinCheckoutUtil);
    }

    public static void injectSetItinConfirmationScreenshotSharingHelper(ItinConfirmationActivity itinConfirmationActivity, ItinConfirmationScreenshotSharingHelper itinConfirmationScreenshotSharingHelper) {
        itinConfirmationActivity.setItinConfirmationScreenshotSharingHelper(itinConfirmationScreenshotSharingHelper);
    }

    public static void injectSetRedirectMorNavigator(ItinConfirmationActivity itinConfirmationActivity, RedirectMorNavigator redirectMorNavigator) {
        itinConfirmationActivity.setRedirectMorNavigator(redirectMorNavigator);
    }

    public static void injectSetScreenShotTripsProvider(ItinConfirmationActivity itinConfirmationActivity, ScreenShotTripsProvider screenShotTripsProvider) {
        itinConfirmationActivity.setScreenShotTripsProvider(screenShotTripsProvider);
    }

    public static void injectSetTnlEvaluator(ItinConfirmationActivity itinConfirmationActivity, TnLEvaluator tnLEvaluator) {
        itinConfirmationActivity.setTnlEvaluator(tnLEvaluator);
    }

    public static void injectSetViewModel(ItinConfirmationActivity itinConfirmationActivity, ItinConfirmationViewModel itinConfirmationViewModel) {
        itinConfirmationActivity.setViewModel(itinConfirmationViewModel);
    }

    public static void injectViewModelFactory(ItinConfirmationActivity itinConfirmationActivity, C4095g1.c cVar) {
        itinConfirmationActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ItinConfirmationActivity itinConfirmationActivity) {
        injectViewModelFactory(itinConfirmationActivity, this.viewModelFactoryProvider.get());
        injectSetViewModel(itinConfirmationActivity, this.p0Provider.get());
        injectSetTnlEvaluator(itinConfirmationActivity, this.p0Provider2.get());
        injectSetRedirectMorNavigator(itinConfirmationActivity, this.p0Provider3.get());
        injectSetScreenShotTripsProvider(itinConfirmationActivity, this.p0Provider4.get());
        injectSetItinConfirmationScreenshotSharingHelper(itinConfirmationActivity, this.p0Provider5.get());
        injectSetItinCheckoutUtil(itinConfirmationActivity, this.p0Provider6.get());
    }
}
