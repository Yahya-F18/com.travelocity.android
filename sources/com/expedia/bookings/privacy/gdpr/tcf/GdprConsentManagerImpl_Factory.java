package com.expedia.bookings.privacy.gdpr.tcf;

import com.expedia.bookings.androidcommon.onetrust.OneTrustSdkLoader;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import io.branch.referral.C35122c;
import kotlin.coroutines.CoroutineContext;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GdprConsentManagerImpl_Factory implements InterfaceC86007c<GdprConsentManagerImpl> {
    private final InterfaceC83974a<C35122c> branchProvider;
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<FirebaseAnalytics> firebaseAnalyticsProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;
    private final InterfaceC83974a<PointOfSaleSource> posProvider;
    private final InterfaceC83974a<OneTrustSdkLoader> sdkLoaderProvider;
    private final InterfaceC83974a<OTPublishersHeadlessSDK> sdkProvider;
    private final InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> storeProvider;

    public GdprConsentManagerImpl_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<OneTrustSdkLoader> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<CoroutineContext> interfaceC83974a4, InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a5, InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<C35122c> interfaceC83974a8, InterfaceC83974a<FirebaseAnalytics> interfaceC83974a9) {
        this.persistenceProvider = interfaceC83974a;
        this.sdkLoaderProvider = interfaceC83974a2;
        this.posProvider = interfaceC83974a3;
        this.coroutineContextProvider = interfaceC83974a4;
        this.sdkProvider = interfaceC83974a5;
        this.storeProvider = interfaceC83974a6;
        this.dateTimeSourceProvider = interfaceC83974a7;
        this.branchProvider = interfaceC83974a8;
        this.firebaseAnalyticsProvider = interfaceC83974a9;
    }

    public static GdprConsentManagerImpl_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<OneTrustSdkLoader> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<CoroutineContext> interfaceC83974a4, InterfaceC83974a<OTPublishersHeadlessSDK> interfaceC83974a5, InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a6, InterfaceC83974a<DateTimeSource> interfaceC83974a7, InterfaceC83974a<C35122c> interfaceC83974a8, InterfaceC83974a<FirebaseAnalytics> interfaceC83974a9) {
        return new GdprConsentManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static GdprConsentManagerImpl newInstance(PersistenceProvider persistenceProvider, OneTrustSdkLoader oneTrustSdkLoader, PointOfSaleSource pointOfSaleSource, CoroutineContext coroutineContext, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, InterfaceC23924e<AbstractC31320d> interfaceC23924e, DateTimeSource dateTimeSource, C35122c c35122c, FirebaseAnalytics firebaseAnalytics) {
        return new GdprConsentManagerImpl(persistenceProvider, oneTrustSdkLoader, pointOfSaleSource, coroutineContext, oTPublishersHeadlessSDK, interfaceC23924e, dateTimeSource, c35122c, firebaseAnalytics);
    }

    @Override // xt3.InterfaceC83974a
    public GdprConsentManagerImpl get() {
        return newInstance(this.persistenceProvider.get(), this.sdkLoaderProvider.get(), this.posProvider.get(), this.coroutineContextProvider.get(), this.sdkProvider.get(), this.storeProvider.get(), this.dateTimeSourceProvider.get(), this.branchProvider.get(), this.firebaseAnalyticsProvider.get());
    }
}
