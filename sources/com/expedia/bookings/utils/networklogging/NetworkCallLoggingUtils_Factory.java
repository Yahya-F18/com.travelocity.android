package com.expedia.bookings.utils.networklogging;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NetworkCallLoggingUtils_Factory implements InterfaceC86007c<NetworkCallLoggingUtils> {
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;

    public NetworkCallLoggingUtils_Factory(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        this.remoteLoggerProvider = interfaceC83974a;
    }

    public static NetworkCallLoggingUtils_Factory create(InterfaceC83974a<RemoteLogger> interfaceC83974a) {
        return new NetworkCallLoggingUtils_Factory(interfaceC83974a);
    }

    public static NetworkCallLoggingUtils newInstance(RemoteLogger remoteLogger) {
        return new NetworkCallLoggingUtils(remoteLogger);
    }

    @Override // xt3.InterfaceC83974a
    public NetworkCallLoggingUtils get() {
        return newInstance(this.remoteLoggerProvider.get());
    }
}
