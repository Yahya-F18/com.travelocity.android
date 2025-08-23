package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnLEvaluator;
import nk0.C55360g;
import xj0.InterfaceC83041d;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePrefetchCheckoutTemplateUseCaseFactory implements InterfaceC86007c<C55360g> {
    private final InterfaceC83974a<InterfaceC83041d> templateDataProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public AppModule_ProvidePrefetchCheckoutTemplateUseCaseFactory(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.templateDataProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static AppModule_ProvidePrefetchCheckoutTemplateUseCaseFactory create(InterfaceC83974a<InterfaceC83041d> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new AppModule_ProvidePrefetchCheckoutTemplateUseCaseFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static C55360g providePrefetchCheckoutTemplateUseCase(InterfaceC83041d interfaceC83041d, TnLEvaluator tnLEvaluator) {
        return (C55360g) C86010f.m270122e(AppModule.INSTANCE.providePrefetchCheckoutTemplateUseCase(interfaceC83041d, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public C55360g get() {
        return providePrefetchCheckoutTemplateUseCase(this.templateDataProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
