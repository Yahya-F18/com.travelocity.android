package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ManagedBannerItemBlockComposer_Factory implements InterfaceC86007c<ManagedBannerItemBlockComposer> {

    public static final class InstanceHolder {
        private static final ManagedBannerItemBlockComposer_Factory INSTANCE = new ManagedBannerItemBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static ManagedBannerItemBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ManagedBannerItemBlockComposer newInstance() {
        return new ManagedBannerItemBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public ManagedBannerItemBlockComposer get() {
        return newInstance();
    }
}
