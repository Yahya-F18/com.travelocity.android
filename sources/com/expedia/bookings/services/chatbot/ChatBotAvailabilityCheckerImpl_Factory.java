package com.expedia.bookings.services.chatbot;

import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChatBotAvailabilityCheckerImpl_Factory implements InterfaceC86007c<ChatBotAvailabilityCheckerImpl> {
    private final InterfaceC83974a<ChatBotRepo> chatBotRepoProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;

    public ChatBotAvailabilityCheckerImpl_Factory(InterfaceC83974a<FeatureSource> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<ChatBotRepo> interfaceC83974a3) {
        this.featureSourceProvider = interfaceC83974a;
        this.coroutineDispatcherProvider = interfaceC83974a2;
        this.chatBotRepoProvider = interfaceC83974a3;
    }

    public static ChatBotAvailabilityCheckerImpl_Factory create(InterfaceC83974a<FeatureSource> interfaceC83974a, InterfaceC83974a<AbstractC84087k0> interfaceC83974a2, InterfaceC83974a<ChatBotRepo> interfaceC83974a3) {
        return new ChatBotAvailabilityCheckerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ChatBotAvailabilityCheckerImpl newInstance(FeatureSource featureSource, AbstractC84087k0 abstractC84087k0, ChatBotRepo chatBotRepo) {
        return new ChatBotAvailabilityCheckerImpl(featureSource, abstractC84087k0, chatBotRepo);
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotAvailabilityCheckerImpl get() {
        return newInstance(this.featureSourceProvider.get(), this.coroutineDispatcherProvider.get(), this.chatBotRepoProvider.get());
    }
}
