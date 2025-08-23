package com.expedia.bookings.androidcommon.startup;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppStartupStateTrackerImpl_Factory implements InterfaceC86007c<AppStartupStateTrackerImpl> {

    public static final class InstanceHolder {
        private static final AppStartupStateTrackerImpl_Factory INSTANCE = new AppStartupStateTrackerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static AppStartupStateTrackerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppStartupStateTrackerImpl newInstance() {
        return new AppStartupStateTrackerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public AppStartupStateTrackerImpl get() {
        return newInstance();
    }
}
