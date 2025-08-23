package com.expedia.performance.rum.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GeoLocator_Factory implements InterfaceC86007c<GeoLocator> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public GeoLocator_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<LocationProvider> interfaceC83974a4, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a5) {
        this.contextProvider = interfaceC83974a;
        this.coroutineDispatcherProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.locationProvider = interfaceC83974a4;
        this.permissionsCheckSourceProvider = interfaceC83974a5;
    }

    public static GeoLocator_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<LocationProvider> interfaceC83974a4, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a5) {
        return new GeoLocator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static GeoLocator newInstance(Context context, AbstractC84087k0 abstractC84087k0, InterfaceC53109a<TnLEvaluator> interfaceC53109a, LocationProvider locationProvider, PermissionsCheckSource permissionsCheckSource) {
        return new GeoLocator(context, abstractC84087k0, interfaceC53109a, locationProvider, permissionsCheckSource);
    }

    @Override // xt3.InterfaceC83974a
    public GeoLocator get() {
        return newInstance(this.contextProvider.get(), this.coroutineDispatcherProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), this.locationProvider.get(), this.permissionsCheckSourceProvider.get());
    }
}
