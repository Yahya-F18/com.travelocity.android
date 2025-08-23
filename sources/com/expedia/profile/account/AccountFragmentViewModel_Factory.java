package com.expedia.profile.account;

import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.transformer.upComposeElements.CopyrightDataProvider;
import com.expedia.util.SystemTimeSource;
import java.util.Set;
import tj0.InterfaceC72640c0;
import tm.UniversalProfileDashboardMessagingCard;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountFragmentViewModel_Factory implements InterfaceC86007c<AccountFragmentViewModel> {
    private final InterfaceC83974a<AccountActionHandlerImpl> actionHandlerImplProvider;
    private final InterfaceC83974a<AffiliateTokenSource> affiliateTokenSourceProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<CopyrightDataProvider> copyrightDataProvider;
    private final InterfaceC83974a<Set<UniversalProfileDashboardMessagingCard>> debugCardsProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public AccountFragmentViewModel_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a2, InterfaceC83974a<Set<UniversalProfileDashboardMessagingCard>> interfaceC83974a3, InterfaceC83974a<CopyrightDataProvider> interfaceC83974a4, InterfaceC83974a<AccountActionHandlerImpl> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<UserState> interfaceC83974a7, InterfaceC83974a<SystemTimeSource> interfaceC83974a8, InterfaceC83974a<AbstractC84087k0> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a11) {
        this.contextInputProvider = interfaceC83974a;
        this.upContextProvider = interfaceC83974a2;
        this.debugCardsProvider = interfaceC83974a3;
        this.copyrightDataProvider = interfaceC83974a4;
        this.actionHandlerImplProvider = interfaceC83974a5;
        this.userLoginStateChangeListenerProvider = interfaceC83974a6;
        this.userStateManagerProvider = interfaceC83974a7;
        this.systemTimeSourceProvider = interfaceC83974a8;
        this.ioCoroutineDispatcherProvider = interfaceC83974a9;
        this.rumTrackerProvider = interfaceC83974a10;
        this.affiliateTokenSourceProvider = interfaceC83974a11;
    }

    public static AccountFragmentViewModel_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a2, InterfaceC83974a<Set<UniversalProfileDashboardMessagingCard>> interfaceC83974a3, InterfaceC83974a<CopyrightDataProvider> interfaceC83974a4, InterfaceC83974a<AccountActionHandlerImpl> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<UserState> interfaceC83974a7, InterfaceC83974a<SystemTimeSource> interfaceC83974a8, InterfaceC83974a<AbstractC84087k0> interfaceC83974a9, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a10, InterfaceC83974a<AffiliateTokenSource> interfaceC83974a11) {
        return new AccountFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static AccountFragmentViewModel newInstance(BexApiContextInputProvider bexApiContextInputProvider, UniversalProfileContextProvider universalProfileContextProvider, Set<UniversalProfileDashboardMessagingCard> set, CopyrightDataProvider copyrightDataProvider, AccountActionHandlerImpl accountActionHandlerImpl, UserLoginStateChangeListener userLoginStateChangeListener, UserState userState, SystemTimeSource systemTimeSource, AbstractC84087k0 abstractC84087k0, InterfaceC72640c0 interfaceC72640c0, AffiliateTokenSource affiliateTokenSource) {
        return new AccountFragmentViewModel(bexApiContextInputProvider, universalProfileContextProvider, set, copyrightDataProvider, accountActionHandlerImpl, userLoginStateChangeListener, userState, systemTimeSource, abstractC84087k0, interfaceC72640c0, affiliateTokenSource);
    }

    @Override // xt3.InterfaceC83974a
    public AccountFragmentViewModel get() {
        return newInstance(this.contextInputProvider.get(), this.upContextProvider.get(), this.debugCardsProvider.get(), this.copyrightDataProvider.get(), this.actionHandlerImplProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userStateManagerProvider.get(), this.systemTimeSourceProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.rumTrackerProvider.get(), this.affiliateTokenSourceProvider.get());
    }
}
