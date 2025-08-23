package com.expedia.profile.communicationpref;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.utils.NotificationManagerCompatProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.webview.WebviewBuilderSource;
import mr3.InterfaceC53110b;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class CommunicationPrefBaseActivity_MembersInjector implements InterfaceC53110b<CommunicationPrefBaseActivity> {
    private final InterfaceC83974a<CommunicationPrefActionHandlerImpl> actionHandlerProvider;
    private final InterfaceC83974a<ChannelFormActionHandler> channelFormActionHandlerProvider;
    private final InterfaceC83974a<NotificationManagerCompatProvider> notificationManagerCompatProvider;
    private final InterfaceC83974a<SignInComponentActionHandlerImpl> signInActionHandlerProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public CommunicationPrefBaseActivity_MembersInjector(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a, InterfaceC83974a<CommunicationPrefActionHandlerImpl> interfaceC83974a2, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a3, InterfaceC83974a<ChannelFormActionHandler> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a7, InterfaceC83974a<InterfaceC77835d> interfaceC83974a8, InterfaceC83974a<NotificationManagerCompatProvider> interfaceC83974a9) {
        this.upContextProvider = interfaceC83974a;
        this.actionHandlerProvider = interfaceC83974a2;
        this.signInActionHandlerProvider = interfaceC83974a3;
        this.channelFormActionHandlerProvider = interfaceC83974a4;
        this.userStateManagerProvider = interfaceC83974a5;
        this.userLoginStateChangeListenerProvider = interfaceC83974a6;
        this.webviewBuilderSourceProvider = interfaceC83974a7;
        this.signalProvider = interfaceC83974a8;
        this.notificationManagerCompatProvider = interfaceC83974a9;
    }

    public static InterfaceC53110b<CommunicationPrefBaseActivity> create(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a, InterfaceC83974a<CommunicationPrefActionHandlerImpl> interfaceC83974a2, InterfaceC83974a<SignInComponentActionHandlerImpl> interfaceC83974a3, InterfaceC83974a<ChannelFormActionHandler> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a6, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a7, InterfaceC83974a<InterfaceC77835d> interfaceC83974a8, InterfaceC83974a<NotificationManagerCompatProvider> interfaceC83974a9) {
        return new CommunicationPrefBaseActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectActionHandler(CommunicationPrefBaseActivity communicationPrefBaseActivity, CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl) {
        communicationPrefBaseActivity.actionHandler = communicationPrefActionHandlerImpl;
    }

    public static void injectChannelFormActionHandler(CommunicationPrefBaseActivity communicationPrefBaseActivity, ChannelFormActionHandler channelFormActionHandler) {
        communicationPrefBaseActivity.channelFormActionHandler = channelFormActionHandler;
    }

    public static void injectNotificationManagerCompatProvider(CommunicationPrefBaseActivity communicationPrefBaseActivity, NotificationManagerCompatProvider notificationManagerCompatProvider) {
        communicationPrefBaseActivity.notificationManagerCompatProvider = notificationManagerCompatProvider;
    }

    public static void injectSignInActionHandler(CommunicationPrefBaseActivity communicationPrefBaseActivity, SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        communicationPrefBaseActivity.signInActionHandler = signInComponentActionHandlerImpl;
    }

    public static void injectSignalProvider(CommunicationPrefBaseActivity communicationPrefBaseActivity, InterfaceC77835d interfaceC77835d) {
        communicationPrefBaseActivity.signalProvider = interfaceC77835d;
    }

    public static void injectUpContextProvider(CommunicationPrefBaseActivity communicationPrefBaseActivity, UniversalProfileContextProvider universalProfileContextProvider) {
        communicationPrefBaseActivity.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUserLoginStateChangeListener(CommunicationPrefBaseActivity communicationPrefBaseActivity, UserLoginStateChangeListener userLoginStateChangeListener) {
        communicationPrefBaseActivity.userLoginStateChangeListener = userLoginStateChangeListener;
    }

    public static void injectUserStateManager(CommunicationPrefBaseActivity communicationPrefBaseActivity, IUserStateManager iUserStateManager) {
        communicationPrefBaseActivity.userStateManager = iUserStateManager;
    }

    public static void injectWebviewBuilderSource(CommunicationPrefBaseActivity communicationPrefBaseActivity, WebviewBuilderSource webviewBuilderSource) {
        communicationPrefBaseActivity.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(CommunicationPrefBaseActivity communicationPrefBaseActivity) {
        injectUpContextProvider(communicationPrefBaseActivity, this.upContextProvider.get());
        injectActionHandler(communicationPrefBaseActivity, this.actionHandlerProvider.get());
        injectSignInActionHandler(communicationPrefBaseActivity, this.signInActionHandlerProvider.get());
        injectChannelFormActionHandler(communicationPrefBaseActivity, this.channelFormActionHandlerProvider.get());
        injectUserStateManager(communicationPrefBaseActivity, this.userStateManagerProvider.get());
        injectUserLoginStateChangeListener(communicationPrefBaseActivity, this.userLoginStateChangeListenerProvider.get());
        injectWebviewBuilderSource(communicationPrefBaseActivity, this.webviewBuilderSourceProvider.get());
        injectSignalProvider(communicationPrefBaseActivity, this.signalProvider.get());
        injectNotificationManagerCompatProvider(communicationPrefBaseActivity, this.notificationManagerCompatProvider.get());
    }
}
