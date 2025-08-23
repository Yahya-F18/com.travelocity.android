package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.IoUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_GetIoUtilsWrapperImplFactory implements InterfaceC86007c<IoUtilsWrapper> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_GetIoUtilsWrapperImplFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_GetIoUtilsWrapperImplFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_GetIoUtilsWrapperImplFactory(interfaceC83974a);
    }

    public static IoUtilsWrapper getIoUtilsWrapperImpl(Context context) {
        return (IoUtilsWrapper) C86010f.m270122e(AppModule.INSTANCE.getIoUtilsWrapperImpl(context));
    }

    @Override // xt3.InterfaceC83974a
    public IoUtilsWrapper get() {
        return getIoUtilsWrapperImpl(this.contextProvider.get());
    }
}
