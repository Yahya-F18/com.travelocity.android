package com.expedia.bookings.dagger;

import com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker;
import com.expedia.bookings.services.chatbot.ChatBotAvailabilityCheckerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideChatBotAvailabilityCheckerFactory implements InterfaceC86007c<ChatBotAvailabilityChecker> {
    private final InterfaceC83974a<ChatBotAvailabilityCheckerImpl> implProvider;

    public AppModule_ProvideChatBotAvailabilityCheckerFactory(InterfaceC83974a<ChatBotAvailabilityCheckerImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideChatBotAvailabilityCheckerFactory create(InterfaceC83974a<ChatBotAvailabilityCheckerImpl> interfaceC83974a) {
        return new AppModule_ProvideChatBotAvailabilityCheckerFactory(interfaceC83974a);
    }

    public static ChatBotAvailabilityChecker provideChatBotAvailabilityChecker(ChatBotAvailabilityCheckerImpl chatBotAvailabilityCheckerImpl) {
        return (ChatBotAvailabilityChecker) C86010f.m270122e(AppModule.INSTANCE.provideChatBotAvailabilityChecker(chatBotAvailabilityCheckerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotAvailabilityChecker get() {
        return provideChatBotAvailabilityChecker(this.implProvider.get());
    }
}
