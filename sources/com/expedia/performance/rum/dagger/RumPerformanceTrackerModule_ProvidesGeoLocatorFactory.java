package com.expedia.performance.rum.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.rum.utils.GeoLocator;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RumPerformanceTrackerModule_ProvidesGeoLocatorFactory implements InterfaceC86007c<GeoLocator> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public RumPerformanceTrackerModule_ProvidesGeoLocatorFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<LocationProvider> interfaceC83974a4, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a5) {
        this.contextProvider = interfaceC83974a;
        this.coroutineDispatcherProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.locationProvider = interfaceC83974a4;
        this.permissionsCheckSourceProvider = interfaceC83974a5;
    }

    public static RumPerformanceTrackerModule_ProvidesGeoLocatorFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<LocationProvider> interfaceC83974a4, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a5) {
        return new RumPerformanceTrackerModule_ProvidesGeoLocatorFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static GeoLocator providesGeoLocator(Context context, AbstractC84087k0 abstractC84087k0, InterfaceC53109a<TnLEvaluator> interfaceC53109a, LocationProvider locationProvider, PermissionsCheckSource permissionsCheckSource) {
        return (GeoLocator) C86010f.m270122e(RumPerformanceTrackerModule.INSTANCE.providesGeoLocator(context, abstractC84087k0, interfaceC53109a, locationProvider, permissionsCheckSource));
    }

    @Override // xt3.InterfaceC83974a
    public GeoLocator get() {
        return providesGeoLocator(this.contextProvider.get(), this.coroutineDispatcherProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), this.locationProvider.get(), this.permissionsCheckSourceProvider.get());
    }
}
