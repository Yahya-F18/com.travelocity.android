package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.itin.tripstore.utils.TripsHasher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideWeatherDataJsonFileUtilsFactory implements InterfaceC86007c<ITripsJsonFileUtils> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<TripsHasher> tripsHasherProvider;

    public AppModule_ProvideWeatherDataJsonFileUtilsFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.tripsHasherProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideWeatherDataJsonFileUtilsFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<TripsHasher> interfaceC83974a2) {
        return new AppModule_ProvideWeatherDataJsonFileUtilsFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static ITripsJsonFileUtils provideWeatherDataJsonFileUtils(Context context, TripsHasher tripsHasher) {
        return (ITripsJsonFileUtils) C86010f.m270122e(AppModule.INSTANCE.provideWeatherDataJsonFileUtils(context, tripsHasher));
    }

    @Override // xt3.InterfaceC83974a
    public ITripsJsonFileUtils get() {
        return provideWeatherDataJsonFileUtils(this.contextProvider.get(), this.tripsHasherProvider.get());
    }
}
