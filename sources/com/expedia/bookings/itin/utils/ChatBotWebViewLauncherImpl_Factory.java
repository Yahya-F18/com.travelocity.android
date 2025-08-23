package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ChatBotWebViewLauncherImpl_Factory implements InterfaceC86007c<ChatBotWebViewLauncherImpl> {

    public static final class InstanceHolder {
        private static final ChatBotWebViewLauncherImpl_Factory INSTANCE = new ChatBotWebViewLauncherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ChatBotWebViewLauncherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChatBotWebViewLauncherImpl newInstance() {
        return new ChatBotWebViewLauncherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotWebViewLauncherImpl get() {
        return newInstance();
    }
}
