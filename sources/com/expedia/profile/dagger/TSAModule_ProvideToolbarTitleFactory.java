package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TSAModule_ProvideToolbarTitleFactory implements InterfaceC86007c<String> {
    private final TSAModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TSAModule_ProvideToolbarTitleFactory(TSAModule tSAModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = tSAModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static TSAModule_ProvideToolbarTitleFactory create(TSAModule tSAModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new TSAModule_ProvideToolbarTitleFactory(tSAModule, interfaceC83974a);
    }

    public static String provideToolbarTitle(TSAModule tSAModule, StringSource stringSource) {
        return (String) C86010f.m270122e(tSAModule.provideToolbarTitle(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideToolbarTitle(this.module, this.stringSourceProvider.get());
    }
}
