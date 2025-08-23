package com.expedia.bookings.androidcommon.aiagent.chatgpt;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import kotlin.C33747p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToChatGptActionHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "", "Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;", "action", "Landroid/content/Context;", "context", "Li7/p;", "navController", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;", "entryPoint", "", "handleNavigateToChatGptAction", "(Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;Landroid/content/Context;Li7/p;Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface NavigateToChatGptActionHandler {
    void handleNavigateToChatGptAction(@NotNull NavigateToChatGptAction action, @NotNull Context context, C33747p navController, @NotNull ChatGptEntryPoint entryPoint);
}
