package com.expedia.bookings.dagger;

import com.expedia.bookings.tnl.TnlSDKInitializationCallback;
import com.expedia.mobile.egtnl.bucket.android.InitializationCallback;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TnlModule_ProvidesInitializationCallbackFactory implements InterfaceC86007c<InitializationCallback> {
    private final InterfaceC83974a<TnlSDKInitializationCallback> callbackProvider;

    public TnlModule_ProvidesInitializationCallbackFactory(InterfaceC83974a<TnlSDKInitializationCallback> interfaceC83974a) {
        this.callbackProvider = interfaceC83974a;
    }

    public static TnlModule_ProvidesInitializationCallbackFactory create(InterfaceC83974a<TnlSDKInitializationCallback> interfaceC83974a) {
        return new TnlModule_ProvidesInitializationCallbackFactory(interfaceC83974a);
    }

    public static InitializationCallback providesInitializationCallback(TnlSDKInitializationCallback tnlSDKInitializationCallback) {
        return (InitializationCallback) C86010f.m270122e(TnlModule.INSTANCE.providesInitializationCallback(tnlSDKInitializationCallback));
    }

    @Override // xt3.InterfaceC83974a
    public InitializationCallback get() {
        return providesInitializationCallback(this.callbackProvider.get());
    }
}
