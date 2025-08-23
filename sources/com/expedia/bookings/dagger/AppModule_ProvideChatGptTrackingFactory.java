package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.expedia.bookings.tracking.ChatGptTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideChatGptTrackingFactory implements InterfaceC86007c<ChatGptTracking> {
    private final InterfaceC83974a<ChatGptTrackingImpl> chatGptTrackingProvider;

    public AppModule_ProvideChatGptTrackingFactory(InterfaceC83974a<ChatGptTrackingImpl> interfaceC83974a) {
        this.chatGptTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideChatGptTrackingFactory create(InterfaceC83974a<ChatGptTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvideChatGptTrackingFactory(interfaceC83974a);
    }

    public static ChatGptTracking provideChatGptTracking(ChatGptTrackingImpl chatGptTrackingImpl) {
        return (ChatGptTracking) C86010f.m270122e(AppModule.INSTANCE.provideChatGptTracking(chatGptTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ChatGptTracking get() {
        return provideChatGptTracking(this.chatGptTrackingProvider.get());
    }
}
