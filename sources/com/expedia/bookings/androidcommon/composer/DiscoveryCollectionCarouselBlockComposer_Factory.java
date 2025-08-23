package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DiscoveryCollectionCarouselBlockComposer_Factory implements InterfaceC86007c<DiscoveryCollectionCarouselBlockComposer> {

    public static final class InstanceHolder {
        private static final DiscoveryCollectionCarouselBlockComposer_Factory INSTANCE = new DiscoveryCollectionCarouselBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static DiscoveryCollectionCarouselBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DiscoveryCollectionCarouselBlockComposer newInstance() {
        return new DiscoveryCollectionCarouselBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public DiscoveryCollectionCarouselBlockComposer get() {
        return newInstance();
    }
}
