package com.expedia.bookings.chatgpt;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import hy2.C33375v2;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavigateToChatGptActionHandlerImpl_Factory implements InterfaceC86007c<NavigateToChatGptActionHandlerImpl> {
    private final InterfaceC83974a<C33375v2> aiAgentTrackerProvider;
    private final InterfaceC83974a<ChatGptTracking> chatGptTrackerProvider;
    private final InterfaceC83974a<IUserStateManager> iUserStateManagerProvider;
    private final InterfaceC83974a<NavigateToSignInActionHandler> navigateToSignInActionHandlerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;

    public NavigateToChatGptActionHandlerImpl_Factory(InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a, InterfaceC83974a<ChatGptTracking> interfaceC83974a2, InterfaceC83974a<C33375v2> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5) {
        this.navigateToSignInActionHandlerProvider = interfaceC83974a;
        this.chatGptTrackerProvider = interfaceC83974a2;
        this.aiAgentTrackerProvider = interfaceC83974a3;
        this.userLoginStateChangeListenerProvider = interfaceC83974a4;
        this.iUserStateManagerProvider = interfaceC83974a5;
    }

    public static NavigateToChatGptActionHandlerImpl_Factory create(InterfaceC83974a<NavigateToSignInActionHandler> interfaceC83974a, InterfaceC83974a<ChatGptTracking> interfaceC83974a2, InterfaceC83974a<C33375v2> interfaceC83974a3, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a4, InterfaceC83974a<IUserStateManager> interfaceC83974a5) {
        return new NavigateToChatGptActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static NavigateToChatGptActionHandlerImpl newInstance(NavigateToSignInActionHandler navigateToSignInActionHandler, ChatGptTracking chatGptTracking, C33375v2 c33375v2, UserLoginStateChangeListener userLoginStateChangeListener, IUserStateManager iUserStateManager) {
        return new NavigateToChatGptActionHandlerImpl(navigateToSignInActionHandler, chatGptTracking, c33375v2, userLoginStateChangeListener, iUserStateManager);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToChatGptActionHandlerImpl get() {
        return newInstance(this.navigateToSignInActionHandlerProvider.get(), this.chatGptTrackerProvider.get(), this.aiAgentTrackerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.iUserStateManagerProvider.get());
    }
}
