package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PackagesCollectionCarouselBlockComposer_Factory implements InterfaceC86007c<PackagesCollectionCarouselBlockComposer> {

    public static final class InstanceHolder {
        private static final PackagesCollectionCarouselBlockComposer_Factory INSTANCE = new PackagesCollectionCarouselBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesCollectionCarouselBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesCollectionCarouselBlockComposer newInstance() {
        return new PackagesCollectionCarouselBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesCollectionCarouselBlockComposer get() {
        return newInstance();
    }
}
