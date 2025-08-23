package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.startup.AppStartupTimeRecorder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvidesAppStartupTimeRecorderFactory implements InterfaceC86007c<AppStartupTimeRecorder> {

    public static final class InstanceHolder {
        private static final AndroidCommonHelperModule_ProvidesAppStartupTimeRecorderFactory INSTANCE = new AndroidCommonHelperModule_ProvidesAppStartupTimeRecorderFactory();

        private InstanceHolder() {
        }
    }

    public static AndroidCommonHelperModule_ProvidesAppStartupTimeRecorderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppStartupTimeRecorder providesAppStartupTimeRecorder() {
        return (AppStartupTimeRecorder) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providesAppStartupTimeRecorder());
    }

    @Override // xt3.InterfaceC83974a
    public AppStartupTimeRecorder get() {
        return providesAppStartupTimeRecorder();
    }
}
