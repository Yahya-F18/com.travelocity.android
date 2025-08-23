package com.expedia.hotels.infosite.details.fullScreenGallery.repository;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FullScreenGalleryRepositoryImpl_Factory implements InterfaceC86007c<FullScreenGalleryRepositoryImpl> {

    public static final class InstanceHolder {
        private static final FullScreenGalleryRepositoryImpl_Factory INSTANCE = new FullScreenGalleryRepositoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FullScreenGalleryRepositoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FullScreenGalleryRepositoryImpl newInstance() {
        return new FullScreenGalleryRepositoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public FullScreenGalleryRepositoryImpl get() {
        return newInstance();
    }
}
