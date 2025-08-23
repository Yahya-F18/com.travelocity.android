package com.expedia.bookings.androidcommon.animation;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LottieCompositionFactoryImpl_Factory implements InterfaceC86007c<LottieCompositionFactoryImpl> {
    private final InterfaceC83974a<Context> contextProvider;

    public LottieCompositionFactoryImpl_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static LottieCompositionFactoryImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new LottieCompositionFactoryImpl_Factory(interfaceC83974a);
    }

    public static LottieCompositionFactoryImpl newInstance(Context context) {
        return new LottieCompositionFactoryImpl(context);
    }

    @Override // xt3.InterfaceC83974a
    public LottieCompositionFactoryImpl get() {
        return newInstance(this.contextProvider.get());
    }
}
