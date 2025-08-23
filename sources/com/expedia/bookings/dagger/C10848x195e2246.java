package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationPricingRewardsLinkViewModelImpl$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10848x195e2246 implements InterfaceC86007c<ItinConfirmationPricingRewardsLinkViewModel> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinPricingRewardsRouter> pricingRewardsRouterProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<SystemEvent> rewardsLinkAvailabilityEventProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateProvider;

    public C10848x195e2246(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a3, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<SystemEvent> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.pricingRewardsRouterProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.confirmationTrackingProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.rewardsLinkAvailabilityEventProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
    }

    public static C10848x195e2246 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a3, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<SystemEvent> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        return new C10848x195e2246(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    /* renamed from: provideHotelItinConfirmationPricingRewardsLinkViewModelImpl$trips_release */
    public static ItinConfirmationPricingRewardsLinkViewModel m40737xb5085d66(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepository itinConfirmationRepository, ItinIdentifier itinIdentifier, ItinPricingRewardsRouter itinPricingRewardsRouter, IBaseUserStateManager iBaseUserStateManager, ItinConfirmationTracking itinConfirmationTracking, StringSource stringSource, SystemEvent systemEvent, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return (ItinConfirmationPricingRewardsLinkViewModel) C86010f.m270122e(itinConfirmationScreenModule.m40726xb5085d66(itinConfirmationRepository, itinIdentifier, itinPricingRewardsRouter, iBaseUserStateManager, itinConfirmationTracking, stringSource, systemEvent, systemEventLogger, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationPricingRewardsLinkViewModel get() {
        return m40737xb5085d66(this.module, this.repositoryProvider.get(), this.itinIdentifierProvider.get(), this.pricingRewardsRouterProvider.get(), this.userStateProvider.get(), this.confirmationTrackingProvider.get(), this.stringSourceProvider.get(), this.rewardsLinkAvailabilityEventProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
