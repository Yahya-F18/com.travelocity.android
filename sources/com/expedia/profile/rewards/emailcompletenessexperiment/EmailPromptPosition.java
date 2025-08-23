package com.expedia.profile.rewards.emailcompletenessexperiment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EmailPromptPosition.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "", "<init>", "(Ljava/lang/String;I)V", "ABOVE_BENEFITS_DROPDOWN", "BELOW_TIER_PROGRESSION", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EmailPromptPosition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EmailPromptPosition[] $VALUES;
    public static final EmailPromptPosition ABOVE_BENEFITS_DROPDOWN = new EmailPromptPosition("ABOVE_BENEFITS_DROPDOWN", 0);
    public static final EmailPromptPosition BELOW_TIER_PROGRESSION = new EmailPromptPosition("BELOW_TIER_PROGRESSION", 1);

    private static final /* synthetic */ EmailPromptPosition[] $values() {
        return new EmailPromptPosition[]{ABOVE_BENEFITS_DROPDOWN, BELOW_TIER_PROGRESSION};
    }

    static {
        EmailPromptPosition[] emailPromptPositionArr$values = $values();
        $VALUES = emailPromptPositionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(emailPromptPositionArr$values);
    }

    private EmailPromptPosition(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<EmailPromptPosition> getEntries() {
        return $ENTRIES;
    }

    public static EmailPromptPosition valueOf(String str) {
        return (EmailPromptPosition) Enum.valueOf(EmailPromptPosition.class, str);
    }

    public static EmailPromptPosition[] values() {
        return (EmailPromptPosition[]) $VALUES.clone();
    }
}
