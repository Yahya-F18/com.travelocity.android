package com.expedia.bookings.androidcommon.tracking;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGMapMemoryLogger_Factory implements InterfaceC86007c<EGMapMemoryLogger> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> loggerProvider;
    private final InterfaceC83974a<SystemEventLogger> telemetryServiceProvider;

    public EGMapMemoryLogger_Factory(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        this.telemetryServiceProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
    }

    public static EGMapMemoryLogger_Factory create(InterfaceC83974a<SystemEventLogger> interfaceC83974a, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a2) {
        return new EGMapMemoryLogger_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGMapMemoryLogger newInstance(SystemEventLogger systemEventLogger, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        return new EGMapMemoryLogger(systemEventLogger, firebaseCrashlyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public EGMapMemoryLogger get() {
        return newInstance(this.telemetryServiceProvider.get(), this.loggerProvider.get());
    }
}
