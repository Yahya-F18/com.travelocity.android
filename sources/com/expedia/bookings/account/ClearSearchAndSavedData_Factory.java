package com.expedia.bookings.account;

import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.itin.utils.PrivateDataUtil;
import com.expedia.bookings.services.travelgraph.TravelGraphServices;
import com.expedia.bookings.utils.IToaster;
import com.expedia.profile.settings.IClearRecentSearchesTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClearSearchAndSavedData_Factory implements InterfaceC86007c<ClearSearchAndSavedData> {
    private final InterfaceC83974a<IClearRecentSearchesTracking> clearRecentSearchesTrackingProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<PrivateDataUtil> privateDataUtilProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;
    private final InterfaceC83974a<TravelGraphServices> travelGraphServicesProvider;
    private final InterfaceC83974a<UISPrimeUserTraceIdFetcher> uisPrimeUserTraceIdFetcherProvider;

    public ClearSearchAndSavedData_Factory(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a4, InterfaceC83974a<IToaster> interfaceC83974a5, InterfaceC83974a<PrivateDataUtil> interfaceC83974a6, InterfaceC83974a<IClearRecentSearchesTracking> interfaceC83974a7) {
        this.travelGraphServicesProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.suggestionUtilsProvider = interfaceC83974a3;
        this.uisPrimeUserTraceIdFetcherProvider = interfaceC83974a4;
        this.toasterProvider = interfaceC83974a5;
        this.privateDataUtilProvider = interfaceC83974a6;
        this.clearRecentSearchesTrackingProvider = interfaceC83974a7;
    }

    public static ClearSearchAndSavedData_Factory create(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a4, InterfaceC83974a<IToaster> interfaceC83974a5, InterfaceC83974a<PrivateDataUtil> interfaceC83974a6, InterfaceC83974a<IClearRecentSearchesTracking> interfaceC83974a7) {
        return new ClearSearchAndSavedData_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static ClearSearchAndSavedData newInstance(TravelGraphServices travelGraphServices, PointOfSaleSource pointOfSaleSource, ISuggestionV4Utils iSuggestionV4Utils, UISPrimeUserTraceIdFetcher uISPrimeUserTraceIdFetcher, IToaster iToaster, PrivateDataUtil privateDataUtil, IClearRecentSearchesTracking iClearRecentSearchesTracking) {
        return new ClearSearchAndSavedData(travelGraphServices, pointOfSaleSource, iSuggestionV4Utils, uISPrimeUserTraceIdFetcher, iToaster, privateDataUtil, iClearRecentSearchesTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ClearSearchAndSavedData get() {
        return newInstance(this.travelGraphServicesProvider.get(), this.pointOfSaleSourceProvider.get(), this.suggestionUtilsProvider.get(), this.uisPrimeUserTraceIdFetcherProvider.get(), this.toasterProvider.get(), this.privateDataUtilProvider.get(), this.clearRecentSearchesTrackingProvider.get());
    }
}
