package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppKeysModule_ProvidesBranchKeyFactory implements InterfaceC86007c<String> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppKeysModule_ProvidesBranchKeyFactory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AppKeysModule_ProvidesBranchKeyFactory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AppKeysModule_ProvidesBranchKeyFactory(interfaceC83974a);
    }

    public static String providesBranchKey(StringSource stringSource) {
        return (String) C86010f.m270122e(AppKeysModule.INSTANCE.providesBranchKey(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providesBranchKey(this.stringSourceProvider.get());
    }
}
