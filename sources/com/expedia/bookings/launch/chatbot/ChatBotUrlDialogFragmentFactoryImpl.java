package com.expedia.bookings.launch.chatbot;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotUrlDialogFragmentFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactoryImpl;", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentFactory;", "<init>", "()V", "create", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragment;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ChatBotUrlDialogFragmentFactoryImpl implements ChatBotUrlDialogFragmentFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentFactory
    @NotNull
    public ChatBotUrlDialogFragment create() {
        ChatBotUrlDialogFragment chatBotUrlDialogFragment = new ChatBotUrlDialogFragment();
        chatBotUrlDialogFragment.setArguments(new ChatBotUrlDialogFragmentArgs("App.LaunchScreen", "App.LS", "FAB", false, 8, null).toBundle());
        return chatBotUrlDialogFragment;
    }
}
