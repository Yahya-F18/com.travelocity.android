package com.expedia.bookings.dagger;

import androidx.work.AbstractC4942j0;
import p610t4.C71609a;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WorkManagerModule_ProvideWorkerFactoryFactory implements InterfaceC86007c<AbstractC4942j0> {
    private final InterfaceC83974a<C71609a> implProvider;

    public WorkManagerModule_ProvideWorkerFactoryFactory(InterfaceC83974a<C71609a> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static WorkManagerModule_ProvideWorkerFactoryFactory create(InterfaceC83974a<C71609a> interfaceC83974a) {
        return new WorkManagerModule_ProvideWorkerFactoryFactory(interfaceC83974a);
    }

    public static AbstractC4942j0 provideWorkerFactory(C71609a c71609a) {
        return (AbstractC4942j0) C86010f.m270122e(WorkManagerModule.INSTANCE.provideWorkerFactory(c71609a));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4942j0 get() {
        return provideWorkerFactory(this.implProvider.get());
    }
}
