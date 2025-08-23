package com.expedia.packages.hotels;

import com.expedia.packages.statemanagers.PackagesErrorDetails;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class PackagesHotelInfoSiteWidgetManager_MembersInjector implements InterfaceC53110b<PackagesHotelInfoSiteWidgetManager> {
    private final InterfaceC83974a<PackagesErrorDetails> packagesErrorDetailsProvider;

    public PackagesHotelInfoSiteWidgetManager_MembersInjector(InterfaceC83974a<PackagesErrorDetails> interfaceC83974a) {
        this.packagesErrorDetailsProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<PackagesHotelInfoSiteWidgetManager> create(InterfaceC83974a<PackagesErrorDetails> interfaceC83974a) {
        return new PackagesHotelInfoSiteWidgetManager_MembersInjector(interfaceC83974a);
    }

    public static void injectPackagesErrorDetails(PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManager, PackagesErrorDetails packagesErrorDetails) {
        packagesHotelInfoSiteWidgetManager.packagesErrorDetails = packagesErrorDetails;
    }

    public void injectMembers(PackagesHotelInfoSiteWidgetManager packagesHotelInfoSiteWidgetManager) {
        injectPackagesErrorDetails(packagesHotelInfoSiteWidgetManager, this.packagesErrorDetailsProvider.get());
    }
}
