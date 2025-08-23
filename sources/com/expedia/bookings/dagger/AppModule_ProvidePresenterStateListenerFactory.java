package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.presenter.PresenterStateListener;
import com.expedia.bookings.presenter.PresenterStateListenerImp;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePresenterStateListenerFactory implements InterfaceC86007c<PresenterStateListener> {
    private final InterfaceC83974a<PresenterStateListenerImp> presenterStateListenerImpProvider;

    public AppModule_ProvidePresenterStateListenerFactory(InterfaceC83974a<PresenterStateListenerImp> interfaceC83974a) {
        this.presenterStateListenerImpProvider = interfaceC83974a;
    }

    public static AppModule_ProvidePresenterStateListenerFactory create(InterfaceC83974a<PresenterStateListenerImp> interfaceC83974a) {
        return new AppModule_ProvidePresenterStateListenerFactory(interfaceC83974a);
    }

    public static PresenterStateListener providePresenterStateListener(PresenterStateListenerImp presenterStateListenerImp) {
        return (PresenterStateListener) C86010f.m270122e(AppModule.INSTANCE.providePresenterStateListener(presenterStateListenerImp));
    }

    @Override // xt3.InterfaceC83974a
    public PresenterStateListener get() {
        return providePresenterStateListener(this.presenterStateListenerImpProvider.get());
    }
}
