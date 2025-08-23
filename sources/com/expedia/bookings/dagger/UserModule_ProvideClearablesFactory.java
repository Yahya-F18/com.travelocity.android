package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.loyalty.onboarding.oneidentityonboarding.OneIdentityOnboardingFlags;
import com.expedia.bookings.notification.INotificationManager;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserModule_ProvideClearablesFactory implements InterfaceC86007c<List<Clearable>> {
    private final InterfaceC83974a<IHotelFavoritesCache> hotelFavoritesCacheProvider;
    private final UserModule module;
    private final InterfaceC83974a<INotificationManager> notificationManagerProvider;
    private final InterfaceC83974a<OneIdentityOnboardingFlags> oneIdentityOnboardingFlagsProvider;
    private final InterfaceC83974a<TripsViewOfflineDataSource> tripsViewOfflineDataSourceProvider;

    public UserModule_ProvideClearablesFactory(UserModule userModule, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<OneIdentityOnboardingFlags> interfaceC83974a4) {
        this.module = userModule;
        this.tripsViewOfflineDataSourceProvider = interfaceC83974a;
        this.hotelFavoritesCacheProvider = interfaceC83974a2;
        this.notificationManagerProvider = interfaceC83974a3;
        this.oneIdentityOnboardingFlagsProvider = interfaceC83974a4;
    }

    public static UserModule_ProvideClearablesFactory create(UserModule userModule, InterfaceC83974a<TripsViewOfflineDataSource> interfaceC83974a, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a2, InterfaceC83974a<INotificationManager> interfaceC83974a3, InterfaceC83974a<OneIdentityOnboardingFlags> interfaceC83974a4) {
        return new UserModule_ProvideClearablesFactory(userModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static List<Clearable> provideClearables(UserModule userModule, TripsViewOfflineDataSource tripsViewOfflineDataSource, IHotelFavoritesCache iHotelFavoritesCache, INotificationManager iNotificationManager, OneIdentityOnboardingFlags oneIdentityOnboardingFlags) {
        return (List) C86010f.m270122e(userModule.provideClearables(tripsViewOfflineDataSource, iHotelFavoritesCache, iNotificationManager, oneIdentityOnboardingFlags));
    }

    @Override // xt3.InterfaceC83974a
    public List<Clearable> get() {
        return provideClearables(this.module, this.tripsViewOfflineDataSourceProvider.get(), this.hotelFavoritesCacheProvider.get(), this.notificationManagerProvider.get(), this.oneIdentityOnboardingFlagsProvider.get());
    }
}
