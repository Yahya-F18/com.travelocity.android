package com.expedia.bookings.creditcard.presentation.digitalwallet;

import androidx.view.C4135s0;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.creditcard.utils.logger.OKCCEventLogger;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import com.expedia.creditcard.wallet.domain.repository.CreditCardWalletRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CreditCardDigitalWalletViewModel_Factory implements InterfaceC86007c<CreditCardDigitalWalletViewModel> {
    private final InterfaceC83974a<CreditCardWalletRepository> digitalWalletRepositoryProvider;
    private final InterfaceC83974a<OKCCEventLogger> okccEventLoggerProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<CreditCardAnalyticsTracking> trackingProvider;

    public CreditCardDigitalWalletViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CreditCardWalletRepository> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<OKCCEventLogger> interfaceC83974a4, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a5) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.digitalWalletRepositoryProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.okccEventLoggerProvider = interfaceC83974a4;
        this.trackingProvider = interfaceC83974a5;
    }

    public static CreditCardDigitalWalletViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CreditCardWalletRepository> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<OKCCEventLogger> interfaceC83974a4, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a5) {
        return new CreditCardDigitalWalletViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CreditCardDigitalWalletViewModel newInstance(C4135s0 c4135s0, CreditCardWalletRepository creditCardWalletRepository, PointOfSaleSource pointOfSaleSource, OKCCEventLogger oKCCEventLogger) {
        return new CreditCardDigitalWalletViewModel(c4135s0, creditCardWalletRepository, pointOfSaleSource, oKCCEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardDigitalWalletViewModel get() {
        CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModelNewInstance = newInstance(this.savedStateHandleProvider.get(), this.digitalWalletRepositoryProvider.get(), this.pointOfSaleSourceProvider.get(), this.okccEventLoggerProvider.get());
        CreditCardDigitalWalletViewModel_MembersInjector.injectTracking(creditCardDigitalWalletViewModelNewInstance, this.trackingProvider.get());
        return creditCardDigitalWalletViewModelNewInstance;
    }
}
