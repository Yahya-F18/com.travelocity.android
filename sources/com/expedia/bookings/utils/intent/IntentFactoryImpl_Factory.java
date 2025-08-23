package com.expedia.bookings.utils.intent;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class IntentFactoryImpl_Factory implements InterfaceC86007c<IntentFactoryImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public IntentFactoryImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
    }

    public static IntentFactoryImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2) {
        return new IntentFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static IntentFactoryImpl newInstance(Context context, UriProvider uriProvider) {
        return new IntentFactoryImpl(context, uriProvider);
    }

    @Override // xt3.InterfaceC83974a
    public IntentFactoryImpl get() {
        return newInstance(this.contextProvider.get(), this.uriProvider.get());
    }
}
