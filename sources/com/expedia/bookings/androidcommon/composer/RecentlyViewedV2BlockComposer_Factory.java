package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RecentlyViewedV2BlockComposer_Factory implements InterfaceC86007c<RecentlyViewedV2BlockComposer> {

    public static final class InstanceHolder {
        private static final RecentlyViewedV2BlockComposer_Factory INSTANCE = new RecentlyViewedV2BlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static RecentlyViewedV2BlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecentlyViewedV2BlockComposer newInstance() {
        return new RecentlyViewedV2BlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public RecentlyViewedV2BlockComposer get() {
        return newInstance();
    }
}
