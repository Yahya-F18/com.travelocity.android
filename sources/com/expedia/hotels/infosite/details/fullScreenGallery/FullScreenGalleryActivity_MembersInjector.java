package com.expedia.hotels.infosite.details.fullScreenGallery;

import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FullScreenGalleryActivity_MembersInjector implements InterfaceC53110b<FullScreenGalleryActivity> {
    private final InterfaceC83974a<FullScreenGalleryViewModelFactory> factoryProvider;

    public FullScreenGalleryActivity_MembersInjector(InterfaceC83974a<FullScreenGalleryViewModelFactory> interfaceC83974a) {
        this.factoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<FullScreenGalleryActivity> create(InterfaceC83974a<FullScreenGalleryViewModelFactory> interfaceC83974a) {
        return new FullScreenGalleryActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectFactory(FullScreenGalleryActivity fullScreenGalleryActivity, FullScreenGalleryViewModelFactory fullScreenGalleryViewModelFactory) {
        fullScreenGalleryActivity.factory = fullScreenGalleryViewModelFactory;
    }

    public void injectMembers(FullScreenGalleryActivity fullScreenGalleryActivity) {
        injectFactory(fullScreenGalleryActivity, this.factoryProvider.get());
    }
}
