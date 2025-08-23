package com.expedia.bookings.shaketoreport.view;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportViewData_Factory implements InterfaceC86007c<ShakeToReportViewData> {

    public static final class InstanceHolder {
        private static final ShakeToReportViewData_Factory INSTANCE = new ShakeToReportViewData_Factory();

        private InstanceHolder() {
        }
    }

    public static ShakeToReportViewData_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ShakeToReportViewData newInstance() {
        return new ShakeToReportViewData();
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportViewData get() {
        return newInstance();
    }
}
