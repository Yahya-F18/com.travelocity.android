package com.expedia.hotels.infosite.details.toolbar;

import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.utils.IHotelFavoritesCache;
import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import vb2.InterfaceC77553f;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelInfoToolbarViewModel_Factory implements InterfaceC86007c<HotelInfoToolbarViewModel> {
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<BrandNameSource> brandNameProvider;
    private final InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> dataStoreProvider;
    private final InterfaceC83974a<IHotelFavoritesCache> hotelFavoritesCacheProvider;
    private final InterfaceC83974a<InterfaceC77553f> lodgingPriceAlertsActionHandlerProvider;
    private final InterfaceC83974a<NewGrowthViewModel> newGrowthViewModelProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<GrowthShareViewModel> shareViewModelProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> tripsNavigationEventProducerProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public HotelInfoToolbarViewModel_Factory(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a3, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a4, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a5, InterfaceC83974a<TripsNavUtils> interfaceC83974a6, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a9, InterfaceC83974a<BrandNameSource> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<InterfaceC77553f> interfaceC83974a12, InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a13) {
        this.posInfoProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.hotelFavoritesCacheProvider = interfaceC83974a3;
        this.shareViewModelProvider = interfaceC83974a4;
        this.newGrowthViewModelProvider = interfaceC83974a5;
        this.tripsNavUtilsProvider = interfaceC83974a6;
        this.tripsNavigationEventProducerProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
        this.affiliateTokenSourceProvider = interfaceC83974a9;
        this.brandNameProvider = interfaceC83974a10;
        this.userStateProvider = interfaceC83974a11;
        this.lodgingPriceAlertsActionHandlerProvider = interfaceC83974a12;
        this.dataStoreProvider = interfaceC83974a13;
    }

    public static HotelInfoToolbarViewModel_Factory create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IHotelFavoritesCache> interfaceC83974a3, InterfaceC83974a<GrowthShareViewModel> interfaceC83974a4, InterfaceC83974a<NewGrowthViewModel> interfaceC83974a5, InterfaceC83974a<TripsNavUtils> interfaceC83974a6, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a9, InterfaceC83974a<BrandNameSource> interfaceC83974a10, InterfaceC83974a<UserState> interfaceC83974a11, InterfaceC83974a<InterfaceC77553f> interfaceC83974a12, InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a13) {
        return new HotelInfoToolbarViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13);
    }

    public static HotelInfoToolbarViewModel newInstance(IPOSInfoProvider iPOSInfoProvider, StringSource stringSource, IHotelFavoritesCache iHotelFavoritesCache, GrowthShareViewModel growthShareViewModel, NewGrowthViewModel newGrowthViewModel, TripsNavUtils tripsNavUtils, TripsNavigationEventProducer tripsNavigationEventProducer, TnLEvaluator tnLEvaluator, AffiliateTokenSource affiliateTokenSource, BrandNameSource brandNameSource, UserState userState, InterfaceC77553f interfaceC77553f) {
        return new HotelInfoToolbarViewModel(iPOSInfoProvider, stringSource, iHotelFavoritesCache, growthShareViewModel, newGrowthViewModel, tripsNavUtils, tripsNavigationEventProducer, tnLEvaluator, affiliateTokenSource, brandNameSource, userState, interfaceC77553f);
    }

    @Override // xt3.InterfaceC83974a
    public HotelInfoToolbarViewModel get() {
        HotelInfoToolbarViewModel hotelInfoToolbarViewModelNewInstance = newInstance(this.posInfoProvider.get(), this.stringSourceProvider.get(), this.hotelFavoritesCacheProvider.get(), this.shareViewModelProvider.get(), this.newGrowthViewModelProvider.get(), this.tripsNavUtilsProvider.get(), this.tripsNavigationEventProducerProvider.get(), this.tnLEvaluatorProvider.get(), this.affiliateTokenSourceProvider.get(), this.brandNameProvider.get(), this.userStateProvider.get(), this.lodgingPriceAlertsActionHandlerProvider.get());
        HotelInfoToolbarViewModel_MembersInjector.injectDataStore(hotelInfoToolbarViewModelNewInstance, this.dataStoreProvider.get());
        return hotelInfoToolbarViewModelNewInstance;
    }
}
