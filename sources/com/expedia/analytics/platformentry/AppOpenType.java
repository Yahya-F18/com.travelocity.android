package com.expedia.analytics.platformentry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppOpenType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/AppOpenType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MANUAL", "UNIVERSAL_DEEPLINK", "BRANCH_DEEPLINK", "BUTTON_DEEPLINK", "FACEBOOK_DEEPLINK", "PUSH_NOTIFICATION", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppOpenType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppOpenType[] $VALUES;

    @NotNull
    private final String value;
    public static final AppOpenType MANUAL = new AppOpenType("MANUAL", 0, "manual");
    public static final AppOpenType UNIVERSAL_DEEPLINK = new AppOpenType("UNIVERSAL_DEEPLINK", 1, "deeplink");
    public static final AppOpenType BRANCH_DEEPLINK = new AppOpenType("BRANCH_DEEPLINK", 2, "deeplink");
    public static final AppOpenType BUTTON_DEEPLINK = new AppOpenType("BUTTON_DEEPLINK", 3, "deeplink");
    public static final AppOpenType FACEBOOK_DEEPLINK = new AppOpenType("FACEBOOK_DEEPLINK", 4, "deeplink");
    public static final AppOpenType PUSH_NOTIFICATION = new AppOpenType("PUSH_NOTIFICATION", 5, "push_notification");

    private static final /* synthetic */ AppOpenType[] $values() {
        return new AppOpenType[]{MANUAL, UNIVERSAL_DEEPLINK, BRANCH_DEEPLINK, BUTTON_DEEPLINK, FACEBOOK_DEEPLINK, PUSH_NOTIFICATION};
    }

    static {
        AppOpenType[] appOpenTypeArr$values = $values();
        $VALUES = appOpenTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appOpenTypeArr$values);
    }

    private AppOpenType(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<AppOpenType> getEntries() {
        return $ENTRIES;
    }

    public static AppOpenType valueOf(String str) {
        return (AppOpenType) Enum.valueOf(AppOpenType.class, str);
    }

    public static AppOpenType[] values() {
        return (AppOpenType[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
