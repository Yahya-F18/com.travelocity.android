package com.expedia.analytics.legacy.branch.data;

import android.content.SharedPreferences;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchProxyImpl_Factory implements InterfaceC86007c<BranchProxyImpl> {
    private final InterfaceC83974a<BranchEventSource> branchEventSourceProvider;
    private final InterfaceC83974a<BranchLoggingHelper> branchLoggingHelperProvider;
    private final InterfaceC83974a<BranchToCGPMapper> branchToCGPMapperProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<BexTraceProvider> traceProvider;

    public BranchProxyImpl_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<BranchToCGPMapper> interfaceC83974a4, InterfaceC83974a<BranchLoggingHelper> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<BexTraceProvider> interfaceC83974a7, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a8, InterfaceC83974a<BranchEventSource> interfaceC83974a9) {
        this.deviceUserAgentIdProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.branchToCGPMapperProvider = interfaceC83974a4;
        this.branchLoggingHelperProvider = interfaceC83974a5;
        this.pointOfSaleSourceProvider = interfaceC83974a6;
        this.traceProvider = interfaceC83974a7;
        this.platformEntryDataCollectorProvider = interfaceC83974a8;
        this.branchEventSourceProvider = interfaceC83974a9;
    }

    public static BranchProxyImpl_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<BranchToCGPMapper> interfaceC83974a4, InterfaceC83974a<BranchLoggingHelper> interfaceC83974a5, InterfaceC83974a<PointOfSaleSource> interfaceC83974a6, InterfaceC83974a<BexTraceProvider> interfaceC83974a7, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a8, InterfaceC83974a<BranchEventSource> interfaceC83974a9) {
        return new BranchProxyImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static BranchProxyImpl newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, SharedPreferences sharedPreferences, TnLEvaluator tnLEvaluator, BranchToCGPMapper branchToCGPMapper, BranchLoggingHelper branchLoggingHelper, PointOfSaleSource pointOfSaleSource, BexTraceProvider bexTraceProvider, PlatformEntryDataCollector platformEntryDataCollector, BranchEventSource branchEventSource) {
        return new BranchProxyImpl(deviceUserAgentIdProvider, sharedPreferences, tnLEvaluator, branchToCGPMapper, branchLoggingHelper, pointOfSaleSource, bexTraceProvider, platformEntryDataCollector, branchEventSource);
    }

    @Override // xt3.InterfaceC83974a
    public BranchProxyImpl get() {
        return newInstance(this.deviceUserAgentIdProvider.get(), this.sharedPreferencesProvider.get(), this.tnLEvaluatorProvider.get(), this.branchToCGPMapperProvider.get(), this.branchLoggingHelperProvider.get(), this.pointOfSaleSourceProvider.get(), this.traceProvider.get(), this.platformEntryDataCollectorProvider.get(), this.branchEventSourceProvider.get());
    }
}
