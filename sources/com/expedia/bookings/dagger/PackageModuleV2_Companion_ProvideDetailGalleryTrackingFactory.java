package com.expedia.bookings.dagger;

import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideDetailGalleryTrackingFactory implements InterfaceC86007c<DetailGalleryTracking> {
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;

    public PackageModuleV2_Companion_ProvideDetailGalleryTrackingFactory(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        this.hotelTrackingProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvideDetailGalleryTrackingFactory create(InterfaceC83974a<HotelTracking> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvideDetailGalleryTrackingFactory(interfaceC83974a);
    }

    public static DetailGalleryTracking provideDetailGalleryTracking(HotelTracking hotelTracking) {
        return (DetailGalleryTracking) C86010f.m270122e(PackageModuleV2.INSTANCE.provideDetailGalleryTracking(hotelTracking));
    }

    @Override // xt3.InterfaceC83974a
    public DetailGalleryTracking get() {
        return provideDetailGalleryTracking(this.hotelTrackingProvider.get());
    }
}
