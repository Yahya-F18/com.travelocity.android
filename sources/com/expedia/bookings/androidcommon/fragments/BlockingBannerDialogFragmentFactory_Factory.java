package com.expedia.bookings.androidcommon.fragments;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BlockingBannerDialogFragmentFactory_Factory implements InterfaceC86007c<BlockingBannerDialogFragmentFactory> {

    public static final class InstanceHolder {
        private static final BlockingBannerDialogFragmentFactory_Factory INSTANCE = new BlockingBannerDialogFragmentFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static BlockingBannerDialogFragmentFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BlockingBannerDialogFragmentFactory newInstance() {
        return new BlockingBannerDialogFragmentFactory();
    }

    @Override // xt3.InterfaceC83974a
    public BlockingBannerDialogFragmentFactory get() {
        return newInstance();
    }
}
