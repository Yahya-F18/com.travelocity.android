package com.expedia.shopping.flights.dagger;

import com.expedia.flights.shared.statemanagers.ErrorHandler;
import com.expedia.flights.shared.statemanagers.ErrorStateManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideErrorHandler$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17885x2f1bffa6 implements InterfaceC86007c<ErrorHandler> {
    private final InterfaceC83974a<ErrorStateManager> errorStateManagerProvider;

    public C17885x2f1bffa6(InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        this.errorStateManagerProvider = interfaceC83974a;
    }

    public static C17885x2f1bffa6 create(InterfaceC83974a<ErrorStateManager> interfaceC83974a) {
        return new C17885x2f1bffa6(interfaceC83974a);
    }

    public static ErrorHandler provideErrorHandler$project_travelocityRelease(ErrorStateManager errorStateManager) {
        return (ErrorHandler) C86010f.m270122e(FlightModule.INSTANCE.provideErrorHandler$project_travelocityRelease(errorStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public ErrorHandler get() {
        return provideErrorHandler$project_travelocityRelease(this.errorStateManagerProvider.get());
    }
}
