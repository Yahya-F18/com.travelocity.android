package com.expedia.bookings.launch.chatbot;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ChatBotUrlDialogFragmentFactoryImpl_Factory implements InterfaceC86007c<ChatBotUrlDialogFragmentFactoryImpl> {

    public static final class InstanceHolder {
        private static final ChatBotUrlDialogFragmentFactoryImpl_Factory INSTANCE = new ChatBotUrlDialogFragmentFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ChatBotUrlDialogFragmentFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChatBotUrlDialogFragmentFactoryImpl newInstance() {
        return new ChatBotUrlDialogFragmentFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ChatBotUrlDialogFragmentFactoryImpl get() {
        return newInstance();
    }
}
