package com.expedia.packages.udp.dagger;

import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvideInfoSiteWidgetManager$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16967x22f8dc83 implements InterfaceC86007c<InfoSiteWidgetManager> {
    private final InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> implProvider;
    private final PackagesUDPModule module;

    public C16967x22f8dc83(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16967x22f8dc83 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        return new C16967x22f8dc83(packagesUDPModule, interfaceC83974a);
    }

    public static InfoSiteWidgetManager provideInfoSiteWidgetManager$packages_release(PackagesUDPModule packagesUDPModule, PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManager) {
        return (InfoSiteWidgetManager) C86010f.m270122e(packagesUDPModule.provideInfoSiteWidgetManager$packages_release(packagesHotelInfoSiteWidgetManager));
    }

    @Override // xt3.InterfaceC83974a
    public InfoSiteWidgetManager get() {
        return provideInfoSiteWidgetManager$packages_release(this.module, this.implProvider.get());
    }
}
