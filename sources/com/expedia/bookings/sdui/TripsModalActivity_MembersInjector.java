package com.expedia.bookings.sdui;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsModalActivity_MembersInjector implements InterfaceC53110b<TripsModalActivity> {
    private final InterfaceC83974a<ChatBotWebViewLauncher> chatBotWebViewLauncherProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilsProvider;
    private final InterfaceC83974a<SnackbarProvider> snackbarProvider;
    private final InterfaceC83974a<TnLEvaluator> testEvaluatorProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;
    private final InterfaceC83974a<TripsRouter> tripsRouterProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsModalActivity_MembersInjector(InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a, InterfaceC83974a<SnackbarProvider> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3, InterfaceC83974a<TripsRouter> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<IShareUtils> interfaceC83974a6, InterfaceC83974a<TripsNavigator> interfaceC83974a7, InterfaceC83974a<C4095g1.c> interfaceC83974a8) {
        this.chatBotWebViewLauncherProvider = interfaceC83974a;
        this.snackbarProvider = interfaceC83974a2;
        this.tripsNavigationEventProducerProvider = interfaceC83974a3;
        this.tripsRouterProvider = interfaceC83974a4;
        this.testEvaluatorProvider = interfaceC83974a5;
        this.shareUtilsProvider = interfaceC83974a6;
        this.tripsNavigatorProvider = interfaceC83974a7;
        this.viewModelFactoryProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<TripsModalActivity> create(InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a, InterfaceC83974a<SnackbarProvider> interfaceC83974a2, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a3, InterfaceC83974a<TripsRouter> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<IShareUtils> interfaceC83974a6, InterfaceC83974a<TripsNavigator> interfaceC83974a7, InterfaceC83974a<C4095g1.c> interfaceC83974a8) {
        return new TripsModalActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectChatBotWebViewLauncher(TripsModalActivity tripsModalActivity, ChatBotWebViewLauncher chatBotWebViewLauncher) {
        tripsModalActivity.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }

    public static void injectShareUtils(TripsModalActivity tripsModalActivity, IShareUtils iShareUtils) {
        tripsModalActivity.shareUtils = iShareUtils;
    }

    public static void injectSnackbarProvider(TripsModalActivity tripsModalActivity, SnackbarProvider snackbarProvider) {
        tripsModalActivity.snackbarProvider = snackbarProvider;
    }

    public static void injectTestEvaluator(TripsModalActivity tripsModalActivity, TnLEvaluator tnLEvaluator) {
        tripsModalActivity.testEvaluator = tnLEvaluator;
    }

    public static void injectTripsNavigationEventProducer(TripsModalActivity tripsModalActivity, TripsNavigationEventProducer tripsNavigationEventProducer) {
        tripsModalActivity.tripsNavigationEventProducer = tripsNavigationEventProducer;
    }

    public static void injectTripsNavigator(TripsModalActivity tripsModalActivity, TripsNavigator tripsNavigator) {
        tripsModalActivity.tripsNavigator = tripsNavigator;
    }

    public static void injectTripsRouter(TripsModalActivity tripsModalActivity, TripsRouter tripsRouter) {
        tripsModalActivity.tripsRouter = tripsRouter;
    }

    public static void injectViewModelFactory(TripsModalActivity tripsModalActivity, C4095g1.c cVar) {
        tripsModalActivity.viewModelFactory = cVar;
    }

    public void injectMembers(TripsModalActivity tripsModalActivity) {
        injectChatBotWebViewLauncher(tripsModalActivity, this.chatBotWebViewLauncherProvider.get());
        injectSnackbarProvider(tripsModalActivity, this.snackbarProvider.get());
        injectTripsNavigationEventProducer(tripsModalActivity, this.tripsNavigationEventProducerProvider.get());
        injectTripsRouter(tripsModalActivity, this.tripsRouterProvider.get());
        injectTestEvaluator(tripsModalActivity, this.testEvaluatorProvider.get());
        injectShareUtils(tripsModalActivity, this.shareUtilsProvider.get());
        injectTripsNavigator(tripsModalActivity, this.tripsNavigatorProvider.get());
        injectViewModelFactory(tripsModalActivity, this.viewModelFactoryProvider.get());
    }
}
