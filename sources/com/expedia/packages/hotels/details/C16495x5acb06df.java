package com.expedia.packages.hotels.details;

import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepositoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideFullScreenGalleryRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16495x5acb06df implements InterfaceC86007c<FullScreenGalleryRepository> {
    private final InterfaceC83974a<FullScreenGalleryRepositoryImpl> implProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16495x5acb06df(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<FullScreenGalleryRepositoryImpl> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16495x5acb06df create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<FullScreenGalleryRepositoryImpl> interfaceC83974a) {
        return new C16495x5acb06df(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static FullScreenGalleryRepository provideFullScreenGalleryRepository(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, FullScreenGalleryRepositoryImpl fullScreenGalleryRepositoryImpl) {
        return (FullScreenGalleryRepository) C86010f.m270122e(packagesHotelDetailFragmentModule.provideFullScreenGalleryRepository(fullScreenGalleryRepositoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FullScreenGalleryRepository get() {
        return provideFullScreenGalleryRepository(this.module, this.implProvider.get());
    }
}
