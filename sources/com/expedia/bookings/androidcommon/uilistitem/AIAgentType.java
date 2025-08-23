package com.expedia.bookings.androidcommon.uilistitem;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AIAgentEntryItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentType;", "", "<init>", "(Ljava/lang/String;I)V", "ROMIE", "CHAT_GPT", "AI_AGENT", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AIAgentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIAgentType[] $VALUES;
    public static final AIAgentType ROMIE = new AIAgentType("ROMIE", 0);
    public static final AIAgentType CHAT_GPT = new AIAgentType("CHAT_GPT", 1);
    public static final AIAgentType AI_AGENT = new AIAgentType("AI_AGENT", 2);

    private static final /* synthetic */ AIAgentType[] $values() {
        return new AIAgentType[]{ROMIE, CHAT_GPT, AI_AGENT};
    }

    static {
        AIAgentType[] aIAgentTypeArr$values = $values();
        $VALUES = aIAgentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(aIAgentTypeArr$values);
    }

    private AIAgentType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AIAgentType> getEntries() {
        return $ENTRIES;
    }

    public static AIAgentType valueOf(String str) {
        return (AIAgentType) Enum.valueOf(AIAgentType.class, str);
    }

    public static AIAgentType[] values() {
        return (AIAgentType[]) $VALUES.clone();
    }
}
