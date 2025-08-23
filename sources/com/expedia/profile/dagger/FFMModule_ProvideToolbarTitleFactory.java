package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideToolbarTitleFactory implements InterfaceC86007c<String> {
    private final FFMModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FFMModule_ProvideToolbarTitleFactory(FFMModule fFMModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = fFMModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideToolbarTitleFactory create(FFMModule fFMModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new FFMModule_ProvideToolbarTitleFactory(fFMModule, interfaceC83974a);
    }

    public static String provideToolbarTitle(FFMModule fFMModule, StringSource stringSource) {
        return (String) C86010f.m270122e(fFMModule.provideToolbarTitle(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideToolbarTitle(this.module, this.stringSourceProvider.get());
    }
}
