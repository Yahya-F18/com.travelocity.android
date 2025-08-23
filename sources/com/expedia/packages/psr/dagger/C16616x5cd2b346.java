package com.expedia.packages.psr.dagger;

import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.hotels.PackagesHotelInfoSiteWidgetManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideInfoSiteWidgetManager$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16616x5cd2b346 implements InterfaceC86007c<InfoSiteWidgetManager> {
    private final InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16616x5cd2b346(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16616x5cd2b346 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesHotelInfoSiteWidgetManager> interfaceC83974a) {
        return new C16616x5cd2b346(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static InfoSiteWidgetManager provideInfoSiteWidgetManager$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManager) {
        return (InfoSiteWidgetManager) C86010f.m270122e(packagesSearchResultsFragmentModule.provideInfoSiteWidgetManager$packages_release(packagesHotelInfoSiteWidgetManager));
    }

    @Override // xt3.InterfaceC83974a
    public InfoSiteWidgetManager get() {
        return provideInfoSiteWidgetManager$packages_release(this.module, this.implProvider.get());
    }
}
