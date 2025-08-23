package com.expedia.bookings.itin.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.intent.IntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WebViewLauncherImpl_Factory implements InterfaceC86007c<WebViewLauncherImpl> {
    private final InterfaceC83974a<CarsIntentProvider> carsIntentProvider;
    private final InterfaceC83974a<ChatBotWebViewLauncher> chatBotWebViewLauncherProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<IntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;

    public WebViewLauncherImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4, InterfaceC83974a<IntentFactory> interfaceC83974a5, InterfaceC83974a<IToaster> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.egWebViewLauncherProvider = interfaceC83974a2;
        this.chatBotWebViewLauncherProvider = interfaceC83974a3;
        this.carsIntentProvider = interfaceC83974a4;
        this.intentFactoryProvider = interfaceC83974a5;
        this.toasterProvider = interfaceC83974a6;
    }

    public static WebViewLauncherImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a3, InterfaceC83974a<CarsIntentProvider> interfaceC83974a4, InterfaceC83974a<IntentFactory> interfaceC83974a5, InterfaceC83974a<IToaster> interfaceC83974a6) {
        return new WebViewLauncherImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static WebViewLauncherImpl newInstance(Context context, EGWebViewLauncher eGWebViewLauncher, ChatBotWebViewLauncher chatBotWebViewLauncher, CarsIntentProvider carsIntentProvider, IntentFactory intentFactory, IToaster iToaster) {
        return new WebViewLauncherImpl(context, eGWebViewLauncher, chatBotWebViewLauncher, carsIntentProvider, intentFactory, iToaster);
    }

    @Override // xt3.InterfaceC83974a
    public WebViewLauncherImpl get() {
        return newInstance(this.contextProvider.get(), this.egWebViewLauncherProvider.get(), this.chatBotWebViewLauncherProvider.get(), this.carsIntentProvider.get(), this.intentFactoryProvider.get(), this.toasterProvider.get());
    }
}
