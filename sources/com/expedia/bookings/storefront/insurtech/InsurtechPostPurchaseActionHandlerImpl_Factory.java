package com.expedia.bookings.storefront.insurtech;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActionHandlerImpl_Factory implements InterfaceC86007c<InsurtechPostPurchaseActionHandlerImpl> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public InsurtechPostPurchaseActionHandlerImpl_Factory(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<EGIntentFactory> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        this.egWebViewLauncherProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.intentFactoryProvider = interfaceC83974a3;
        this.loggerProvider = interfaceC83974a4;
    }

    public static InsurtechPostPurchaseActionHandlerImpl_Factory create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<EGIntentFactory> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        return new InsurtechPostPurchaseActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InsurtechPostPurchaseActionHandlerImpl newInstance(EGWebViewLauncher eGWebViewLauncher, TnLEvaluator tnLEvaluator, EGIntentFactory eGIntentFactory, AnalyticsLogger analyticsLogger) {
        return new InsurtechPostPurchaseActionHandlerImpl(eGWebViewLauncher, tnLEvaluator, eGIntentFactory, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechPostPurchaseActionHandlerImpl get() {
        return newInstance(this.egWebViewLauncherProvider.get(), this.tnLEvaluatorProvider.get(), this.intentFactoryProvider.get(), this.loggerProvider.get());
    }
}
