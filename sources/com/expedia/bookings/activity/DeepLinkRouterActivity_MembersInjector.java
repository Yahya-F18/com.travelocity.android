package com.expedia.bookings.activity;

import androidx.view.C4095g1;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import com.expedia.bookings.interfaces.ButtonMerchantProvider;
import com.expedia.p148vm.launch.DeepLinkRouterViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class DeepLinkRouterActivity_MembersInjector implements InterfaceC53110b<DeepLinkRouterActivity> {
    private final InterfaceC83974a<ButtonMerchantProvider> buttonMerchantProvider;
    private final InterfaceC83974a<DeepLinkRouterViewModel> p0Provider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;
    private final InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> vrboDeepLinkParserHelperProvider;

    public DeepLinkRouterActivity_MembersInjector(InterfaceC83974a<ButtonMerchantProvider> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a3, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a4, InterfaceC83974a<DeepLinkRouterViewModel> interfaceC83974a5) {
        this.buttonMerchantProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
        this.vrboDeepLinkParserHelperProvider = interfaceC83974a3;
        this.platformEntryDataCollectorProvider = interfaceC83974a4;
        this.p0Provider = interfaceC83974a5;
    }

    public static InterfaceC53110b<DeepLinkRouterActivity> create(InterfaceC83974a<ButtonMerchantProvider> interfaceC83974a, InterfaceC83974a<C4095g1.c> interfaceC83974a2, InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a3, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a4, InterfaceC83974a<DeepLinkRouterViewModel> interfaceC83974a5) {
        return new DeepLinkRouterActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectButtonMerchantProvider(DeepLinkRouterActivity deepLinkRouterActivity, ButtonMerchantProvider buttonMerchantProvider) {
        deepLinkRouterActivity.buttonMerchantProvider = buttonMerchantProvider;
    }

    public static void injectPlatformEntryDataCollector(DeepLinkRouterActivity deepLinkRouterActivity, PlatformEntryDataCollector platformEntryDataCollector) {
        deepLinkRouterActivity.platformEntryDataCollector = platformEntryDataCollector;
    }

    public static void injectSetViewModel(DeepLinkRouterActivity deepLinkRouterActivity, DeepLinkRouterViewModel deepLinkRouterViewModel) {
        deepLinkRouterActivity.setViewModel(deepLinkRouterViewModel);
    }

    public static void injectViewModelFactory(DeepLinkRouterActivity deepLinkRouterActivity, C4095g1.c cVar) {
        deepLinkRouterActivity.viewModelFactory = cVar;
    }

    public static void injectVrboDeepLinkParserHelper(DeepLinkRouterActivity deepLinkRouterActivity, VrboTripsDeepLinkParserHelperImpl vrboTripsDeepLinkParserHelperImpl) {
        deepLinkRouterActivity.vrboDeepLinkParserHelper = vrboTripsDeepLinkParserHelperImpl;
    }

    public void injectMembers(DeepLinkRouterActivity deepLinkRouterActivity) {
        injectButtonMerchantProvider(deepLinkRouterActivity, this.buttonMerchantProvider.get());
        injectViewModelFactory(deepLinkRouterActivity, this.viewModelFactoryProvider.get());
        injectVrboDeepLinkParserHelper(deepLinkRouterActivity, this.vrboDeepLinkParserHelperProvider.get());
        injectPlatformEntryDataCollector(deepLinkRouterActivity, this.platformEntryDataCollectorProvider.get());
        injectSetViewModel(deepLinkRouterActivity, this.p0Provider.get());
    }
}
