package com.expedia.bookings.dagger;

import com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebugger;
import com.expedia.analytics.legacy.analyticsDebug.AnalyticsDebuggerNoOp;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DebugModule_ProvideAnalyticsDebugger$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10786x41712edf implements InterfaceC86007c<AnalyticsDebugger> {
    private final InterfaceC83974a<AnalyticsDebuggerNoOp> implProvider;
    private final DebugModule module;

    public C10786x41712edf(DebugModule debugModule, InterfaceC83974a<AnalyticsDebuggerNoOp> interfaceC83974a) {
        this.module = debugModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10786x41712edf create(DebugModule debugModule, InterfaceC83974a<AnalyticsDebuggerNoOp> interfaceC83974a) {
        return new C10786x41712edf(debugModule, interfaceC83974a);
    }

    public static AnalyticsDebugger provideAnalyticsDebugger$project_travelocityRelease(DebugModule debugModule, AnalyticsDebuggerNoOp analyticsDebuggerNoOp) {
        return (AnalyticsDebugger) C86010f.m270122e(debugModule.provideAnalyticsDebugger$project_travelocityRelease(analyticsDebuggerNoOp));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsDebugger get() {
        return provideAnalyticsDebugger$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
