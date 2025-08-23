package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvidePackageNameFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<Context> contextProvider;

    public AndroidCommonHelperModule_ProvidePackageNameFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AndroidCommonHelperModule_ProvidePackageNameFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AndroidCommonHelperModule_ProvidePackageNameFactory(interfaceC83974a);
    }

    public static String providePackageName(Context context) {
        return (String) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providePackageName(context));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePackageName(this.contextProvider.get());
    }
}
