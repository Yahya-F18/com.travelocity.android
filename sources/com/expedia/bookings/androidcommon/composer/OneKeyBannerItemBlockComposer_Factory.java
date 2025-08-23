package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OneKeyBannerItemBlockComposer_Factory implements InterfaceC86007c<OneKeyBannerItemBlockComposer> {

    public static final class InstanceHolder {
        private static final OneKeyBannerItemBlockComposer_Factory INSTANCE = new OneKeyBannerItemBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static OneKeyBannerItemBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OneKeyBannerItemBlockComposer newInstance() {
        return new OneKeyBannerItemBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyBannerItemBlockComposer get() {
        return newInstance();
    }
}
