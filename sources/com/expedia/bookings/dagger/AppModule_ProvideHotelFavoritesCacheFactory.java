package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelFavoritesCacheFactory implements InterfaceC86007c<IHotelFavoritesCache> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideHotelFavoritesCacheFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideHotelFavoritesCacheFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideHotelFavoritesCacheFactory(interfaceC83974a);
    }

    public static IHotelFavoritesCache provideHotelFavoritesCache(Context context) {
        return (IHotelFavoritesCache) C86010f.m270122e(AppModule.INSTANCE.provideHotelFavoritesCache(context));
    }

    @Override // xt3.InterfaceC83974a
    public IHotelFavoritesCache get() {
        return provideHotelFavoritesCache(this.contextProvider.get());
    }
}
