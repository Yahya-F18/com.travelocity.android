package com.expedia.p125lx.common;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXHelperProvider_Factory implements InterfaceC86007c<LXHelperProvider> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LXHelperProvider_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static LXHelperProvider_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new LXHelperProvider_Factory(interfaceC83974a);
    }

    public static LXHelperProvider newInstance(StringSource stringSource) {
        return new LXHelperProvider(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public LXHelperProvider get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
