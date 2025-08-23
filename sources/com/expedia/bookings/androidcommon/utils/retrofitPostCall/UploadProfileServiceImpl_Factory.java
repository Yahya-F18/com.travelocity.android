package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UploadProfileServiceImpl_Factory implements InterfaceC86007c<UploadProfileServiceImpl> {
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<UploadProfileServiceApi> uploadProfileServiceApiProvider;

    public UploadProfileServiceImpl_Factory(InterfaceC83974a<UploadProfileServiceApi> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.uploadProfileServiceApiProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static UploadProfileServiceImpl_Factory create(InterfaceC83974a<UploadProfileServiceApi> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new UploadProfileServiceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static UploadProfileServiceImpl newInstance(UploadProfileServiceApi uploadProfileServiceApi, SystemEventLogger systemEventLogger) {
        return new UploadProfileServiceImpl(uploadProfileServiceApi, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public UploadProfileServiceImpl get() {
        return newInstance(this.uploadProfileServiceApiProvider.get(), this.systemEventLoggerProvider.get());
    }
}
