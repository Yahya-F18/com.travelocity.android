package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ReferFriendCardItemBlockComposer_Factory implements InterfaceC86007c<ReferFriendCardItemBlockComposer> {

    public static final class InstanceHolder {
        private static final ReferFriendCardItemBlockComposer_Factory INSTANCE = new ReferFriendCardItemBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static ReferFriendCardItemBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReferFriendCardItemBlockComposer newInstance() {
        return new ReferFriendCardItemBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendCardItemBlockComposer get() {
        return newInstance();
    }
}
