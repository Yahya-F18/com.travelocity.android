package com.expedia.bookings.deeplink;

import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LegParser_Factory implements InterfaceC86007c<LegParser> {
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;

    public LegParser_Factory(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        this.nonFatalLoggerProvider = interfaceC83974a;
    }

    public static LegParser_Factory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        return new LegParser_Factory(interfaceC83974a);
    }

    public static LegParser newInstance(NonFatalLogger nonFatalLogger) {
        return new LegParser(nonFatalLogger);
    }

    @Override // xt3.InterfaceC83974a
    public LegParser get() {
        return newInstance(this.nonFatalLoggerProvider.get());
    }
}
