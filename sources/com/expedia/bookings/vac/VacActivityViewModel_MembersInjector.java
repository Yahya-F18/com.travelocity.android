package com.expedia.bookings.vac;

import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class VacActivityViewModel_MembersInjector implements InterfaceC53110b<VacActivityViewModel> {
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public VacActivityViewModel_MembersInjector(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.posInfoProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<VacActivityViewModel> create(InterfaceC83974a<IPOSInfoProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new VacActivityViewModel_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectPosInfoProvider(VacActivityViewModel vacActivityViewModel, IPOSInfoProvider iPOSInfoProvider) {
        vacActivityViewModel.posInfoProvider = iPOSInfoProvider;
    }

    public static void injectTnlEvaluator(VacActivityViewModel vacActivityViewModel, TnLEvaluator tnLEvaluator) {
        vacActivityViewModel.tnlEvaluator = tnLEvaluator;
    }

    public void injectMembers(VacActivityViewModel vacActivityViewModel) {
        injectPosInfoProvider(vacActivityViewModel, this.posInfoProvider.get());
        injectTnlEvaluator(vacActivityViewModel, this.tnlEvaluatorProvider.get());
    }
}
