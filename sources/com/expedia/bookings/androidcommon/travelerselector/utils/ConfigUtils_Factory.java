package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ConfigUtils_Factory implements InterfaceC86007c<ConfigUtils> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ConfigUtils_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static ConfigUtils_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new ConfigUtils_Factory(interfaceC83974a);
    }

    public static ConfigUtils newInstance(StringSource stringSource) {
        return new ConfigUtils(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ConfigUtils get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
