package com.expedia.bookings.growth.p077vm;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenshotDetectorImpl_Factory implements InterfaceC86007c<ScreenshotDetectorImpl> {

    public static final class InstanceHolder {
        private static final ScreenshotDetectorImpl_Factory INSTANCE = new ScreenshotDetectorImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ScreenshotDetectorImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScreenshotDetectorImpl newInstance() {
        return new ScreenshotDetectorImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ScreenshotDetectorImpl get() {
        return newInstance();
    }
}
