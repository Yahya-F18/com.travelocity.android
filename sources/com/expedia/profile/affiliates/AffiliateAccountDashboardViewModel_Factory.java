package com.expedia.profile.affiliates;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AffiliateAccountDashboardViewModel_Factory implements InterfaceC86007c<AffiliateAccountDashboardViewModel> {
    private final InterfaceC83974a<AffiliateAccountDashBoardRepository> affiliateAccountDashBoardRepositoryProvider;
    private final InterfaceC83974a<DashboardQualtricsSurveyImpl> dashboardQualtricsSurveyImplProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public AffiliateAccountDashboardViewModel_Factory(InterfaceC83974a<AffiliateAccountDashBoardRepository> interfaceC83974a, InterfaceC83974a<DashboardQualtricsSurveyImpl> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.affiliateAccountDashBoardRepositoryProvider = interfaceC83974a;
        this.dashboardQualtricsSurveyImplProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static AffiliateAccountDashboardViewModel_Factory create(InterfaceC83974a<AffiliateAccountDashBoardRepository> interfaceC83974a, InterfaceC83974a<DashboardQualtricsSurveyImpl> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new AffiliateAccountDashboardViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AffiliateAccountDashboardViewModel newInstance(AffiliateAccountDashBoardRepository affiliateAccountDashBoardRepository, DashboardQualtricsSurveyImpl dashboardQualtricsSurveyImpl, TnLEvaluator tnLEvaluator) {
        return new AffiliateAccountDashboardViewModel(affiliateAccountDashBoardRepository, dashboardQualtricsSurveyImpl, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AffiliateAccountDashboardViewModel get() {
        return newInstance(this.affiliateAccountDashBoardRepositoryProvider.get(), this.dashboardQualtricsSurveyImplProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
