package com.expedia.analytics.legacy.analyticsDebug;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AnalyticsDebuggerNoOp_Factory implements InterfaceC86007c<AnalyticsDebuggerNoOp> {

    public static final class InstanceHolder {
        private static final AnalyticsDebuggerNoOp_Factory INSTANCE = new AnalyticsDebuggerNoOp_Factory();

        private InstanceHolder() {
        }
    }

    public static AnalyticsDebuggerNoOp_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsDebuggerNoOp newInstance() {
        return new AnalyticsDebuggerNoOp();
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsDebuggerNoOp get() {
        return newInstance();
    }
}
