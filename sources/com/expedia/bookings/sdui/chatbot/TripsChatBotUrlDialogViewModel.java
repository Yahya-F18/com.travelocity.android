package com.expedia.bookings.sdui.chatbot;

import com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragmentViewModel;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsChatBotUrlDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/chatbot/TripsChatBotUrlDialogViewModel;", "Lcom/expedia/bookings/androidcommon/chatbot/AbstractChatBotUrlDialogFragmentViewModel;", "<init>", "()V", "loadChatBotUrl", "", "title", "", "pageName", "intentArguments", "", "Lcom/expedia/bookings/data/sdui/SDUIIntentArgument;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TripsChatBotUrlDialogViewModel extends AbstractChatBotUrlDialogFragmentViewModel {
    public static final int $stable = 0;

    public abstract void loadChatBotUrl(@NotNull String title, @NotNull String pageName, @NotNull List<SDUIIntentArgument> intentArguments);
}
