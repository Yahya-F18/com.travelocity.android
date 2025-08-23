package com.expedia.bookings.inbox;

import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class InboxVrboFragment_MembersInjector implements InterfaceC53110b<InboxVrboFragment> {
    private final InterfaceC83974a<CommunicationCenterTracking> communicationCenterTrackingProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public InboxVrboFragment_MembersInjector(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4) {
        this.navUtilsWrapperProvider = interfaceC83974a;
        this.userLoginStateChangeListenerProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.communicationCenterTrackingProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<InboxVrboFragment> create(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4) {
        return new InboxVrboFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectCommunicationCenterTracking(InboxVrboFragment inboxVrboFragment, CommunicationCenterTracking communicationCenterTracking) {
        inboxVrboFragment.communicationCenterTracking = communicationCenterTracking;
    }

    public static void injectNavUtilsWrapper(InboxVrboFragment inboxVrboFragment, NavUtilsWrapper navUtilsWrapper) {
        inboxVrboFragment.navUtilsWrapper = navUtilsWrapper;
    }

    public static void injectTnLEvaluator(InboxVrboFragment inboxVrboFragment, TnLEvaluator tnLEvaluator) {
        inboxVrboFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUserLoginStateChangeListener(InboxVrboFragment inboxVrboFragment, UserLoginStateChangeListener userLoginStateChangeListener) {
        inboxVrboFragment.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public void injectMembers(InboxVrboFragment inboxVrboFragment) {
        injectNavUtilsWrapper(inboxVrboFragment, this.navUtilsWrapperProvider.get());
        injectUserLoginStateChangeListener(inboxVrboFragment, this.userLoginStateChangeListenerProvider.get());
        injectTnLEvaluator(inboxVrboFragment, this.tnLEvaluatorProvider.get());
        injectCommunicationCenterTracking(inboxVrboFragment, this.communicationCenterTrackingProvider.get());
    }
}
