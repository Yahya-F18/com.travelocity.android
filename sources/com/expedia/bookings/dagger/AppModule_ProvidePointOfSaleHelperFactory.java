package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.utils.PointOfSaleHelper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePointOfSaleHelperFactory implements InterfaceC86007c<PointOfSaleHelper> {
    private final InterfaceC83974a<AppLifecycleMutator> appLifecycleMutatorProvider;
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvidePointOfSaleHelperFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AppLifecycleMutator> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.appLifecycleMutatorProvider = interfaceC83974a2;
    }

    public static AppModule_ProvidePointOfSaleHelperFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AppLifecycleMutator> interfaceC83974a2) {
        return new AppModule_ProvidePointOfSaleHelperFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static PointOfSaleHelper providePointOfSaleHelper(Context context, AppLifecycleMutator appLifecycleMutator) {
        return (PointOfSaleHelper) C86010f.m270122e(AppModule.INSTANCE.providePointOfSaleHelper(context, appLifecycleMutator));
    }

    @Override // xt3.InterfaceC83974a
    public PointOfSaleHelper get() {
        return providePointOfSaleHelper(this.contextProvider.get(), this.appLifecycleMutatorProvider.get());
    }
}
