package com.expedia.bookings.androidcommon.aiagent;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AIAgentLazyBlockComposer_Factory implements InterfaceC86007c<AIAgentLazyBlockComposer> {
    private final InterfaceC83974a<AIAgentBlockComposer> composerProvider;

    public AIAgentLazyBlockComposer_Factory(InterfaceC83974a<AIAgentBlockComposer> interfaceC83974a) {
        this.composerProvider = interfaceC83974a;
    }

    public static AIAgentLazyBlockComposer_Factory create(InterfaceC83974a<AIAgentBlockComposer> interfaceC83974a) {
        return new AIAgentLazyBlockComposer_Factory(interfaceC83974a);
    }

    public static AIAgentLazyBlockComposer newInstance(AIAgentBlockComposer aIAgentBlockComposer) {
        return new AIAgentLazyBlockComposer(aIAgentBlockComposer);
    }

    @Override // xt3.InterfaceC83974a
    public AIAgentLazyBlockComposer get() {
        return newInstance(this.composerProvider.get());
    }
}
