package com.expedia.bookings.vac;

import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class VacActivity_MembersInjector implements InterfaceC53110b<VacActivity> {
    private final InterfaceC83974a<NavigateToTripsScreenHandler> tripsActionHandlerProvider;
    private final InterfaceC83974a<TripsNavUtils> tripsNavUtilsProvider;

    public VacActivity_MembersInjector(InterfaceC83974a<NavigateToTripsScreenHandler> interfaceC83974a, InterfaceC83974a<TripsNavUtils> interfaceC83974a2) {
        this.tripsActionHandlerProvider = interfaceC83974a;
        this.tripsNavUtilsProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<VacActivity> create(InterfaceC83974a<NavigateToTripsScreenHandler> interfaceC83974a, InterfaceC83974a<TripsNavUtils> interfaceC83974a2) {
        return new VacActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectTripsActionHandler(VacActivity vacActivity, NavigateToTripsScreenHandler navigateToTripsScreenHandler) {
        vacActivity.tripsActionHandler = navigateToTripsScreenHandler;
    }

    public static void injectTripsNavUtils(VacActivity vacActivity, TripsNavUtils tripsNavUtils) {
        vacActivity.tripsNavUtils = tripsNavUtils;
    }

    public void injectMembers(VacActivity vacActivity) {
        injectTripsActionHandler(vacActivity, this.tripsActionHandlerProvider.get());
        injectTripsNavUtils(vacActivity, this.tripsNavUtilsProvider.get());
    }
}
