package com.expedia.bookings.privacy.gdpr.settings.activity;

import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.privacy.gdpr.GdprTracking;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.server.OipCookieManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GdprPrivacySettingsViewModel_Factory implements InterfaceC86007c<GdprPrivacySettingsViewModel> {
    private final InterfaceC83974a<BranchTrackingProvider> branchTrackingProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GdprConsentManager> gdprConsentManagerProvider;
    private final InterfaceC83974a<GdprTracking> gdprTrackingProvider;
    private final InterfaceC83974a<OipCookieManager> oipCookieManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GdprPrivacySettingsViewModel_Factory(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<OipCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<GdprTracking> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        this.gdprConsentManagerProvider = interfaceC83974a;
        this.oipCookieManagerProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
        this.gdprTrackingProvider = interfaceC83974a4;
        this.buildConfigProvider = interfaceC83974a5;
        this.branchTrackingProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
    }

    public static GdprPrivacySettingsViewModel_Factory create(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<OipCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<GdprTracking> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        return new GdprPrivacySettingsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static GdprPrivacySettingsViewModel newInstance(GdprConsentManager gdprConsentManager, OipCookieManager oipCookieManager, EndpointProviderInterface endpointProviderInterface, GdprTracking gdprTracking, BuildConfigProvider buildConfigProvider, BranchTrackingProvider branchTrackingProvider, TnLEvaluator tnLEvaluator) {
        return new GdprPrivacySettingsViewModel(gdprConsentManager, oipCookieManager, endpointProviderInterface, gdprTracking, buildConfigProvider, branchTrackingProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public GdprPrivacySettingsViewModel get() {
        return newInstance(this.gdprConsentManagerProvider.get(), this.oipCookieManagerProvider.get(), this.endpointProvider.get(), this.gdprTrackingProvider.get(), this.buildConfigProvider.get(), this.branchTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
