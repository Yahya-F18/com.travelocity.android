package com.expedia.analytics.platformentry;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PlatformEntryDeeplinkType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNIVERSAL", "BRANCH", "BUTTON", "PUSH_NOTIFICATION", "SHORTCUT", "INTERNAL_NAVIGATION", "FACEBOOK", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformEntryDeeplinkType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlatformEntryDeeplinkType[] $VALUES;

    @NotNull
    private final String value;
    public static final PlatformEntryDeeplinkType UNIVERSAL = new PlatformEntryDeeplinkType("UNIVERSAL", 0, "universal");
    public static final PlatformEntryDeeplinkType BRANCH = new PlatformEntryDeeplinkType("BRANCH", 1, "branch");
    public static final PlatformEntryDeeplinkType BUTTON = new PlatformEntryDeeplinkType("BUTTON", 2, "button");
    public static final PlatformEntryDeeplinkType PUSH_NOTIFICATION = new PlatformEntryDeeplinkType("PUSH_NOTIFICATION", 3, "push_notification");
    public static final PlatformEntryDeeplinkType SHORTCUT = new PlatformEntryDeeplinkType("SHORTCUT", 4, "shortcut");
    public static final PlatformEntryDeeplinkType INTERNAL_NAVIGATION = new PlatformEntryDeeplinkType("INTERNAL_NAVIGATION", 5, "internal_navigation");
    public static final PlatformEntryDeeplinkType FACEBOOK = new PlatformEntryDeeplinkType("FACEBOOK", 6, "facebook");

    private static final /* synthetic */ PlatformEntryDeeplinkType[] $values() {
        return new PlatformEntryDeeplinkType[]{UNIVERSAL, BRANCH, BUTTON, PUSH_NOTIFICATION, SHORTCUT, INTERNAL_NAVIGATION, FACEBOOK};
    }

    static {
        PlatformEntryDeeplinkType[] platformEntryDeeplinkTypeArr$values = $values();
        $VALUES = platformEntryDeeplinkTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(platformEntryDeeplinkTypeArr$values);
    }

    private PlatformEntryDeeplinkType(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<PlatformEntryDeeplinkType> getEntries() {
        return $ENTRIES;
    }

    public static PlatformEntryDeeplinkType valueOf(String str) {
        return (PlatformEntryDeeplinkType) Enum.valueOf(PlatformEntryDeeplinkType.class, str);
    }

    public static PlatformEntryDeeplinkType[] values() {
        return (PlatformEntryDeeplinkType[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
