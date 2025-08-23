package com.expedia.profile.rewards.hub;

import android.app.Application;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.webview.WebviewBuilderSource;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardsHubScreenViewModel_Factory implements InterfaceC86007c<RewardsHubScreenViewModel> {
    private final InterfaceC83974a<Application> applicationProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public RewardsHubScreenViewModel_Factory(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<InterfaceC77835d> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<Application> interfaceC83974a5) {
        this.webviewBuilderSourceProvider = interfaceC83974a;
        this.signalProvider = interfaceC83974a2;
        this.deepLinkIntentFactoryProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
        this.applicationProvider = interfaceC83974a5;
    }

    public static RewardsHubScreenViewModel_Factory create(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<InterfaceC77835d> interfaceC83974a2, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<Application> interfaceC83974a5) {
        return new RewardsHubScreenViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static RewardsHubScreenViewModel newInstance(WebviewBuilderSource webviewBuilderSource, InterfaceC77835d interfaceC77835d, DeepLinkIntentFactory deepLinkIntentFactory, SystemEventLogger systemEventLogger, Application application) {
        return new RewardsHubScreenViewModel(webviewBuilderSource, interfaceC77835d, deepLinkIntentFactory, systemEventLogger, application);
    }

    @Override // xt3.InterfaceC83974a
    public RewardsHubScreenViewModel get() {
        return newInstance(this.webviewBuilderSourceProvider.get(), this.signalProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.systemEventLoggerProvider.get(), this.applicationProvider.get());
    }
}
