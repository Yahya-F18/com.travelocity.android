package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FlightsCollectionCarouselBlockComposer_Factory implements InterfaceC86007c<FlightsCollectionCarouselBlockComposer> {

    public static final class InstanceHolder {
        private static final FlightsCollectionCarouselBlockComposer_Factory INSTANCE = new FlightsCollectionCarouselBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static FlightsCollectionCarouselBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FlightsCollectionCarouselBlockComposer newInstance() {
        return new FlightsCollectionCarouselBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCollectionCarouselBlockComposer get() {
        return newInstance();
    }
}
