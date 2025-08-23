package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppKeysModule_ProvidesAppsFlyerKeyFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppKeysModule_ProvidesAppsFlyerKeyFactory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AppKeysModule_ProvidesAppsFlyerKeyFactory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AppKeysModule_ProvidesAppsFlyerKeyFactory(interfaceC83974a);
    }

    public static String providesAppsFlyerKey(StringSource stringSource) {
        return (String) C86010f.m270122e(AppKeysModule.INSTANCE.providesAppsFlyerKey(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesAppsFlyerKey(this.stringSourceProvider.get());
    }
}
