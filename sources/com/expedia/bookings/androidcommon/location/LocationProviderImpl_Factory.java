package com.expedia.bookings.androidcommon.location;

import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.google.android.gms.location.FusedLocationProviderClient;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LocationProviderImpl_Factory implements InterfaceC86007c<LocationProviderImpl> {
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<FusedLocationProviderClient> locationClientProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;

    public LocationProviderImpl_Factory(InterfaceC83974a<FusedLocationProviderClient> interfaceC83974a, InterfaceC83974a<CoroutineContext> interfaceC83974a2, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a3) {
        this.locationClientProvider = interfaceC83974a;
        this.coroutineContextProvider = interfaceC83974a2;
        this.permissionsCheckSourceProvider = interfaceC83974a3;
    }

    public static LocationProviderImpl_Factory create(InterfaceC83974a<FusedLocationProviderClient> interfaceC83974a, InterfaceC83974a<CoroutineContext> interfaceC83974a2, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a3) {
        return new LocationProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LocationProviderImpl newInstance(FusedLocationProviderClient fusedLocationProviderClient, CoroutineContext coroutineContext, PermissionsCheckSource permissionsCheckSource) {
        return new LocationProviderImpl(fusedLocationProviderClient, coroutineContext, permissionsCheckSource);
    }

    @Override // xt3.InterfaceC83974a
    public LocationProviderImpl get() {
        return newInstance(this.locationClientProvider.get(), this.coroutineContextProvider.get(), this.permissionsCheckSourceProvider.get());
    }
}
