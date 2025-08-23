package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideItinIdentifierGsonParserFactory implements InterfaceC86007c<ItinIdentifierGsonParserInterface> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideItinIdentifierGsonParserFactory INSTANCE = new AppModule_ProvideItinIdentifierGsonParserFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideItinIdentifierGsonParserFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinIdentifierGsonParserInterface provideItinIdentifierGsonParser() {
        return (ItinIdentifierGsonParserInterface) C86010f.m270122e(AppModule.INSTANCE.provideItinIdentifierGsonParser());
    }

    @Override // xt3.InterfaceC83974a
    public ItinIdentifierGsonParserInterface get() {
        return provideItinIdentifierGsonParser();
    }
}
