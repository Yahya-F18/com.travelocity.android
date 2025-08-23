package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.intent.IntentFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvidesWebViewLauncherFactory implements InterfaceC86007c<WebViewLauncher> {
    private final InterfaceC83974a<CarsIntentProvider> carsIntentProvider;
    private final InterfaceC83974a<ChatBotWebViewLauncher> chatBotWebViewLauncherProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<IntentFactory> intentFactoryProvider;
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<IToaster> toasterProvider;

    public DeepLinkRouterModule_ProvidesWebViewLauncherFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4, InterfaceC83974a<IntentFactory> interfaceC83974a5, InterfaceC83974a<IToaster> interfaceC83974a6) {
        this.module = deepLinkRouterModule;
        this.contextProvider = interfaceC83974a;
        this.chatBotWebViewLauncherProvider = interfaceC83974a2;
        this.egWebViewLauncherProvider = interfaceC83974a3;
        this.carsIntentProvider = interfaceC83974a4;
        this.intentFactoryProvider = interfaceC83974a5;
        this.toasterProvider = interfaceC83974a6;
    }

    public static DeepLinkRouterModule_ProvidesWebViewLauncherFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4, InterfaceC83974a<IntentFactory> interfaceC83974a5, InterfaceC83974a<IToaster> interfaceC83974a6) {
        return new DeepLinkRouterModule_ProvidesWebViewLauncherFactory(deepLinkRouterModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static WebViewLauncher providesWebViewLauncher(DeepLinkRouterModule deepLinkRouterModule, Context context, ChatBotWebViewLauncher chatBotWebViewLauncher, EGWebViewLauncher eGWebViewLauncher, CarsIntentProvider carsIntentProvider, IntentFactory intentFactory, IToaster iToaster) {
        return (WebViewLauncher) C86010f.m270122e(deepLinkRouterModule.providesWebViewLauncher(context, chatBotWebViewLauncher, eGWebViewLauncher, carsIntentProvider, intentFactory, iToaster));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewLauncher get() {
        return providesWebViewLauncher(this.module, this.contextProvider.get(), this.chatBotWebViewLauncherProvider.get(), this.egWebViewLauncherProvider.get(), this.carsIntentProvider.get(), this.intentFactoryProvider.get(), this.toasterProvider.get());
    }
}
