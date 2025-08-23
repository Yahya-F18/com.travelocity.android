package com.expedia.bookings.lifecycle;

import android.content.Context;
import androidx.core.app.C3747q;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.bookings.appstartup.AppInitializer;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53109a;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BexLifecycleObserver_Factory implements InterfaceC86007c<BexLifecycleObserver> {
    private final InterfaceC83974a<AppInitializer> appInitializerProvider;
    private final InterfaceC83974a<InterfaceC74590v> bexTrackingProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<LoggingProvider> loggerProvider;
    private final InterfaceC83974a<C3747q> notificationManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public BexLifecycleObserver_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AppInitializer> interfaceC83974a2, InterfaceC83974a<LoggingProvider> interfaceC83974a3, InterfaceC83974a<C3747q> interfaceC83974a4, InterfaceC83974a<InterfaceC74590v> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.appInitializerProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.notificationManagerProvider = interfaceC83974a4;
        this.bexTrackingProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static BexLifecycleObserver_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AppInitializer> interfaceC83974a2, InterfaceC83974a<LoggingProvider> interfaceC83974a3, InterfaceC83974a<C3747q> interfaceC83974a4, InterfaceC83974a<InterfaceC74590v> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new BexLifecycleObserver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static BexLifecycleObserver newInstance(Context context, AppInitializer appInitializer, InterfaceC53109a<LoggingProvider> interfaceC53109a, C3747q c3747q, InterfaceC74590v interfaceC74590v, TnLEvaluator tnLEvaluator) {
        return new BexLifecycleObserver(context, appInitializer, interfaceC53109a, c3747q, interfaceC74590v, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public BexLifecycleObserver get() {
        return newInstance(this.contextProvider.get(), this.appInitializerProvider.get(), C86006b.m270108a(this.loggerProvider), this.notificationManagerProvider.get(), this.bexTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
