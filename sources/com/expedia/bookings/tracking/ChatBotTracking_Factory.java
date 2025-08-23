package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChatBotTracking_Factory implements InterfaceC86007c<ChatBotTracking> {

    public static final class InstanceHolder {
        private static final ChatBotTracking_Factory INSTANCE = new ChatBotTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static ChatBotTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChatBotTracking newInstance() {
        return new ChatBotTracking();
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotTracking get() {
        return newInstance();
    }
}
