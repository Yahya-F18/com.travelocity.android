package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.os.PowerManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvidePowerManagerFactory implements InterfaceC86007c<PowerManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvidePowerManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvidePowerManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvidePowerManagerFactory(interfaceC83974a);
    }

    public static PowerManager providePowerManager(Context context) {
        return (PowerManager) C86010f.m270122e(SystemServicesModule.INSTANCE.providePowerManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public PowerManager get() {
        return providePowerManager(this.contextProvider.get());
    }
}
