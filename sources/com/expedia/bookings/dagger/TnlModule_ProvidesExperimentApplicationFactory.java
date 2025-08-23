package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.mobile.egtnl.bucket.android.ExperimentApplication;
import com.p063eg.clickstream.DataCaptureTracker;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvidesExperimentApplicationFactory implements InterfaceC86007c<ExperimentApplication> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DataCaptureTracker> dataCaptureTrackerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<String> versionNameProvider;

    public TnlModule_ProvidesExperimentApplicationFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DataCaptureTracker> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.contextProvider = interfaceC83974a;
        this.dataCaptureTrackerProvider = interfaceC83974a2;
        this.versionNameProvider = interfaceC83974a3;
        this.endpointProviderInterfaceProvider = interfaceC83974a4;
    }

    public static TnlModule_ProvidesExperimentApplicationFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DataCaptureTracker> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new TnlModule_ProvidesExperimentApplicationFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ExperimentApplication providesExperimentApplication(Context context, DataCaptureTracker dataCaptureTracker, String str, EndpointProviderInterface endpointProviderInterface) {
        return (ExperimentApplication) C86010f.m270122e(TnlModule.INSTANCE.providesExperimentApplication(context, dataCaptureTracker, str, endpointProviderInterface));
    }

    @Override // xt3.InterfaceC83974a
    public ExperimentApplication get() {
        return providesExperimentApplication(this.contextProvider.get(), this.dataCaptureTrackerProvider.get(), this.versionNameProvider.get(), this.endpointProviderInterfaceProvider.get());
    }
}
