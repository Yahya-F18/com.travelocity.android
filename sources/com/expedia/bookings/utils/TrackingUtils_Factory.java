package com.expedia.bookings.utils;

import android.app.Application;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchProxy;
import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import io.branch.referral.C35122c;
import xt3.InterfaceC83974a;
import yh3.C85472o;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TrackingUtils_Factory implements InterfaceC86007c<TrackingUtils> {
    private final InterfaceC83974a<Application> appProvider;
    private final InterfaceC83974a<BranchEventSource> branchEventSourceProvider;
    private final InterfaceC83974a<C35122c> branchProvider;
    private final InterfaceC83974a<BranchProxy> branchProxyProvider;
    private final InterfaceC83974a<BranchTrackingProvider> branchTrackingProvider;
    private final InterfaceC83974a<PersistenceProvider> defaultPrefsProvider;
    private final InterfaceC83974a<C85472o> facebookAppEventsLoggerProvider;
    private final InterfaceC83974a<IFacebookTracking> facebookTrackingProvider;
    private final InterfaceC83974a<NotifyTrackingInitialized> notifyTrackingInitializedProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> productFlavorFeatureConfigurationProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public TrackingUtils_Factory(InterfaceC83974a<Application> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<NotifyTrackingInitialized> interfaceC83974a4, InterfaceC83974a<BranchProxy> interfaceC83974a5, InterfaceC83974a<BranchEventSource> interfaceC83974a6, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a7, InterfaceC83974a<C35122c> interfaceC83974a8, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a9, InterfaceC83974a<C85472o> interfaceC83974a10, InterfaceC83974a<IFacebookTracking> interfaceC83974a11, InterfaceC83974a<PointOfSaleSource> interfaceC83974a12) {
        this.appProvider = interfaceC83974a;
        this.defaultPrefsProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.notifyTrackingInitializedProvider = interfaceC83974a4;
        this.branchProxyProvider = interfaceC83974a5;
        this.branchEventSourceProvider = interfaceC83974a6;
        this.productFlavorFeatureConfigurationProvider = interfaceC83974a7;
        this.branchProvider = interfaceC83974a8;
        this.branchTrackingProvider = interfaceC83974a9;
        this.facebookAppEventsLoggerProvider = interfaceC83974a10;
        this.facebookTrackingProvider = interfaceC83974a11;
        this.pointOfSaleSourceProvider = interfaceC83974a12;
    }

    public static TrackingUtils_Factory create(InterfaceC83974a<Application> interfaceC83974a, InterfaceC83974a<PersistenceProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<NotifyTrackingInitialized> interfaceC83974a4, InterfaceC83974a<BranchProxy> interfaceC83974a5, InterfaceC83974a<BranchEventSource> interfaceC83974a6, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a7, InterfaceC83974a<C35122c> interfaceC83974a8, InterfaceC83974a<BranchTrackingProvider> interfaceC83974a9, InterfaceC83974a<C85472o> interfaceC83974a10, InterfaceC83974a<IFacebookTracking> interfaceC83974a11, InterfaceC83974a<PointOfSaleSource> interfaceC83974a12) {
        return new TrackingUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static TrackingUtils newInstance(Application application, PersistenceProvider persistenceProvider, StringSource stringSource, NotifyTrackingInitialized notifyTrackingInitialized, BranchProxy branchProxy, BranchEventSource branchEventSource, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, C35122c c35122c, BranchTrackingProvider branchTrackingProvider, C85472o c85472o, IFacebookTracking iFacebookTracking, PointOfSaleSource pointOfSaleSource) {
        return new TrackingUtils(application, persistenceProvider, stringSource, notifyTrackingInitialized, branchProxy, branchEventSource, baseFeatureConfigurationInterface, c35122c, branchTrackingProvider, c85472o, iFacebookTracking, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public TrackingUtils get() {
        return newInstance(this.appProvider.get(), this.defaultPrefsProvider.get(), this.stringProvider.get(), this.notifyTrackingInitializedProvider.get(), this.branchProxyProvider.get(), this.branchEventSourceProvider.get(), this.productFlavorFeatureConfigurationProvider.get(), this.branchProvider.get(), this.branchTrackingProvider.get(), this.facebookAppEventsLoggerProvider.get(), this.facebookTrackingProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
