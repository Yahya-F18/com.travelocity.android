package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class OffersContactHostComponent_Factory implements InterfaceC86007c<OffersContactHostComponent> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserLoginClosedListener> userLoginStateCloseListenerProvider;

    public OffersContactHostComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a4) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.tripsViewDataHandlerProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.userLoginStateCloseListenerProvider = interfaceC83974a4;
    }

    public static OffersContactHostComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a4) {
        return new OffersContactHostComponent_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static OffersContactHostComponent newInstance(TnLEvaluator tnLEvaluator, TripsViewDataHandler tripsViewDataHandler, UserLoginStateChangeListener userLoginStateChangeListener, UserLoginClosedListener userLoginClosedListener) {
        return new OffersContactHostComponent(tnLEvaluator, tripsViewDataHandler, userLoginStateChangeListener, userLoginClosedListener);
    }

    @Override // xt3.InterfaceC83974a
    public OffersContactHostComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.tripsViewDataHandlerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userLoginStateCloseListenerProvider.get());
    }
}
