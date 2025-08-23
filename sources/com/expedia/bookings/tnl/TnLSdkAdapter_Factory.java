package com.expedia.bookings.tnl;

import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.mobile.egtnl.bucket.android.ExperimentApplication;
import com.expedia.mobile.egtnl.bucket.android.InitializationCallback;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TnLSdkAdapter_Factory implements InterfaceC86007c<TnLSdkAdapter> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EvaluationContextProvider> evaluationContextProvider;
    private final InterfaceC83974a<ExperimentApplication> experimentApplicationProvider;
    private final InterfaceC83974a<ExperimentOverridesCacher> experimentOverridesCacherProvider;
    private final InterfaceC83974a<ExperimentsProvider> experimentsProvider;
    private final InterfaceC83974a<InitializationCallback> initializationCallbackProvider;
    private final InterfaceC83974a<TnLExperimentCache> tnLExperimentCacheProvider;

    public TnLSdkAdapter_Factory(InterfaceC83974a<ExperimentsProvider> interfaceC83974a, InterfaceC83974a<InitializationCallback> interfaceC83974a2, InterfaceC83974a<EvaluationContextProvider> interfaceC83974a3, InterfaceC83974a<ExperimentOverridesCacher> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5, InterfaceC83974a<ExperimentApplication> interfaceC83974a6, InterfaceC83974a<TnLExperimentCache> interfaceC83974a7) {
        this.experimentsProvider = interfaceC83974a;
        this.initializationCallbackProvider = interfaceC83974a2;
        this.evaluationContextProvider = interfaceC83974a3;
        this.experimentOverridesCacherProvider = interfaceC83974a4;
        this.dateTimeSourceProvider = interfaceC83974a5;
        this.experimentApplicationProvider = interfaceC83974a6;
        this.tnLExperimentCacheProvider = interfaceC83974a7;
    }

    public static TnLSdkAdapter_Factory create(InterfaceC83974a<ExperimentsProvider> interfaceC83974a, InterfaceC83974a<InitializationCallback> interfaceC83974a2, InterfaceC83974a<EvaluationContextProvider> interfaceC83974a3, InterfaceC83974a<ExperimentOverridesCacher> interfaceC83974a4, InterfaceC83974a<DateTimeSource> interfaceC83974a5, InterfaceC83974a<ExperimentApplication> interfaceC83974a6, InterfaceC83974a<TnLExperimentCache> interfaceC83974a7) {
        return new TnLSdkAdapter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static TnLSdkAdapter newInstance(ExperimentsProvider experimentsProvider, InitializationCallback initializationCallback, EvaluationContextProvider evaluationContextProvider, ExperimentOverridesCacher experimentOverridesCacher, DateTimeSource dateTimeSource, InterfaceC83974a<ExperimentApplication> interfaceC83974a, TnLExperimentCache tnLExperimentCache) {
        return new TnLSdkAdapter(experimentsProvider, initializationCallback, evaluationContextProvider, experimentOverridesCacher, dateTimeSource, interfaceC83974a, tnLExperimentCache);
    }

    @Override // xt3.InterfaceC83974a
    public TnLSdkAdapter get() {
        return newInstance(this.experimentsProvider.get(), this.initializationCallbackProvider.get(), this.evaluationContextProvider.get(), this.experimentOverridesCacherProvider.get(), this.dateTimeSourceProvider.get(), this.experimentApplicationProvider, this.tnLExperimentCacheProvider.get());
    }
}
