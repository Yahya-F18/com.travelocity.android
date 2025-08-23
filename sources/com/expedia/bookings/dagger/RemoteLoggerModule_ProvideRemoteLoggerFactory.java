package com.expedia.bookings.dagger;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.activity.RemoteLoggerInitializer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RemoteLoggerModule_ProvideRemoteLoggerFactory implements InterfaceC86007c<RemoteLogger> {
    private final InterfaceC83974a<RemoteLoggerInitializer> initializerProvider;
    private final RemoteLoggerModule module;

    public RemoteLoggerModule_ProvideRemoteLoggerFactory(RemoteLoggerModule remoteLoggerModule, InterfaceC83974a<RemoteLoggerInitializer> interfaceC83974a) {
        this.module = remoteLoggerModule;
        this.initializerProvider = interfaceC83974a;
    }

    public static RemoteLoggerModule_ProvideRemoteLoggerFactory create(RemoteLoggerModule remoteLoggerModule, InterfaceC83974a<RemoteLoggerInitializer> interfaceC83974a) {
        return new RemoteLoggerModule_ProvideRemoteLoggerFactory(remoteLoggerModule, interfaceC83974a);
    }

    public static RemoteLogger provideRemoteLogger(RemoteLoggerModule remoteLoggerModule, RemoteLoggerInitializer remoteLoggerInitializer) {
        return (RemoteLogger) C86010f.m270122e(remoteLoggerModule.provideRemoteLogger(remoteLoggerInitializer));
    }

    @Override // xt3.InterfaceC83974a
    public RemoteLogger get() {
        return provideRemoteLogger(this.module, this.initializerProvider.get());
    }
}
