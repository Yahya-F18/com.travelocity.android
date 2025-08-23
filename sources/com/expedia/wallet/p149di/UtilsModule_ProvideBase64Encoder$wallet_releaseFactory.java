package com.expedia.wallet.p149di;

import com.expedia.wallet.domain.utils.Base64Encoder;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UtilsModule_ProvideBase64Encoder$wallet_releaseFactory implements InterfaceC86007c<Base64Encoder> {

    /* compiled from: UtilsModule_ProvideBase64Encoder$wallet_releaseFactory.java */
    public static final class InstanceHolder {
        private static final UtilsModule_ProvideBase64Encoder$wallet_releaseFactory INSTANCE = new UtilsModule_ProvideBase64Encoder$wallet_releaseFactory();

        private InstanceHolder() {
        }
    }

    public static UtilsModule_ProvideBase64Encoder$wallet_releaseFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Base64Encoder provideBase64Encoder$wallet_release() {
        return (Base64Encoder) C86010f.m270122e(UtilsModule.INSTANCE.provideBase64Encoder$wallet_release());
    }

    @Override // xt3.InterfaceC83974a
    public Base64Encoder get() {
        return provideBase64Encoder$wallet_release();
    }
}
