package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppLocalesProviderImpl_Factory implements InterfaceC86007c<AppLocalesProviderImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppLocalesProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppLocalesProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppLocalesProviderImpl_Factory(interfaceC83974a);
    }

    public static AppLocalesProviderImpl newInstance(Context context) {
        return new AppLocalesProviderImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public AppLocalesProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
