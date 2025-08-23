package com.expedia.analytics.appsflyer;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.migration.AppsFlyerMigrationHelper;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.tracking.trace.BexTraceProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import io.branch.referral.C35122c;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppsFlyerInitializer_Factory implements InterfaceC86007c<AppsFlyerInitializer> {
    private final InterfaceC83974a<AppsFlyerDeepLinkListener> appsFlyerDeepLinkListenerProvider;
    private final InterfaceC83974a<AppsFlyerLib> appsFlyerLibProvider;
    private final InterfaceC83974a<AppsFlyerMigrationHelper> appsFlyerMigrationHelperProvider;
    private final InterfaceC83974a<BexTraceProvider> bexTraceProvider;
    private final InterfaceC83974a<BranchEventSource> branchEventSourceProvider;
    private final InterfaceC83974a<C35122c> branchProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<InterfaceC84103o0> initializeScopeProvider;
    private final InterfaceC83974a<String> keyProvider;
    private final InterfaceC83974a<CoroutineContext> mainCoroutineContextProvider;
    private final InterfaceC83974a<InterfaceC84103o0> migrationScopeProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> tnlStateHolderProvider;

    public AppsFlyerInitializer_Factory(InterfaceC83974a<AppsFlyerLib> interfaceC83974a, InterfaceC83974a<AppsFlyerMigrationHelper> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<String> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<AppsFlyerDeepLinkListener> interfaceC83974a7, InterfaceC83974a<BexTraceProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a12, InterfaceC83974a<CoroutineContext> interfaceC83974a13, InterfaceC83974a<BranchEventSource> interfaceC83974a14, InterfaceC83974a<C35122c> interfaceC83974a15) {
        this.appsFlyerLibProvider = interfaceC83974a;
        this.appsFlyerMigrationHelperProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.keyProvider = interfaceC83974a4;
        this.deviceUserAgentIdProvider = interfaceC83974a5;
        this.buildConfigProvider = interfaceC83974a6;
        this.appsFlyerDeepLinkListenerProvider = interfaceC83974a7;
        this.bexTraceProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
        this.tnlStateHolderProvider = interfaceC83974a10;
        this.initializeScopeProvider = interfaceC83974a11;
        this.migrationScopeProvider = interfaceC83974a12;
        this.mainCoroutineContextProvider = interfaceC83974a13;
        this.branchEventSourceProvider = interfaceC83974a14;
        this.branchProvider = interfaceC83974a15;
    }

    public static AppsFlyerInitializer_Factory create(InterfaceC83974a<AppsFlyerLib> interfaceC83974a, InterfaceC83974a<AppsFlyerMigrationHelper> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<String> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<AppsFlyerDeepLinkListener> interfaceC83974a7, InterfaceC83974a<BexTraceProvider> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a10, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a11, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a12, InterfaceC83974a<CoroutineContext> interfaceC83974a13, InterfaceC83974a<BranchEventSource> interfaceC83974a14, InterfaceC83974a<C35122c> interfaceC83974a15) {
        return new AppsFlyerInitializer_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static AppsFlyerInitializer newInstance(AppsFlyerLib appsFlyerLib, AppsFlyerMigrationHelper appsFlyerMigrationHelper, Context context, String str, DeviceUserAgentIdProvider deviceUserAgentIdProvider, BuildConfigProvider buildConfigProvider, AppsFlyerDeepLinkListener appsFlyerDeepLinkListener, BexTraceProvider bexTraceProvider, TnLEvaluator tnLEvaluator, TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, InterfaceC84103o0 interfaceC84103o0, InterfaceC84103o0 interfaceC84103o02, CoroutineContext coroutineContext, BranchEventSource branchEventSource, C35122c c35122c) {
        return new AppsFlyerInitializer(appsFlyerLib, appsFlyerMigrationHelper, context, str, deviceUserAgentIdProvider, buildConfigProvider, appsFlyerDeepLinkListener, bexTraceProvider, tnLEvaluator, tnlSDKInitializationStateHolder, interfaceC84103o0, interfaceC84103o02, coroutineContext, branchEventSource, c35122c);
    }

    @Override // xt3.InterfaceC83974a
    public AppsFlyerInitializer get() {
        return newInstance(this.appsFlyerLibProvider.get(), this.appsFlyerMigrationHelperProvider.get(), this.contextProvider.get(), this.keyProvider.get(), this.deviceUserAgentIdProvider.get(), this.buildConfigProvider.get(), this.appsFlyerDeepLinkListenerProvider.get(), this.bexTraceProvider.get(), this.tnLEvaluatorProvider.get(), this.tnlStateHolderProvider.get(), this.initializeScopeProvider.get(), this.migrationScopeProvider.get(), this.mainCoroutineContextProvider.get(), this.branchEventSourceProvider.get(), this.branchProvider.get());
    }
}
