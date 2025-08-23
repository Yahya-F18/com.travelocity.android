package com.expedia.bookings.androidcommon.aiagent;

import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AIAgentBlockComposer_Factory implements InterfaceC86007c<AIAgentBlockComposer> {
    private final InterfaceC83974a<ChatGptTracking> chatGptTrackingProvider;

    public AIAgentBlockComposer_Factory(InterfaceC83974a<ChatGptTracking> interfaceC83974a) {
        this.chatGptTrackingProvider = interfaceC83974a;
    }

    public static AIAgentBlockComposer_Factory create(InterfaceC83974a<ChatGptTracking> interfaceC83974a) {
        return new AIAgentBlockComposer_Factory(interfaceC83974a);
    }

    public static AIAgentBlockComposer newInstance(ChatGptTracking chatGptTracking) {
        return new AIAgentBlockComposer(chatGptTracking);
    }

    @Override // xt3.InterfaceC83974a
    public AIAgentBlockComposer get() {
        return newInstance(this.chatGptTrackingProvider.get());
    }
}
