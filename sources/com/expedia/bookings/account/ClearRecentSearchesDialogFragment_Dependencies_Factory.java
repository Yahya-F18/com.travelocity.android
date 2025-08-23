package com.expedia.bookings.account;

import com.expedia.bookings.account.ClearRecentSearchesDialogFragment;
import com.expedia.bookings.analytics.UISPrimeUserTraceIdFetcher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.services.travelgraph.TravelGraphServices;
import com.expedia.bookings.utils.IToaster;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClearRecentSearchesDialogFragment_Dependencies_Factory implements InterfaceC86007c<ClearRecentSearchesDialogFragment.Dependencies> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionUtilsProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;
    private final InterfaceC83974a<TravelGraphServices> travelGraphServicesProvider;
    private final InterfaceC83974a<UISPrimeUserTraceIdFetcher> uisPrimeUserTraceIdFetcherProvider;

    public ClearRecentSearchesDialogFragment_Dependencies_Factory(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IToaster> interfaceC83974a4, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a5) {
        this.travelGraphServicesProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.suggestionUtilsProvider = interfaceC83974a3;
        this.toasterProvider = interfaceC83974a4;
        this.uisPrimeUserTraceIdFetcherProvider = interfaceC83974a5;
    }

    public static ClearRecentSearchesDialogFragment_Dependencies_Factory create(InterfaceC83974a<TravelGraphServices> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IToaster> interfaceC83974a4, InterfaceC83974a<UISPrimeUserTraceIdFetcher> interfaceC83974a5) {
        return new ClearRecentSearchesDialogFragment_Dependencies_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ClearRecentSearchesDialogFragment.Dependencies newInstance(TravelGraphServices travelGraphServices, PointOfSaleSource pointOfSaleSource, ISuggestionV4Utils iSuggestionV4Utils, IToaster iToaster, UISPrimeUserTraceIdFetcher uISPrimeUserTraceIdFetcher) {
        return new ClearRecentSearchesDialogFragment.Dependencies(travelGraphServices, pointOfSaleSource, iSuggestionV4Utils, iToaster, uISPrimeUserTraceIdFetcher);
    }

    @Override // xt3.InterfaceC83974a
    public ClearRecentSearchesDialogFragment.Dependencies get() {
        return newInstance(this.travelGraphServicesProvider.get(), this.pointOfSaleSourceProvider.get(), this.suggestionUtilsProvider.get(), this.toasterProvider.get(), this.uisPrimeUserTraceIdFetcherProvider.get());
    }
}
