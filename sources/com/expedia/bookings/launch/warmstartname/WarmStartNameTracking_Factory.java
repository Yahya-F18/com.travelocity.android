package com.expedia.bookings.launch.warmstartname;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class WarmStartNameTracking_Factory implements InterfaceC86007c<WarmStartNameTracking> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public WarmStartNameTracking_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static WarmStartNameTracking_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new WarmStartNameTracking_Factory(interfaceC83974a);
    }

    public static WarmStartNameTracking newInstance(StringSource stringSource) {
        return new WarmStartNameTracking(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public WarmStartNameTracking get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
