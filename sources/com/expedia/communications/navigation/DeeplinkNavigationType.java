package com.expedia.communications.navigation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/communications/navigation/DeeplinkNavigationType;", "", "<init>", "(Ljava/lang/String;I)V", "VRBO", "APP_SHELL_NORMAL", "APP_SHELL_DOUBLE_COLUMN", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
final class DeeplinkNavigationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeeplinkNavigationType[] $VALUES;
    public static final DeeplinkNavigationType VRBO = new DeeplinkNavigationType("VRBO", 0);
    public static final DeeplinkNavigationType APP_SHELL_NORMAL = new DeeplinkNavigationType("APP_SHELL_NORMAL", 1);
    public static final DeeplinkNavigationType APP_SHELL_DOUBLE_COLUMN = new DeeplinkNavigationType("APP_SHELL_DOUBLE_COLUMN", 2);

    private static final /* synthetic */ DeeplinkNavigationType[] $values() {
        return new DeeplinkNavigationType[]{VRBO, APP_SHELL_NORMAL, APP_SHELL_DOUBLE_COLUMN};
    }

    static {
        DeeplinkNavigationType[] deeplinkNavigationTypeArr$values = $values();
        $VALUES = deeplinkNavigationTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(deeplinkNavigationTypeArr$values);
    }

    private DeeplinkNavigationType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DeeplinkNavigationType> getEntries() {
        return $ENTRIES;
    }

    public static DeeplinkNavigationType valueOf(String str) {
        return (DeeplinkNavigationType) Enum.valueOf(DeeplinkNavigationType.class, str);
    }

    public static DeeplinkNavigationType[] values() {
        return (DeeplinkNavigationType[]) $VALUES.clone();
    }
}
