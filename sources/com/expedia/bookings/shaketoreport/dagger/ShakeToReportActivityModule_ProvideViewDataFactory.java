package com.expedia.bookings.shaketoreport.dagger;

import com.expedia.bookings.shaketoreport.view.ShakeToReportViewData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportActivityModule_ProvideViewDataFactory implements InterfaceC86007c<ShakeToReportViewData> {
    private final ShakeToReportActivityModule module;

    public ShakeToReportActivityModule_ProvideViewDataFactory(ShakeToReportActivityModule shakeToReportActivityModule) {
        this.module = shakeToReportActivityModule;
    }

    public static ShakeToReportActivityModule_ProvideViewDataFactory create(ShakeToReportActivityModule shakeToReportActivityModule) {
        return new ShakeToReportActivityModule_ProvideViewDataFactory(shakeToReportActivityModule);
    }

    public static ShakeToReportViewData provideViewData(ShakeToReportActivityModule shakeToReportActivityModule) {
        return (ShakeToReportViewData) C86010f.m270122e(shakeToReportActivityModule.provideViewData());
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportViewData get() {
        return provideViewData(this.module);
    }
}
