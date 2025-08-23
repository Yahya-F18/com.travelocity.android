package com.expedia.bookings.growth.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShareLogHelperImpl_Factory implements InterfaceC86007c<ShareLogHelperImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public ShareLogHelperImpl_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        this.systemEventLoggerProvider = interfaceC83974a;
    }

    public static ShareLogHelperImpl_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a) {
        return new ShareLogHelperImpl_Factory(interfaceC83974a);
    }

    public static ShareLogHelperImpl newInstance(SystemEventLogger systemEventLogger) {
        return new ShareLogHelperImpl(systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public ShareLogHelperImpl get() {
        return newInstance(this.systemEventLoggerProvider.get());
    }
}
