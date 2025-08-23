package com.expedia.bookings.shaketoreport.dagger;

import android.content.Context;
import com.expedia.bookings.shaketoreport.FeatureEnabledController;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.shaketoreport.dagger.ShakeToReportSingletonModule_ProvideFeatureEnabledControllerFactory */
/* loaded from: classes5.dex */
public final class C12603x5ffe50bf implements InterfaceC86007c<FeatureEnabledController> {
    private final InterfaceC83974a<Context> contextProvider;
    private final ShakeToReportSingletonModule module;

    public C12603x5ffe50bf(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = shakeToReportSingletonModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C12603x5ffe50bf create(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C12603x5ffe50bf(shakeToReportSingletonModule, interfaceC83974a);
    }

    public static FeatureEnabledController provideFeatureEnabledController(ShakeToReportSingletonModule shakeToReportSingletonModule, Context context) {
        return (FeatureEnabledController) C86010f.m270122e(shakeToReportSingletonModule.provideFeatureEnabledController(context));
    }

    @Override // xt3.InterfaceC83974a
    public FeatureEnabledController get() {
        return provideFeatureEnabledController(this.module, this.contextProvider.get());
    }
}
