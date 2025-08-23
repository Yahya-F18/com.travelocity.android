package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.androidcommon.uilistitem.AIAgentType;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToChatGptAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "<init>", "()V", Constants.INITIAL_PROMPT_FOR_CHAT, "", "aiAgentType", "Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentType;", "setInitialPrompt", "", "prompt", "getInitialPrompt", "setAIAgentType", "agentType", "getAIAgentType", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigateToChatGptAction implements NavigateFromStorefrontAction {

    @NotNull
    public static final NavigateToChatGptAction INSTANCE = new NavigateToChatGptAction();

    @NotNull
    private static String initialPrompt = "";

    @NotNull
    private static AIAgentType aiAgentType = AIAgentType.AI_AGENT;
    public static final int $stable = 8;

    private NavigateToChatGptAction() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof NavigateToChatGptAction);
    }

    @NotNull
    public final AIAgentType getAIAgentType() {
        return aiAgentType;
    }

    @NotNull
    public final String getInitialPrompt() {
        return initialPrompt;
    }

    public int hashCode() {
        return 92401414;
    }

    public final void setAIAgentType(@NotNull AIAgentType agentType) {
        Intrinsics.checkNotNullParameter(agentType, "agentType");
        aiAgentType = agentType;
    }

    public final void setInitialPrompt(@NotNull String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        initialPrompt = prompt;
    }

    @NotNull
    public String toString() {
        return "NavigateToChatGptAction";
    }
}
