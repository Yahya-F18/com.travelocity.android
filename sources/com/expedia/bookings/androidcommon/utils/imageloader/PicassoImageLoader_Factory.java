package com.expedia.bookings.androidcommon.utils.imageloader;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PicassoImageLoader_Factory implements InterfaceC86007c<PicassoImageLoader> {
    private final InterfaceC83974a<C20383s> picassoProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public PicassoImageLoader_Factory(InterfaceC83974a<C20383s> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.picassoProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static PicassoImageLoader_Factory create(InterfaceC83974a<C20383s> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new PicassoImageLoader_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PicassoImageLoader newInstance(C20383s c20383s, SystemEventLogger systemEventLogger) {
        return new PicassoImageLoader(c20383s, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public PicassoImageLoader get() {
        return newInstance(this.picassoProvider.get(), this.systemEventLoggerProvider.get());
    }
}
