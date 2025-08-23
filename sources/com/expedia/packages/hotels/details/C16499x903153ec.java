package com.expedia.packages.hotels.details;

import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideInfoSiteWidgetManagerFactory */
/* loaded from: classes6.dex */
public final class C16499x903153ec implements InterfaceC86007c<InfoSiteWidgetManager> {
    private final InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16499x903153ec(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.infoSiteWidgetManagerProvider = interfaceC83974a;
    }

    public static C16499x903153ec create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        return new C16499x903153ec(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static InfoSiteWidgetManager provideInfoSiteWidgetManager(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManager) {
        return (InfoSiteWidgetManager) C86010f.m270122e(packagesHotelDetailFragmentModule.provideInfoSiteWidgetManager(packagesHotelInfoSiteWidgetManager));
    }

    @Override // xt3.InterfaceC83974a
    public InfoSiteWidgetManager get() {
        return provideInfoSiteWidgetManager(this.module, this.infoSiteWidgetManagerProvider.get());
    }
}
