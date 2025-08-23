package com.expedia.bookings.dagger;

import android.content.Context;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesDataStoreFactory implements InterfaceC86007c<InterfaceC23924e<AbstractC31320d>> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvidesDataStoreFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesDataStoreFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvidesDataStoreFactory(interfaceC83974a);
    }

    public static InterfaceC23924e<AbstractC31320d> providesDataStore(Context context) {
        return (InterfaceC23924e) C86010f.m270122e(AppModule.INSTANCE.providesDataStore(context));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC23924e<AbstractC31320d> get() {
        return providesDataStore(this.contextProvider.get());
    }
}
