package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePosInfoProviderFactory implements InterfaceC86007c<IPOSInfoProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public AppModule_ProvidePosInfoProviderFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static AppModule_ProvidePosInfoProviderFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new AppModule_ProvidePosInfoProviderFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static IPOSInfoProvider providePosInfoProvider(Context context, PointOfSaleSource pointOfSaleSource) {
        return (IPOSInfoProvider) C86010f.m270122e(AppModule.INSTANCE.providePosInfoProvider(context, pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public IPOSInfoProvider get() {
        return providePosInfoProvider(this.contextProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
