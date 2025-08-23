package com.expedia.flights.searchresults.presentation;

import androidx.view.C4135s0;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.searchresults.template.FlightSearchResultsTemplateProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightSearchResultsViewModel_Factory implements InterfaceC86007c<FlightSearchResultsViewModel> {
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<FlightSearchResultsTemplateProvider> templateProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public FlightSearchResultsViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<FlightSearchResultsTemplateProvider> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<LocaleProvider> interfaceC83974a6) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.templateProvider = interfaceC83974a4;
        this.tnlEvaluatorProvider = interfaceC83974a5;
        this.localeProvider = interfaceC83974a6;
    }

    public static FlightSearchResultsViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<FlightSearchResultsTemplateProvider> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<LocaleProvider> interfaceC83974a6) {
        return new FlightSearchResultsViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static FlightSearchResultsViewModel newInstance(C4135s0 c4135s0, IBaseUserStateManager iBaseUserStateManager, UserLoginStateChangeListener userLoginStateChangeListener, FlightSearchResultsTemplateProvider flightSearchResultsTemplateProvider, TnLEvaluator tnLEvaluator, LocaleProvider localeProvider) {
        return new FlightSearchResultsViewModel(c4135s0, iBaseUserStateManager, userLoginStateChangeListener, flightSearchResultsTemplateProvider, tnLEvaluator, localeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FlightSearchResultsViewModel get() {
        return newInstance(this.savedStateHandleProvider.get(), this.userStateManagerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.templateProvider.get(), this.tnlEvaluatorProvider.get(), this.localeProvider.get());
    }
}
