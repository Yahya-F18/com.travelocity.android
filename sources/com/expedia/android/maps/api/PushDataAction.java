package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PushDataAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/api/PushDataAction;", "", "<init>", "(Ljava/lang/String;I)V", "MERGE", "REPLACE", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushDataAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PushDataAction[] $VALUES;
    public static final PushDataAction MERGE = new PushDataAction("MERGE", 0);
    public static final PushDataAction REPLACE = new PushDataAction("REPLACE", 1);

    private static final /* synthetic */ PushDataAction[] $values() {
        return new PushDataAction[]{MERGE, REPLACE};
    }

    static {
        PushDataAction[] pushDataActionArr$values = $values();
        $VALUES = pushDataActionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pushDataActionArr$values);
    }

    private PushDataAction(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PushDataAction> getEntries() {
        return $ENTRIES;
    }

    public static PushDataAction valueOf(String str) {
        return (PushDataAction) Enum.valueOf(PushDataAction.class, str);
    }

    public static PushDataAction[] values() {
        return (PushDataAction[]) $VALUES.clone();
    }
}
