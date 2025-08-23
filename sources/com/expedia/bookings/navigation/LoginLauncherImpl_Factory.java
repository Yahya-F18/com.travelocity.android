package com.expedia.bookings.navigation;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LoginLauncherImpl_Factory implements InterfaceC86007c<LoginLauncherImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public LoginLauncherImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static LoginLauncherImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new LoginLauncherImpl_Factory(interfaceC83974a);
    }

    public static LoginLauncherImpl newInstance(Context context) {
        return new LoginLauncherImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public LoginLauncherImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
