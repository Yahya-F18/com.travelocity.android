package com.expedia.bookings.engagement.viewmodel;

import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelTriviaActivityViewModelImpl_Factory implements InterfaceC86007c<TravelTriviaActivityViewModelImpl> {
    private final InterfaceC83974a<UserLoginClosedListener> userLoginClosedListenerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public TravelTriviaActivityViewModelImpl_Factory(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3) {
        this.userLoginStateChangeListenerProvider = interfaceC83974a;
        this.userLoginClosedListenerProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
    }

    public static TravelTriviaActivityViewModelImpl_Factory create(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a2, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a3) {
        return new TravelTriviaActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TravelTriviaActivityViewModelImpl newInstance(UserLoginStateChangeListener userLoginStateChangeListener, UserLoginClosedListener userLoginClosedListener, IBaseUserStateManager iBaseUserStateManager) {
        return new TravelTriviaActivityViewModelImpl(userLoginStateChangeListener, userLoginClosedListener, iBaseUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public TravelTriviaActivityViewModelImpl get() {
        return newInstance(this.userLoginStateChangeListenerProvider.get(), this.userLoginClosedListenerProvider.get(), this.userStateManagerProvider.get());
    }
}
