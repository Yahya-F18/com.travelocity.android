package com.expedia.bookings.androidcommon.socialshare.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ScreenshotUtil_Factory implements InterfaceC86007c<ScreenshotUtil> {

    public static final class InstanceHolder {
        private static final ScreenshotUtil_Factory INSTANCE = new ScreenshotUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static ScreenshotUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScreenshotUtil newInstance() {
        return new ScreenshotUtil();
    }

    @Override // xt3.InterfaceC83974a
    public ScreenshotUtil get() {
        return newInstance();
    }
}
