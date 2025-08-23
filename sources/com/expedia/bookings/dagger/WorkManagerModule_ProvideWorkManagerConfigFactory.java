package com.expedia.bookings.dagger;

import androidx.work.AbstractC4942j0;
import androidx.work.C4894c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WorkManagerModule_ProvideWorkManagerConfigFactory implements InterfaceC86007c<C4894c> {
    private final InterfaceC83974a<AbstractC4942j0> workerFactoryProvider;

    public WorkManagerModule_ProvideWorkManagerConfigFactory(InterfaceC83974a<AbstractC4942j0> interfaceC83974a) {
        this.workerFactoryProvider = interfaceC83974a;
    }

    public static WorkManagerModule_ProvideWorkManagerConfigFactory create(InterfaceC83974a<AbstractC4942j0> interfaceC83974a) {
        return new WorkManagerModule_ProvideWorkManagerConfigFactory(interfaceC83974a);
    }

    public static C4894c provideWorkManagerConfig(AbstractC4942j0 abstractC4942j0) {
        return (C4894c) C86010f.m270122e(WorkManagerModule.INSTANCE.provideWorkManagerConfig(abstractC4942j0));
    }

    @Override // xt3.InterfaceC83974a
    public C4894c get() {
        return provideWorkManagerConfig(this.workerFactoryProvider.get());
    }
}
