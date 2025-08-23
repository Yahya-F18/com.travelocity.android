package com.expedia.bookings.launch.displaylogic;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HomeScreenTrackNameProviderImpl_Factory implements InterfaceC86007c<HomeScreenTrackNameProviderImpl> {

    public static final class InstanceHolder {
        private static final HomeScreenTrackNameProviderImpl_Factory INSTANCE = new HomeScreenTrackNameProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HomeScreenTrackNameProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HomeScreenTrackNameProviderImpl newInstance() {
        return new HomeScreenTrackNameProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public HomeScreenTrackNameProviderImpl get() {
        return newInstance();
    }
}
