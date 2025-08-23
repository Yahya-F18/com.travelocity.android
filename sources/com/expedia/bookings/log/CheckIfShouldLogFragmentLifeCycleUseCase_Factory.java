package com.expedia.bookings.log;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tnl.TnlSDKInitializationStateHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CheckIfShouldLogFragmentLifeCycleUseCase_Factory implements InterfaceC86007c<CheckIfShouldLogFragmentLifeCycleUseCase> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TnlSDKInitializationStateHolder> tnlSDKInitializationStateHolderProvider;

    public CheckIfShouldLogFragmentLifeCycleUseCase_Factory(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.tnlSDKInitializationStateHolderProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static CheckIfShouldLogFragmentLifeCycleUseCase_Factory create(InterfaceC83974a<TnlSDKInitializationStateHolder> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new CheckIfShouldLogFragmentLifeCycleUseCase_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CheckIfShouldLogFragmentLifeCycleUseCase newInstance(TnlSDKInitializationStateHolder tnlSDKInitializationStateHolder, TnLEvaluator tnLEvaluator) {
        return new CheckIfShouldLogFragmentLifeCycleUseCase(tnlSDKInitializationStateHolder, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CheckIfShouldLogFragmentLifeCycleUseCase get() {
        return newInstance(this.tnlSDKInitializationStateHolderProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
