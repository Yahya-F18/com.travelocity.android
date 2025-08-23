package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FontProviderImpl_Factory implements InterfaceC86007c<FontProviderImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public FontProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static FontProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new FontProviderImpl_Factory(interfaceC83974a);
    }

    public static FontProviderImpl newInstance(Context context) {
        return new FontProviderImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public FontProviderImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
