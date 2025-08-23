package com.expedia.profile.helpfeedback;

import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class HelpFeedbackBaseActivity_MembersInjector implements InterfaceC53110b<HelpFeedbackBaseActivity> {
    private final InterfaceC83974a<ChatBotWebViewLauncher> p0Provider;
    private final InterfaceC83974a<SnackbarProvider> snackbarProvider;

    public HelpFeedbackBaseActivity_MembersInjector(InterfaceC83974a<SnackbarProvider> interfaceC83974a, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a2) {
        this.snackbarProvider = interfaceC83974a;
        this.p0Provider = interfaceC83974a2;
    }

    public static InterfaceC53110b<HelpFeedbackBaseActivity> create(InterfaceC83974a<SnackbarProvider> interfaceC83974a, InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a2) {
        return new HelpFeedbackBaseActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectSetChatBotWebViewLauncher(HelpFeedbackBaseActivity helpFeedbackBaseActivity, ChatBotWebViewLauncher chatBotWebViewLauncher) {
        helpFeedbackBaseActivity.setChatBotWebViewLauncher(chatBotWebViewLauncher);
    }

    public static void injectSnackbarProvider(HelpFeedbackBaseActivity helpFeedbackBaseActivity, SnackbarProvider snackbarProvider) {
        helpFeedbackBaseActivity.snackbarProvider = snackbarProvider;
    }

    public void injectMembers(HelpFeedbackBaseActivity helpFeedbackBaseActivity) {
        injectSnackbarProvider(helpFeedbackBaseActivity, this.snackbarProvider.get());
        injectSetChatBotWebViewLauncher(helpFeedbackBaseActivity, this.p0Provider.get());
    }
}
