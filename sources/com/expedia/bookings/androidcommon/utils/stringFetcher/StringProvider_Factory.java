package com.expedia.bookings.androidcommon.utils.stringFetcher;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class StringProvider_Factory implements InterfaceC86007c<StringProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public StringProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static StringProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new StringProvider_Factory(interfaceC83974a);
    }

    public static StringProvider newInstance(Context context) {
        return new StringProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public StringProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
