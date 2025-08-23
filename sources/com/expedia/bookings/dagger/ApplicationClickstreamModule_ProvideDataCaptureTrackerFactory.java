package com.expedia.bookings.dagger;

import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideDataCaptureTrackerFactory implements InterfaceC86007c<DataCaptureTracker> {
    private final InterfaceC83974a<ClickstreamComponent> clickStreamProvider;
    private final ApplicationClickstreamModule module;

    public ApplicationClickstreamModule_ProvideDataCaptureTrackerFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.clickStreamProvider = interfaceC83974a;
    }

    public static ApplicationClickstreamModule_ProvideDataCaptureTrackerFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        return new ApplicationClickstreamModule_ProvideDataCaptureTrackerFactory(applicationClickstreamModule, interfaceC83974a);
    }

    public static DataCaptureTracker provideDataCaptureTracker(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamComponent clickstreamComponent) {
        return (DataCaptureTracker) C86010f.m270122e(applicationClickstreamModule.provideDataCaptureTracker(clickstreamComponent));
    }

    @Override // xt3.InterfaceC83974a
    public DataCaptureTracker get() {
        return provideDataCaptureTracker(this.module, this.clickStreamProvider.get());
    }
}
