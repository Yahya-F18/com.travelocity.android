package com.expedia.dealdiscovery.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DealsTrackingChangeNotifier.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsChangeNotifierTriggers;", "", "<init>", "(Ljava/lang/String;I)V", "ACTION_ON_PERMISSION_GRANTED", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealsChangeNotifierTriggers {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DealsChangeNotifierTriggers[] $VALUES;
    public static final DealsChangeNotifierTriggers ACTION_ON_PERMISSION_GRANTED = new DealsChangeNotifierTriggers("ACTION_ON_PERMISSION_GRANTED", 0);

    private static final /* synthetic */ DealsChangeNotifierTriggers[] $values() {
        return new DealsChangeNotifierTriggers[]{ACTION_ON_PERMISSION_GRANTED};
    }

    static {
        DealsChangeNotifierTriggers[] dealsChangeNotifierTriggersArr$values = $values();
        $VALUES = dealsChangeNotifierTriggersArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(dealsChangeNotifierTriggersArr$values);
    }

    private DealsChangeNotifierTriggers(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DealsChangeNotifierTriggers> getEntries() {
        return $ENTRIES;
    }

    public static DealsChangeNotifierTriggers valueOf(String str) {
        return (DealsChangeNotifierTriggers) Enum.valueOf(DealsChangeNotifierTriggers.class, str);
    }

    public static DealsChangeNotifierTriggers[] values() {
        return (DealsChangeNotifierTriggers[]) $VALUES.clone();
    }
}
