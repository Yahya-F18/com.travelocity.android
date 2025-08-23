package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LaunchRewardItemComposer_Factory implements InterfaceC86007c<LaunchRewardItemComposer> {

    public static final class InstanceHolder {
        private static final LaunchRewardItemComposer_Factory INSTANCE = new LaunchRewardItemComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static LaunchRewardItemComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LaunchRewardItemComposer newInstance() {
        return new LaunchRewardItemComposer();
    }

    @Override // xt3.InterfaceC83974a
    public LaunchRewardItemComposer get() {
        return newInstance();
    }
}
