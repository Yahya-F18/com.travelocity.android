package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CameraMoveReason.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/api/CameraMoveReason;", "", "<init>", "(Ljava/lang/String;I)V", "USER", "SDK", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CameraMoveReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CameraMoveReason[] $VALUES;
    public static final CameraMoveReason USER = new CameraMoveReason("USER", 0);
    public static final CameraMoveReason SDK = new CameraMoveReason("SDK", 1);

    private static final /* synthetic */ CameraMoveReason[] $values() {
        return new CameraMoveReason[]{USER, SDK};
    }

    static {
        CameraMoveReason[] cameraMoveReasonArr$values = $values();
        $VALUES = cameraMoveReasonArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(cameraMoveReasonArr$values);
    }

    private CameraMoveReason(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CameraMoveReason> getEntries() {
        return $ENTRIES;
    }

    public static CameraMoveReason valueOf(String str) {
        return (CameraMoveReason) Enum.valueOf(CameraMoveReason.class, str);
    }

    public static CameraMoveReason[] values() {
        return (CameraMoveReason[]) $VALUES.clone();
    }
}
