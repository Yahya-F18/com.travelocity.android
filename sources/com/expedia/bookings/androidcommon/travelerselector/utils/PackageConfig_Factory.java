package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PackageConfig_Factory implements InterfaceC86007c<PackageConfig> {
    private final InterfaceC83974a<ConfigUtils> configUtilsProvider;
    private final InterfaceC83974a<PointOfSaleSource> posProvider;

    public PackageConfig_Factory(InterfaceC83974a<ConfigUtils> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.configUtilsProvider = interfaceC83974a;
        this.posProvider = interfaceC83974a2;
    }

    public static PackageConfig_Factory create(InterfaceC83974a<ConfigUtils> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new PackageConfig_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PackageConfig newInstance(ConfigUtils configUtils, PointOfSaleSource pointOfSaleSource) {
        return new PackageConfig(configUtils, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public PackageConfig get() {
        return newInstance(this.configUtilsProvider.get(), this.posProvider.get());
    }
}
