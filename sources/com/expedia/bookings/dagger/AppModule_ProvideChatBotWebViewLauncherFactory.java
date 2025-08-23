package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.ChatBotWebViewLauncher;
import com.expedia.bookings.itin.utils.ChatBotWebViewLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideChatBotWebViewLauncherFactory implements InterfaceC86007c<ChatBotWebViewLauncher> {
    private final InterfaceC83974a<ChatBotWebViewLauncherImpl> implProvider;

    public AppModule_ProvideChatBotWebViewLauncherFactory(InterfaceC83974a<ChatBotWebViewLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideChatBotWebViewLauncherFactory create(InterfaceC83974a<ChatBotWebViewLauncherImpl> interfaceC83974a) {
        return new AppModule_ProvideChatBotWebViewLauncherFactory(interfaceC83974a);
    }

    public static ChatBotWebViewLauncher provideChatBotWebViewLauncher(ChatBotWebViewLauncherImpl chatBotWebViewLauncherImpl) {
        return (ChatBotWebViewLauncher) C86010f.m270122e(AppModule.INSTANCE.provideChatBotWebViewLauncher(chatBotWebViewLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotWebViewLauncher get() {
        return provideChatBotWebViewLauncher(this.implProvider.get());
    }
}
