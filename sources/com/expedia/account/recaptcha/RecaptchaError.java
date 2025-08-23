package com.expedia.account.recaptcha;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RecaptchaError.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/account/recaptcha/RecaptchaError;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR", "NETWORK_ERROR", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RecaptchaError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecaptchaError[] $VALUES;
    public static final RecaptchaError ERROR = new RecaptchaError("ERROR", 0);
    public static final RecaptchaError NETWORK_ERROR = new RecaptchaError("NETWORK_ERROR", 1);

    private static final /* synthetic */ RecaptchaError[] $values() {
        return new RecaptchaError[]{ERROR, NETWORK_ERROR};
    }

    static {
        RecaptchaError[] recaptchaErrorArr$values = $values();
        $VALUES = recaptchaErrorArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(recaptchaErrorArr$values);
    }

    private RecaptchaError(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<RecaptchaError> getEntries() {
        return $ENTRIES;
    }

    public static RecaptchaError valueOf(String str) {
        return (RecaptchaError) Enum.valueOf(RecaptchaError.class, str);
    }

    public static RecaptchaError[] values() {
        return (RecaptchaError[]) $VALUES.clone();
    }
}
