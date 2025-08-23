package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReportingComponent_Factory implements InterfaceC86007c<ReportingComponent> {

    public static final class InstanceHolder {
        private static final ReportingComponent_Factory INSTANCE = new ReportingComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static ReportingComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReportingComponent newInstance() {
        return new ReportingComponent();
    }

    @Override // xt3.InterfaceC83974a
    public ReportingComponent get() {
        return newInstance();
    }
}
