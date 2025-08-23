package com.expedia.bookings.appstartup;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class JodaInitializer_Factory implements InterfaceC86007c<JodaInitializer> {
    private final InterfaceC83974a<Context> contextProvider;

    public JodaInitializer_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static JodaInitializer_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new JodaInitializer_Factory(interfaceC83974a);
    }

    public static JodaInitializer newInstance(Context context) {
        return new JodaInitializer(context);
    }

    @Override // xt3.InterfaceC83974a
    public JodaInitializer get() {
        return newInstance(this.contextProvider.get());
    }
}
