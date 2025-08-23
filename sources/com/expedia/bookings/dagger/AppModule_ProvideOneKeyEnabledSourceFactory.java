package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.launch.OneKeyEnabledSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideOneKeyEnabledSourceFactory implements InterfaceC86007c<OneKeyEnabledSource> {
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AppModule_ProvideOneKeyEnabledSourceFactory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2) {
        this.tnlEvaluatorProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideOneKeyEnabledSourceFactory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2) {
        return new AppModule_ProvideOneKeyEnabledSourceFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static OneKeyEnabledSource provideOneKeyEnabledSource(TnLEvaluator tnLEvaluator, IUserStateManager iUserStateManager) {
        return (OneKeyEnabledSource) C86010f.m270122e(AppModule.INSTANCE.provideOneKeyEnabledSource(tnLEvaluator, iUserStateManager));
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyEnabledSource get() {
        return provideOneKeyEnabledSource(this.tnlEvaluatorProvider.get(), this.userStateManagerProvider.get());
    }
}
