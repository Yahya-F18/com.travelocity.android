package com.expedia.bookings.tracking;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BlockingBannerTrackingImpl_Factory implements InterfaceC86007c<BlockingBannerTrackingImpl> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;

    public BlockingBannerTrackingImpl_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static BlockingBannerTrackingImpl_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new BlockingBannerTrackingImpl_Factory(interfaceC83974a);
    }

    public static BlockingBannerTrackingImpl newInstance(Tracker tracker) {
        return new BlockingBannerTrackingImpl(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public BlockingBannerTrackingImpl get() {
        return newInstance(this.clickstreamTrackerProvider.get());
    }
}
