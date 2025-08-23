package com.expedia.bookings.engagement.google;

import androidx.work.AbstractC4905h0;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderProvider;
import com.expedia.bookings.work.PeriodicWorkRequestBuilderProvider;
import el3.C25046a;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngagePublishManager_Factory implements InterfaceC86007c<GoogleEngagePublishManager> {
    private final InterfaceC83974a<C25046a> engageTravelClientProvider;
    private final InterfaceC83974a<GoogleEngageTelemetry> googleEngageTelemetryProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<OneTimeWorkRequestBuilderProvider> oneTimeWorkRequestBuilderProvider;
    private final InterfaceC83974a<PeriodicWorkRequestBuilderProvider> periodicWorkRequestBuilderProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> tnLHelperProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<AbstractC4905h0> workManagerProvider;

    public GoogleEngagePublishManager_Factory(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<OneTimeWorkRequestBuilderProvider> interfaceC83974a5, InterfaceC83974a<PeriodicWorkRequestBuilderProvider> interfaceC83974a6, InterfaceC83974a<AbstractC4905h0> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a9, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a10) {
        this.engageTravelClientProvider = interfaceC83974a;
        this.googleEngageTelemetryProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.oneTimeWorkRequestBuilderProvider = interfaceC83974a5;
        this.periodicWorkRequestBuilderProvider = interfaceC83974a6;
        this.workManagerProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.tnLHelperProvider = interfaceC83974a9;
        this.ioScopeProvider = interfaceC83974a10;
    }

    public static GoogleEngagePublishManager_Factory create(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageTelemetry> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<OneTimeWorkRequestBuilderProvider> interfaceC83974a5, InterfaceC83974a<PeriodicWorkRequestBuilderProvider> interfaceC83974a6, InterfaceC83974a<AbstractC4905h0> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a9, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a10) {
        return new GoogleEngagePublishManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static GoogleEngagePublishManager newInstance(C25046a c25046a, GoogleEngageTelemetry googleEngageTelemetry, UserLoginStateChangeListener userLoginStateChangeListener, UserState userState, OneTimeWorkRequestBuilderProvider oneTimeWorkRequestBuilderProvider, PeriodicWorkRequestBuilderProvider periodicWorkRequestBuilderProvider, AbstractC4905h0 abstractC4905h0, TnLEvaluator tnLEvaluator, TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, InterfaceC84103o0 interfaceC84103o0) {
        return new GoogleEngagePublishManager(c25046a, googleEngageTelemetry, userLoginStateChangeListener, userState, oneTimeWorkRequestBuilderProvider, periodicWorkRequestBuilderProvider, abstractC4905h0, tnLEvaluator, tnlSDKInitializationStateHolder, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngagePublishManager get() {
        return newInstance(this.engageTravelClientProvider.get(), this.googleEngageTelemetryProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userStateProvider.get(), this.oneTimeWorkRequestBuilderProvider.get(), this.periodicWorkRequestBuilderProvider.get(), this.workManagerProvider.get(), this.tnLEvaluatorProvider.get(), this.tnLHelperProvider.get(), this.ioScopeProvider.get());
    }
}
