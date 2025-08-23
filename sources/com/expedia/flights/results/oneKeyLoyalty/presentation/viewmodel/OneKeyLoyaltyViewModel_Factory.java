package com.expedia.flights.results.oneKeyLoyalty.presentation.viewmodel;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.flights.results.oneKeyLoyalty.domain.useCases.DisplayOneKeyContentUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneKeyLoyaltyViewModel_Factory implements InterfaceC86007c<OneKeyLoyaltyViewModel> {
    private final InterfaceC83974a<DisplayOneKeyContentUseCase> displayOneKeyContentUseCaseProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public OneKeyLoyaltyViewModel_Factory(InterfaceC83974a<DisplayOneKeyContentUseCase> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2) {
        this.displayOneKeyContentUseCaseProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
    }

    public static OneKeyLoyaltyViewModel_Factory create(InterfaceC83974a<DisplayOneKeyContentUseCase> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2) {
        return new OneKeyLoyaltyViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OneKeyLoyaltyViewModel newInstance(DisplayOneKeyContentUseCase displayOneKeyContentUseCase, UserLoginStateChangeListener userLoginStateChangeListener) {
        return new OneKeyLoyaltyViewModel(displayOneKeyContentUseCase, userLoginStateChangeListener);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyLoyaltyViewModel get() {
        return newInstance(this.displayOneKeyContentUseCaseProvider.get(), this.userLoginStateChangeListenerProvider.get());
    }
}
