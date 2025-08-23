package com.expedia.bookings.activity;

import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TravelerChatActivity_MembersInjector implements InterfaceC53110b<TravelerChatActivity> {
    private final InterfaceC83974a<ChatBotWebViewLauncher> chatBotWebViewLauncherProvider;

    public TravelerChatActivity_MembersInjector(InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a) {
        this.chatBotWebViewLauncherProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TravelerChatActivity> create(InterfaceC83974a<ChatBotWebViewLauncher> interfaceC83974a) {
        return new TravelerChatActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectChatBotWebViewLauncher(TravelerChatActivity travelerChatActivity, ChatBotWebViewLauncher chatBotWebViewLauncher) {
        travelerChatActivity.chatBotWebViewLauncher = chatBotWebViewLauncher;
    }

    public void injectMembers(TravelerChatActivity travelerChatActivity) {
        injectChatBotWebViewLauncher(travelerChatActivity, this.chatBotWebViewLauncherProvider.get());
    }
}
