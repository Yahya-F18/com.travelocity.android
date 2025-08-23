package com.expedia.bookings.metrics;

import android.content.Context;
import android.net.ConnectivityManager;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MetricsModule_ProvideDatadogCustomAttributesTrackerFactory implements InterfaceC86007c<CustomAttributesTracker> {
    private final InterfaceC83974a<ConnectivityManager> connectivityManagerProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackableProvider;

    public MetricsModule_ProvideDatadogCustomAttributesTrackerFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ConnectivityManager> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        this.contextProvider = interfaceC83974a;
        this.connectivityManagerProvider = interfaceC83974a2;
        this.rumTrackableProvider = interfaceC83974a3;
    }

    public static MetricsModule_ProvideDatadogCustomAttributesTrackerFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<ConnectivityManager> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        return new MetricsModule_ProvideDatadogCustomAttributesTrackerFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CustomAttributesTracker provideDatadogCustomAttributesTracker(Context context, ConnectivityManager connectivityManager, InterfaceC72640c0 interfaceC72640c0) {
        return (CustomAttributesTracker) C86010f.m270122e(MetricsModule.INSTANCE.provideDatadogCustomAttributesTracker(context, connectivityManager, interfaceC72640c0));
    }

    @Override // xt3.InterfaceC83974a
    public CustomAttributesTracker get() {
        return provideDatadogCustomAttributesTracker(this.contextProvider.get(), this.connectivityManagerProvider.get(), this.rumTrackableProvider.get());
    }
}
