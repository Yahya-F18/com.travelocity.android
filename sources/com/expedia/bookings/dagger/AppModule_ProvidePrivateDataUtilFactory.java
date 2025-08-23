package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePrivateDataUtilFactory implements InterfaceC86007c<PrivateDataUtil> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvidePrivateDataUtilFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvidePrivateDataUtilFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvidePrivateDataUtilFactory(interfaceC83974a);
    }

    public static PrivateDataUtil providePrivateDataUtil(Context context) {
        return (PrivateDataUtil) C86010f.m270122e(AppModule.INSTANCE.providePrivateDataUtil(context));
    }

    @Override // xt3.InterfaceC83974a
    public PrivateDataUtil get() {
        return providePrivateDataUtil(this.contextProvider.get());
    }
}
