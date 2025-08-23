package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AffiliateTokenSourceIml_Factory implements InterfaceC86007c<AffiliateTokenSourceIml> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<FileCipher> fileCipherProvider;

    public AffiliateTokenSourceIml_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FileCipher> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.fileCipherProvider = interfaceC83974a2;
    }

    public static AffiliateTokenSourceIml_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<FileCipher> interfaceC83974a2) {
        return new AffiliateTokenSourceIml_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AffiliateTokenSourceIml newInstance(Context context, FileCipher fileCipher) {
        return new AffiliateTokenSourceIml(context, fileCipher);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateTokenSourceIml get() {
        return newInstance(this.contextProvider.get(), this.fileCipherProvider.get());
    }
}
