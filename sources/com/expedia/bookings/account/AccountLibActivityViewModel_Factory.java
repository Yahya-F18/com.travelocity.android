package com.expedia.bookings.account;

import com.expedia.account.AccountViewViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.AuthRefreshStatus;
import com.expedia.bookings.tracking.AuthenticationTracking;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountLibActivityViewModel_Factory implements InterfaceC86007c<AccountLibActivityViewModel> {
    private final InterfaceC83974a<AccountViewViewModel> accountViewViewModelProvider;
    private final InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> authRefreshStatusSubjectProvider;
    private final InterfaceC83974a<AuthenticationTracking> authenticationTrackingProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> configProvider;
    private final InterfaceC83974a<SystemEvent> eventProvider;
    private final InterfaceC83974a<SystemEvent> oneTapEventProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public AccountLibActivityViewModel_Factory(InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<AuthenticationTracking> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5, InterfaceC83974a<SystemEvent> interfaceC83974a6, InterfaceC83974a<AccountViewViewModel> interfaceC83974a7, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a8) {
        this.authRefreshStatusSubjectProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.authenticationTrackingProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
        this.eventProvider = interfaceC83974a5;
        this.oneTapEventProvider = interfaceC83974a6;
        this.accountViewViewModelProvider = interfaceC83974a7;
        this.configProvider = interfaceC83974a8;
    }

    public static AccountLibActivityViewModel_Factory create(InterfaceC83974a<AbstractC78335e<AuthRefreshStatus>> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<AuthenticationTracking> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5, InterfaceC83974a<SystemEvent> interfaceC83974a6, InterfaceC83974a<AccountViewViewModel> interfaceC83974a7, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a8) {
        return new AccountLibActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static AccountLibActivityViewModel newInstance(AbstractC78335e<AuthRefreshStatus> abstractC78335e, StringSource stringSource, AuthenticationTracking authenticationTracking, SystemEventLogger systemEventLogger, SystemEvent systemEvent, SystemEvent systemEvent2, AccountViewViewModel accountViewViewModel, BaseFeatureConfiguration baseFeatureConfiguration) {
        return new AccountLibActivityViewModel(abstractC78335e, stringSource, authenticationTracking, systemEventLogger, systemEvent, systemEvent2, accountViewViewModel, baseFeatureConfiguration);
    }

    @Override // xt3.InterfaceC83974a
    public AccountLibActivityViewModel get() {
        return newInstance(this.authRefreshStatusSubjectProvider.get(), this.stringSourceProvider.get(), this.authenticationTrackingProvider.get(), this.systemEventLoggerProvider.get(), this.eventProvider.get(), this.oneTapEventProvider.get(), this.accountViewViewModelProvider.get(), this.configProvider.get());
    }
}
