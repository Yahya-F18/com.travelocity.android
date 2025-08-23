package com.expedia.offline.dagger;

import com.expedia.offline.BackgroundRefreshErrorHandler;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.offline.dagger.TripsOfflineModule_ProvideOfflineAppBackgroundRefreshScopeFactory */
/* loaded from: classes6.dex */
public final class C16382x80f15c22 implements InterfaceC86007c<InterfaceC84103o0> {
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<BackgroundRefreshErrorHandler> exceptionHandlerProvider;
    private final TripsOfflineModule module;

    public C16382x80f15c22(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<BackgroundRefreshErrorHandler> interfaceC83974a2) {
        this.module = tripsOfflineModule;
        this.coroutineDispatcherProvider = interfaceC83974a;
        this.exceptionHandlerProvider = interfaceC83974a2;
    }

    public static C16382x80f15c22 create(TripsOfflineModule tripsOfflineModule, InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<BackgroundRefreshErrorHandler> interfaceC83974a2) {
        return new C16382x80f15c22(tripsOfflineModule, interfaceC83974a, interfaceC83974a2);
    }

    public static InterfaceC84103o0 provideOfflineAppBackgroundRefreshScope(TripsOfflineModule tripsOfflineModule, AbstractC84087k0 abstractC84087k0, BackgroundRefreshErrorHandler backgroundRefreshErrorHandler) {
        return (InterfaceC84103o0) C86010f.m270122e(tripsOfflineModule.provideOfflineAppBackgroundRefreshScope(abstractC84087k0, backgroundRefreshErrorHandler));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC84103o0 get() {
        return provideOfflineAppBackgroundRefreshScope(this.module, this.coroutineDispatcherProvider.get(), this.exceptionHandlerProvider.get());
    }
}
