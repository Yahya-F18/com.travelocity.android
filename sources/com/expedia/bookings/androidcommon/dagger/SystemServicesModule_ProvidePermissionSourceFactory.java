package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvidePermissionSourceFactory implements InterfaceC86007c<PermissionsCheckSource> {
    private final InterfaceC83974a<PermissionsCheckProvider> implProvider;

    public SystemServicesModule_ProvidePermissionSourceFactory(InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvidePermissionSourceFactory create(InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a) {
        return new SystemServicesModule_ProvidePermissionSourceFactory(interfaceC83974a);
    }

    public static PermissionsCheckSource providePermissionSource(PermissionsCheckProvider permissionsCheckProvider) {
        return (PermissionsCheckSource) C86010f.m270122e(SystemServicesModule.INSTANCE.providePermissionSource(permissionsCheckProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PermissionsCheckSource get() {
        return providePermissionSource(this.implProvider.get());
    }
}
