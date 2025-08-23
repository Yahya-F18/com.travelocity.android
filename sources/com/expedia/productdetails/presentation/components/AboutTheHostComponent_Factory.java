package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AboutTheHostComponent_Factory implements InterfaceC86007c<AboutTheHostComponent> {
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<TripsViewDataHandler> tripsViewDataHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<UserLoginClosedListener> userLoginStateCloseListenerProvider;

    public AboutTheHostComponent_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a4, InterfaceC83974a<InterfaceC77835d> interfaceC83974a5) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.tripsViewDataHandlerProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.userLoginStateCloseListenerProvider = interfaceC83974a4;
        this.signalProvider = interfaceC83974a5;
    }

    public static AboutTheHostComponent_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<TripsViewDataHandler> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a4, InterfaceC83974a<InterfaceC77835d> interfaceC83974a5) {
        return new AboutTheHostComponent_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AboutTheHostComponent newInstance(TnLEvaluator tnLEvaluator, TripsViewDataHandler tripsViewDataHandler, UserLoginStateChangeListener userLoginStateChangeListener, UserLoginClosedListener userLoginClosedListener, InterfaceC77835d interfaceC77835d) {
        return new AboutTheHostComponent(tnLEvaluator, tripsViewDataHandler, userLoginStateChangeListener, userLoginClosedListener, interfaceC77835d);
    }

    @Override // xt3.InterfaceC83974a
    public AboutTheHostComponent get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.tripsViewDataHandlerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.userLoginStateCloseListenerProvider.get(), this.signalProvider.get());
    }
}
