package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideToolbarTitleFactory implements InterfaceC86007c<String> {
    private final DeleteAccountModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public DeleteAccountModule_ProvideToolbarTitleFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvideToolbarTitleFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new DeleteAccountModule_ProvideToolbarTitleFactory(deleteAccountModule, interfaceC83974a);
    }

    public static String provideToolbarTitle(DeleteAccountModule deleteAccountModule, StringSource stringSource) {
        return (String) C86010f.m270122e(deleteAccountModule.provideToolbarTitle(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideToolbarTitle(this.module, this.stringSourceProvider.get());
    }
}
