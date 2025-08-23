package com.expedia.bookings.appupdate;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppUpdateEligibilityCheck_Factory implements InterfaceC86007c<AppUpdateEligibilityCheck> {
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<NetworkConnectivity> networkConnectivityProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AppUpdateEligibilityCheck_Factory(InterfaceC83974a<NetworkConnectivity> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.networkConnectivityProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
    }

    public static AppUpdateEligibilityCheck_Factory create(InterfaceC83974a<NetworkConnectivity> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new AppUpdateEligibilityCheck_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppUpdateEligibilityCheck newInstance(NetworkConnectivity networkConnectivity, TnLEvaluator tnLEvaluator, SystemEventLogger systemEventLogger) {
        return new AppUpdateEligibilityCheck(networkConnectivity, tnLEvaluator, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public AppUpdateEligibilityCheck get() {
        return newInstance(this.networkConnectivityProvider.get(), this.tnLEvaluatorProvider.get(), this.loggerProvider.get());
    }
}
