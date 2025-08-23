package com.expedia;

import com.expedia.bookings.survey.SurveyAdapter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGTnLABTestEvaluator_Factory implements InterfaceC86007c<EGTnLABTestEvaluator> {
    private final InterfaceC83974a<TnLEvaluator> evaluatorProvider;
    private final InterfaceC83974a<InterfaceC84103o0> ioScopeProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> stateHolderProvider;
    private final InterfaceC83974a<SurveyAdapter> surveyAdapterProvider;

    public EGTnLABTestEvaluator_Factory(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<SurveyAdapter> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        this.stateHolderProvider = interfaceC83974a;
        this.evaluatorProvider = interfaceC83974a2;
        this.surveyAdapterProvider = interfaceC83974a3;
        this.ioScopeProvider = interfaceC83974a4;
    }

    public static EGTnLABTestEvaluator_Factory create(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<SurveyAdapter> interfaceC83974a3, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a4) {
        return new EGTnLABTestEvaluator_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static EGTnLABTestEvaluator newInstance(TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, TnLEvaluator tnLEvaluator, InterfaceC53109a<SurveyAdapter> interfaceC53109a, InterfaceC84103o0 interfaceC84103o0) {
        return new EGTnLABTestEvaluator(tnlSDKInitializationStateHolder, tnLEvaluator, interfaceC53109a, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public EGTnLABTestEvaluator get() {
        return newInstance(this.stateHolderProvider.get(), this.evaluatorProvider.get(), C86006b.m270108a(this.surveyAdapterProvider), this.ioScopeProvider.get());
    }
}
