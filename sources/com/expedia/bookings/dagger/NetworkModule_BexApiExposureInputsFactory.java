package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.BexApiExposureInputsImpl;
import com.expedia.bookings.utils.BexApiExposureInputs;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_BexApiExposureInputsFactory implements InterfaceC86007c<BexApiExposureInputs> {
    private final InterfaceC83974a<BexApiExposureInputsImpl> implProvider;

    public NetworkModule_BexApiExposureInputsFactory(InterfaceC83974a<BexApiExposureInputsImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static BexApiExposureInputs bexApiExposureInputs(BexApiExposureInputsImpl bexApiExposureInputsImpl) {
        return (BexApiExposureInputs) C86010f.m270122e(NetworkModule.INSTANCE.bexApiExposureInputs(bexApiExposureInputsImpl));
    }

    public static NetworkModule_BexApiExposureInputsFactory create(InterfaceC83974a<BexApiExposureInputsImpl> interfaceC83974a) {
        return new NetworkModule_BexApiExposureInputsFactory(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public BexApiExposureInputs get() {
        return bexApiExposureInputs(this.implProvider.get());
    }
}
