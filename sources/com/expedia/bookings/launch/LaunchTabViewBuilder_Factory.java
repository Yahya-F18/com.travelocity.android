package com.expedia.bookings.launch;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchTabViewBuilder_Factory implements InterfaceC86007c<LaunchTabViewBuilder> {

    public static final class InstanceHolder {
        private static final LaunchTabViewBuilder_Factory INSTANCE = new LaunchTabViewBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static LaunchTabViewBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LaunchTabViewBuilder newInstance() {
        return new LaunchTabViewBuilder();
    }

    @Override // xt3.InterfaceC83974a
    public LaunchTabViewBuilder get() {
        return newInstance();
    }
}
