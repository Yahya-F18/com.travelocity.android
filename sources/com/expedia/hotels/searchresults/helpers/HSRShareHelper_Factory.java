package com.expedia.hotels.searchresults.helpers;

import com.expedia.bookings.androidcommon.socialshare.utils.SearchCriteriaInputHelper;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HSRShareHelper_Factory implements InterfaceC86007c<HSRShareHelper> {
    private final InterfaceC83974a<SearchCriteriaInputHelper> criteriaInputHelperProvider;
    private final InterfaceC83974a<LocaleBasedDateFormatter> dataFormatterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public HSRShareHelper_Factory(InterfaceC83974a<LocaleBasedDateFormatter> interfaceC83974a, InterfaceC83974a<SearchCriteriaInputHelper> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.dataFormatterProvider = interfaceC83974a;
        this.criteriaInputHelperProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static HSRShareHelper_Factory create(InterfaceC83974a<LocaleBasedDateFormatter> interfaceC83974a, InterfaceC83974a<SearchCriteriaInputHelper> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new HSRShareHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HSRShareHelper newInstance(LocaleBasedDateFormatter localeBasedDateFormatter, SearchCriteriaInputHelper searchCriteriaInputHelper, TnLEvaluator tnLEvaluator) {
        return new HSRShareHelper(localeBasedDateFormatter, searchCriteriaInputHelper, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public HSRShareHelper get() {
        return newInstance(this.dataFormatterProvider.get(), this.criteriaInputHelperProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
