package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvidesStartupInfoTrackerFactory implements InterfaceC86007c<EntryPointTracker> {

    public static final class InstanceHolder {
        private static final AndroidCommonHelperModule_ProvidesStartupInfoTrackerFactory INSTANCE = new AndroidCommonHelperModule_ProvidesStartupInfoTrackerFactory();

        private InstanceHolder() {
        }
    }

    public static AndroidCommonHelperModule_ProvidesStartupInfoTrackerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EntryPointTracker providesStartupInfoTracker() {
        return (EntryPointTracker) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providesStartupInfoTracker());
    }

    @Override // xt3.InterfaceC83974a
    public EntryPointTracker get() {
        return providesStartupInfoTracker();
    }
}
