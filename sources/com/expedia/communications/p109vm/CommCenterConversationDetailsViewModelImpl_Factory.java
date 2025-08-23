package com.expedia.communications.p109vm;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import tj0.InterfaceC72640c0;
import ur1.C76257d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommCenterConversationDetailsViewModelImpl_Factory implements InterfaceC86007c<CommCenterConversationDetailsViewModelImpl> {
    private final InterfaceC83974a<C76257d> commCenterClickProvider;
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangedModelProvider;

    public CommCenterConversationDetailsViewModelImpl_Factory(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<C76257d> interfaceC83974a2, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        this.userLoginStateChangedModelProvider = interfaceC83974a;
        this.commCenterClickProvider = interfaceC83974a2;
        this.communicationCenterTrackingProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
    }

    public static CommCenterConversationDetailsViewModelImpl_Factory create(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<C76257d> interfaceC83974a2, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        return new CommCenterConversationDetailsViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CommCenterConversationDetailsViewModelImpl newInstance(UserLoginStateChangeListener userLoginStateChangeListener, C76257d c76257d, CommunicationCenterTracking communicationCenterTracking, InterfaceC72640c0 interfaceC72640c0) {
        return new CommCenterConversationDetailsViewModelImpl(userLoginStateChangeListener, c76257d, communicationCenterTracking, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public CommCenterConversationDetailsViewModelImpl get() {
        return newInstance(this.userLoginStateChangedModelProvider.get(), this.commCenterClickProvider.get(), this.communicationCenterTrackingProvider.get(), this.rumTrackerProvider.get());
    }
}
