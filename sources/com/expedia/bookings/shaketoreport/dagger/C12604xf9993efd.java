package com.expedia.bookings.shaketoreport.dagger;

import android.content.Context;
import com.expedia.bookings.shaketoreport.AccelerometerHelper;
import com.expedia.bookings.shaketoreport.FeatureEnabledController;
import com.expedia.bookings.shaketoreport.ShakeToReportController;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.shaketoreport.dagger.ShakeToReportSingletonModule_ProvideShakeToReportControllerFactory */
/* loaded from: classes5.dex */
public final class C12604xf9993efd implements InterfaceC86007c<ShakeToReportController> {
    private final InterfaceC83974a<AccelerometerHelper> accelerometerHelperProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<FeatureEnabledController> featureEnabledControllerProvider;
    private final ShakeToReportSingletonModule module;

    public C12604xf9993efd(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FeatureEnabledController> interfaceC83974a2, InterfaceC83974a<AccelerometerHelper> interfaceC83974a3) {
        this.module = shakeToReportSingletonModule;
        this.contextProvider = interfaceC83974a;
        this.featureEnabledControllerProvider = interfaceC83974a2;
        this.accelerometerHelperProvider = interfaceC83974a3;
    }

    public static C12604xf9993efd create(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FeatureEnabledController> interfaceC83974a2, InterfaceC83974a<AccelerometerHelper> interfaceC83974a3) {
        return new C12604xf9993efd(shakeToReportSingletonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ShakeToReportController provideShakeToReportController(ShakeToReportSingletonModule shakeToReportSingletonModule, Context context, FeatureEnabledController featureEnabledController, AccelerometerHelper accelerometerHelper) {
        return (ShakeToReportController) C86010f.m270122e(shakeToReportSingletonModule.provideShakeToReportController(context, featureEnabledController, accelerometerHelper));
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportController get() {
        return provideShakeToReportController(this.module, this.contextProvider.get(), this.featureEnabledControllerProvider.get(), this.accelerometerHelperProvider.get());
    }
}
