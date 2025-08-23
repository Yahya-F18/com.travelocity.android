package com.expedia.bookings.launch.template;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TemplateOrderingUseCase_Factory implements InterfaceC86007c<TemplateOrderingUseCase> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TemplateRepo> templateRepoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TemplateOrderingUseCase_Factory(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.templateRepoProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static TemplateOrderingUseCase_Factory create(InterfaceC83974a<TemplateRepo> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new TemplateOrderingUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TemplateOrderingUseCase newInstance(TemplateRepo templateRepo, BuildConfigProvider buildConfigProvider, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return new TemplateOrderingUseCase(templateRepo, buildConfigProvider, systemEventLogger, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TemplateOrderingUseCase get() {
        return newInstance(this.templateRepoProvider.get(), this.buildConfigProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
