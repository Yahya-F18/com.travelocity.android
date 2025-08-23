package com.expedia.bookings.shaketoreport;

import android.hardware.SensorManager;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportController_Factory implements InterfaceC86007c<ShakeToReportController> {
    private final InterfaceC83974a<AccelerometerHelper> accelerometerHelperProvider;
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<FeatureEnabledController> featureEnabledControllerProvider;
    private final InterfaceC83974a<SensorManager> sensorManagerProvider;

    public ShakeToReportController_Factory(InterfaceC83974a<SensorManager> interfaceC83974a, InterfaceC83974a<FeatureEnabledController> interfaceC83974a2, InterfaceC83974a<AccelerometerHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        this.sensorManagerProvider = interfaceC83974a;
        this.featureEnabledControllerProvider = interfaceC83974a2;
        this.accelerometerHelperProvider = interfaceC83974a3;
        this.dispatcherProvider = interfaceC83974a4;
    }

    public static ShakeToReportController_Factory create(InterfaceC83974a<SensorManager> interfaceC83974a, InterfaceC83974a<FeatureEnabledController> interfaceC83974a2, InterfaceC83974a<AccelerometerHelper> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4) {
        return new ShakeToReportController_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ShakeToReportController newInstance(SensorManager sensorManager, FeatureEnabledController featureEnabledController, AccelerometerHelper accelerometerHelper, AbstractC84087k0 abstractC84087k0) {
        return new ShakeToReportController(sensorManager, featureEnabledController, accelerometerHelper, abstractC84087k0);
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportController get() {
        return newInstance(this.sensorManagerProvider.get(), this.featureEnabledControllerProvider.get(), this.accelerometerHelperProvider.get(), this.dispatcherProvider.get());
    }
}
