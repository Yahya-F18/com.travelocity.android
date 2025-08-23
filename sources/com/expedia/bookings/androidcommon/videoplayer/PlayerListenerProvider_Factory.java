package com.expedia.bookings.androidcommon.videoplayer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PlayerListenerProvider_Factory implements InterfaceC86007c<PlayerListenerProvider> {

    public static final class InstanceHolder {
        private static final PlayerListenerProvider_Factory INSTANCE = new PlayerListenerProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PlayerListenerProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PlayerListenerProvider newInstance() {
        return new PlayerListenerProvider();
    }

    @Override // xt3.InterfaceC83974a
    public PlayerListenerProvider get() {
        return newInstance();
    }
}
