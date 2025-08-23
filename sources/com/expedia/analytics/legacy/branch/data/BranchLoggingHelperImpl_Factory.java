package com.expedia.analytics.legacy.branch.data;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchLoggingHelperImpl_Factory implements InterfaceC86007c<BranchLoggingHelperImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public BranchLoggingHelperImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static BranchLoggingHelperImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new BranchLoggingHelperImpl_Factory(interfaceC83974a);
    }

    public static BranchLoggingHelperImpl newInstance(SystemEventLogger systemEventLogger) {
        return new BranchLoggingHelperImpl(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public BranchLoggingHelperImpl get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
