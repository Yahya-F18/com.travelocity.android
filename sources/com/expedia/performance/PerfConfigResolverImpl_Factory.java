package com.expedia.performance;

import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import kotlin.random.Random;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PerfConfigResolverImpl_Factory implements InterfaceC86007c<PerfConfigResolverImpl> {
    private final InterfaceC83974a<ProcessImportanceProvider> processImportanceProvider;
    private final InterfaceC83974a<Random> randProvider;

    public PerfConfigResolverImpl_Factory(InterfaceC83974a<Random> interfaceC83974a, InterfaceC83974a<ProcessImportanceProvider> interfaceC83974a2) {
        this.randProvider = interfaceC83974a;
        this.processImportanceProvider = interfaceC83974a2;
    }

    public static PerfConfigResolverImpl_Factory create(InterfaceC83974a<Random> interfaceC83974a, InterfaceC83974a<ProcessImportanceProvider> interfaceC83974a2) {
        return new PerfConfigResolverImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PerfConfigResolverImpl newInstance(Random random, ProcessImportanceProvider processImportanceProvider) {
        return new PerfConfigResolverImpl(random, processImportanceProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PerfConfigResolverImpl get() {
        return newInstance(this.randProvider.get(), this.processImportanceProvider.get());
    }
}
