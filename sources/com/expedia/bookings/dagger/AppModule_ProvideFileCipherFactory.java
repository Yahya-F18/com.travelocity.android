package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.FileCipher;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFileCipherFactory implements InterfaceC86007c<FileCipher> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideFileCipherFactory INSTANCE = new AppModule_ProvideFileCipherFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideFileCipherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FileCipher provideFileCipher() {
        return (FileCipher) C86010f.m270122e(AppModule.INSTANCE.provideFileCipher());
    }

    @Override // xt3.InterfaceC83974a
    public FileCipher get() {
        return provideFileCipher();
    }
}
