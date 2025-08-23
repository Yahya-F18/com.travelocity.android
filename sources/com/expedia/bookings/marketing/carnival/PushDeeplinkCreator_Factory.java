package com.expedia.bookings.marketing.carnival;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PushDeeplinkCreator_Factory implements InterfaceC86007c<PushDeeplinkCreator> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PushDeeplinkCreator_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static PushDeeplinkCreator_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new PushDeeplinkCreator_Factory(interfaceC83974a);
    }

    public static PushDeeplinkCreator newInstance(StringSource stringSource) {
        return new PushDeeplinkCreator(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PushDeeplinkCreator get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
