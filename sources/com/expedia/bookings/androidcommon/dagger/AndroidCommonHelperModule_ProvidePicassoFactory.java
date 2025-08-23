package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvidePicassoFactory implements InterfaceC86007c<C20383s> {
    private final InterfaceC83974a<Context> contextProvider;

    public AndroidCommonHelperModule_ProvidePicassoFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AndroidCommonHelperModule_ProvidePicassoFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AndroidCommonHelperModule_ProvidePicassoFactory(interfaceC83974a);
    }

    public static C20383s providePicasso(Context context) {
        return (C20383s) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providePicasso(context));
    }

    @Override // xt3.InterfaceC83974a
    public C20383s get() {
        return providePicasso(this.contextProvider.get());
    }
}
