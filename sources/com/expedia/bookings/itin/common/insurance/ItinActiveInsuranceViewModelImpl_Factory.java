package com.expedia.bookings.itin.common.insurance;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.ItinInsuranceUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xs3.C83961b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinActiveInsuranceViewModelImpl_Factory implements InterfaceC86007c<ItinActiveInsuranceViewModelImpl> {
    private final InterfaceC83974a<C83961b> compositeDisposableProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<ItinInsuranceUtil> itinInsuranceUtilProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;
    private final InterfaceC83974a<String> typeProvider;

    public ItinActiveInsuranceViewModelImpl_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7) {
        this.itinSubjectProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a3;
        this.itinIdentifierProvider = interfaceC83974a4;
        this.itinInsuranceUtilProvider = interfaceC83974a5;
        this.typeProvider = interfaceC83974a6;
        this.compositeDisposableProvider = interfaceC83974a7;
    }

    public static ItinActiveInsuranceViewModelImpl_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a3, InterfaceC83974a<ItinIdentifier> interfaceC83974a4, InterfaceC83974a<ItinInsuranceUtil> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6, InterfaceC83974a<C83961b> interfaceC83974a7) {
        return new ItinActiveInsuranceViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static ItinActiveInsuranceViewModelImpl newInstance(C78331a<Itin> c78331a, StringSource stringSource, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinIdentifier itinIdentifier, ItinInsuranceUtil itinInsuranceUtil, String str, C83961b c83961b) {
        return new ItinActiveInsuranceViewModelImpl(c78331a, stringSource, tripsFeatureEligibilityChecker, itinIdentifier, itinInsuranceUtil, str, c83961b);
    }

    @Override // xt3.InterfaceC83974a
    public ItinActiveInsuranceViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.stringSourceProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get(), this.itinIdentifierProvider.get(), this.itinInsuranceUtilProvider.get(), this.typeProvider.get(), this.compositeDisposableProvider.get());
    }
}
