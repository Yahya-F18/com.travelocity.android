package com.expedia.hotels.infosite;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.currency.CurrencyCodeProvider;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.searchresults.widget.HotelMapSuggestionAdapter;
import com.expedia.hotels.utils.HotelEventsUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelDetailPresenterViewModel_Factory implements InterfaceC86007c<HotelDetailPresenterViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CurrencyCodeProvider> currencyCodeProvider;
    private final InterfaceC83974a<HotelEventsUtil> hotelEventUtilProvider;
    private final InterfaceC83974a<InfoSiteWidgetManager> infoSiteWidgetManagerProvider;
    private final InterfaceC83974a<HotelMapSuggestionAdapter> mapSuggestionAdapterProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HotelDetailPresenterViewModel_Factory(InterfaceC83974a<HotelMapSuggestionAdapter> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a6, InterfaceC83974a<HotelEventsUtil> interfaceC83974a7, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a8) {
        this.mapSuggestionAdapterProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.brandNameSourceProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.pointOfSaleSourceProvider = interfaceC83974a5;
        this.currencyCodeProvider = interfaceC83974a6;
        this.hotelEventUtilProvider = interfaceC83974a7;
        this.infoSiteWidgetManagerProvider = interfaceC83974a8;
    }

    public static HotelDetailPresenterViewModel_Factory create(InterfaceC83974a<HotelMapSuggestionAdapter> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CurrencyCodeProvider> interfaceC83974a6, InterfaceC83974a<HotelEventsUtil> interfaceC83974a7, InterfaceC83974a<InfoSiteWidgetManager> interfaceC83974a8) {
        return new HotelDetailPresenterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static HotelDetailPresenterViewModel newInstance(HotelMapSuggestionAdapter hotelMapSuggestionAdapter, StringSource stringSource, BrandNameSource brandNameSource, TnLEvaluator tnLEvaluator, PointOfSaleSource pointOfSaleSource, CurrencyCodeProvider currencyCodeProvider, HotelEventsUtil hotelEventsUtil, InfoSiteWidgetManager infoSiteWidgetManager) {
        return new HotelDetailPresenterViewModel(hotelMapSuggestionAdapter, stringSource, brandNameSource, tnLEvaluator, pointOfSaleSource, currencyCodeProvider, hotelEventsUtil, infoSiteWidgetManager);
    }

    @Override // xt3.InterfaceC83974a
    public HotelDetailPresenterViewModel get() {
        return newInstance(this.mapSuggestionAdapterProvider.get(), this.stringSourceProvider.get(), this.brandNameSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.pointOfSaleSourceProvider.get(), this.currencyCodeProvider.get(), this.hotelEventUtilProvider.get(), this.infoSiteWidgetManagerProvider.get());
    }
}
