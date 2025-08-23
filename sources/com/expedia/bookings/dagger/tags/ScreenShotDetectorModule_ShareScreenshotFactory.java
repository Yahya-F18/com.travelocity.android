package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import com.expedia.bookings.growth.utils.ShareScreenshotImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenShotDetectorModule_ShareScreenshotFactory implements InterfaceC86007c<ShareScreenshot> {
    private final InterfaceC83974a<ShareScreenshotImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public ScreenShotDetectorModule_ShareScreenshotFactory(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ShareScreenshotImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static ScreenShotDetectorModule_ShareScreenshotFactory create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ShareScreenshotImpl> interfaceC83974a) {
        return new ScreenShotDetectorModule_ShareScreenshotFactory(screenShotDetectorModule, interfaceC83974a);
    }

    public static ShareScreenshot shareScreenshot(ScreenShotDetectorModule screenShotDetectorModule, ShareScreenshotImpl shareScreenshotImpl) {
        return (ShareScreenshot) C86010f.m270122e(screenShotDetectorModule.shareScreenshot(shareScreenshotImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ShareScreenshot get() {
        return shareScreenshot(this.module, this.implProvider.get());
    }
}
