package com.expedia.bookings.androidcommon.chatbot;

import android.content.DialogInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotDialogListener.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/chatbot/ChatBotDialogListener;", "", "onChatBotUrlLoaded", "", "dialog", "Landroid/content/DialogInterface;", "url", "", "title", "pageName", "trackingPageName", "onError", "t", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ChatBotDialogListener {
    void onChatBotUrlLoaded(DialogInterface dialog, @NotNull String url, @NotNull String title, @NotNull String pageName, String trackingPageName);

    void onError(DialogInterface dialog, @NotNull Throwable t14);
}
