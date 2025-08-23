package com.expedia.bookings.dagger;

import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser;
import com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParserImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesLastActivitySignalDataParserFactory implements InterfaceC86007c<LastActivitySignalDataParser> {
    private final InterfaceC83974a<LastActivitySignalDataParserImpl> implProvider;

    public AppModule_ProvidesLastActivitySignalDataParserFactory(InterfaceC83974a<LastActivitySignalDataParserImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesLastActivitySignalDataParserFactory create(InterfaceC83974a<LastActivitySignalDataParserImpl> interfaceC83974a) {
        return new AppModule_ProvidesLastActivitySignalDataParserFactory(interfaceC83974a);
    }

    public static LastActivitySignalDataParser providesLastActivitySignalDataParser(LastActivitySignalDataParserImpl lastActivitySignalDataParserImpl) {
        return (LastActivitySignalDataParser) C86010f.m270122e(AppModule.INSTANCE.providesLastActivitySignalDataParser(lastActivitySignalDataParserImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LastActivitySignalDataParser get() {
        return providesLastActivitySignalDataParser(this.implProvider.get());
    }
}
