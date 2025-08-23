package com.expedia.performance.trace;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.androidcommon.startup.AppStartupStateTracker;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BexTraceMetadataImpl_Factory implements InterfaceC86007c<BexTraceMetadataImpl> {
    private final InterfaceC83974a<AndroidNetworkConnectivity> androidNetworkConnectivityProvider;
    private final InterfaceC83974a<AppLaunchTypeEvaluator> appLaunchTypeEvaluatorProvider;
    private final InterfaceC83974a<AppStartupStateTracker> appStartupStateTrackerProvider;
    private final InterfaceC83974a<BexSystemClock> clockProvider;
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<ProcessImportanceProvider> processImportanceProvider;

    public BexTraceMetadataImpl_Factory(InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a2, InterfaceC83974a<AppStartupStateTracker> interfaceC83974a3, InterfaceC83974a<EntryPointTracker> interfaceC83974a4, InterfaceC83974a<BexSystemClock> interfaceC83974a5, InterfaceC83974a<ProcessImportanceProvider> interfaceC83974a6, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a7) {
        this.appLaunchTypeEvaluatorProvider = interfaceC83974a;
        this.androidNetworkConnectivityProvider = interfaceC83974a2;
        this.appStartupStateTrackerProvider = interfaceC83974a3;
        this.entryPointTrackerProvider = interfaceC83974a4;
        this.clockProvider = interfaceC83974a5;
        this.processImportanceProvider = interfaceC83974a6;
        this.permissionsCheckSourceProvider = interfaceC83974a7;
    }

    public static BexTraceMetadataImpl_Factory create(InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a2, InterfaceC83974a<AppStartupStateTracker> interfaceC83974a3, InterfaceC83974a<EntryPointTracker> interfaceC83974a4, InterfaceC83974a<BexSystemClock> interfaceC83974a5, InterfaceC83974a<ProcessImportanceProvider> interfaceC83974a6, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a7) {
        return new BexTraceMetadataImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static BexTraceMetadataImpl newInstance(AppLaunchTypeEvaluator appLaunchTypeEvaluator, AndroidNetworkConnectivity androidNetworkConnectivity, AppStartupStateTracker appStartupStateTracker, EntryPointTracker entryPointTracker, BexSystemClock bexSystemClock, ProcessImportanceProvider processImportanceProvider, PermissionsCheckSource permissionsCheckSource) {
        return new BexTraceMetadataImpl(appLaunchTypeEvaluator, androidNetworkConnectivity, appStartupStateTracker, entryPointTracker, bexSystemClock, processImportanceProvider, permissionsCheckSource);
    }

    @Override // xt3.InterfaceC83974a
    public BexTraceMetadataImpl get() {
        return newInstance(this.appLaunchTypeEvaluatorProvider.get(), this.androidNetworkConnectivityProvider.get(), this.appStartupStateTrackerProvider.get(), this.entryPointTrackerProvider.get(), this.clockProvider.get(), this.processImportanceProvider.get(), this.permissionsCheckSourceProvider.get());
    }
}
