package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.res.Resources;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvideResourceFactory implements InterfaceC86007c<Resources> {
    private final InterfaceC83974a<Context> contextProvider;

    public AndroidCommonHelperModule_ProvideResourceFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AndroidCommonHelperModule_ProvideResourceFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AndroidCommonHelperModule_ProvideResourceFactory(interfaceC83974a);
    }

    public static Resources provideResource(Context context) {
        return (Resources) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.provideResource(context));
    }

    @Override // xt3.InterfaceC83974a
    public Resources get() {
        return provideResource(this.contextProvider.get());
    }
}
