package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_ScreenshotDetectorFactory implements InterfaceC86007c<ScreenshotDetector> {
    private final InterfaceC83974a<ScreenshotDetectorImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_ScreenshotDetectorFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ScreenshotDetectorImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_ScreenshotDetectorFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ScreenshotDetectorImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_ScreenshotDetectorFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static ScreenshotDetector screenshotDetector(ScreenShotDetectorModule screenShotDetectorModule, ScreenshotDetectorImpl screenshotDetectorImpl) {
        return (ScreenshotDetector) C86010f.m270122e(screenShotDetectorModule.screenshotDetector(screenshotDetectorImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ScreenshotDetector get() {
        return screenshotDetector(this.module, this.implProvider.get());
    }
}
