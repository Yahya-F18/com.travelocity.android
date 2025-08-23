package com.expedia.bookings.dagger.tags;

import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.tags.ScreenShotDetectorModule_ProvidesScreenshotSharingProviderFactory */
/* loaded from: classes4.dex */
public final class C11075xca6b87dc implements InterfaceC86007c<ScreenshotSharingProviderConfirmation> {
    private final InterfaceC83974a<ScreenshotSharingProviderConfirmationImpl> implProvider;
    private final ScreenShotDetectorModule module;

    public C11075xca6b87dc(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ScreenshotSharingProviderConfirmationImpl> interfaceC83974a) {
        this.module = screenShotDetectorModule;
        this.implProvider = interfaceC83974a;
    }

    public static C11075xca6b87dc create(ScreenShotDetectorModule screenShotDetectorModule, InterfaceC83974a<ScreenshotSharingProviderConfirmationImpl> interfaceC83974a) {
        return new C11075xca6b87dc(screenShotDetectorModule, interfaceC83974a);
    }

    public static ScreenshotSharingProviderConfirmation providesScreenshotSharingProvider(ScreenShotDetectorModule screenShotDetectorModule, ScreenshotSharingProviderConfirmationImpl screenshotSharingProviderConfirmationImpl) {
        return (ScreenshotSharingProviderConfirmation) C86010f.m270122e(screenShotDetectorModule.providesScreenshotSharingProvider(screenshotSharingProviderConfirmationImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ScreenshotSharingProviderConfirmation get() {
        return providesScreenshotSharingProvider(this.module, this.implProvider.get());
    }
}
