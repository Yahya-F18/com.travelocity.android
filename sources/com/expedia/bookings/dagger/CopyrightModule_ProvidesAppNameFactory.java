package com.expedia.bookings.dagger;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyrightModule_ProvidesAppNameFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<Context> contextProvider;
    private final CopyrightModule module;

    public CopyrightModule_ProvidesAppNameFactory(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = copyrightModule;
        this.contextProvider = interfaceC83974a;
    }

    public static CopyrightModule_ProvidesAppNameFactory create(CopyrightModule copyrightModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new CopyrightModule_ProvidesAppNameFactory(copyrightModule, interfaceC83974a);
    }

    public static String providesAppName(CopyrightModule copyrightModule, Context context) {
        return (String) C86010f.m270122e(copyrightModule.providesAppName(context));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesAppName(this.module, this.contextProvider.get());
    }
}
