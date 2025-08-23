package com.expedia.bookings.activity;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class WebiewActivityIntentProvider_Factory implements InterfaceC86007c<WebiewActivityIntentProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public WebiewActivityIntentProvider_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static WebiewActivityIntentProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new WebiewActivityIntentProvider_Factory(interfaceC83974a);
    }

    public static WebiewActivityIntentProvider newInstance(Context context) {
        return new WebiewActivityIntentProvider(context);
    }

    @Override // xt3.InterfaceC83974a
    public WebiewActivityIntentProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
