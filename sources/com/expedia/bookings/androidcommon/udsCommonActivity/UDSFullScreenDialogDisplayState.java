package com.expedia.bookings.androidcommon.udsCommonActivity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UDSFullScreenDialogActivity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "LIGHT_NO_TOOLBAR", "LIGHT_WITH_TOOLBAR", "DARK_WITH_TOOLBAR", "DARK_WITH_INLINED_TOOLBAR", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSFullScreenDialogDisplayState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UDSFullScreenDialogDisplayState[] $VALUES;
    public static final UDSFullScreenDialogDisplayState LIGHT_NO_TOOLBAR = new UDSFullScreenDialogDisplayState("LIGHT_NO_TOOLBAR", 0);
    public static final UDSFullScreenDialogDisplayState LIGHT_WITH_TOOLBAR = new UDSFullScreenDialogDisplayState("LIGHT_WITH_TOOLBAR", 1);
    public static final UDSFullScreenDialogDisplayState DARK_WITH_TOOLBAR = new UDSFullScreenDialogDisplayState("DARK_WITH_TOOLBAR", 2);
    public static final UDSFullScreenDialogDisplayState DARK_WITH_INLINED_TOOLBAR = new UDSFullScreenDialogDisplayState("DARK_WITH_INLINED_TOOLBAR", 3);

    private static final /* synthetic */ UDSFullScreenDialogDisplayState[] $values() {
        return new UDSFullScreenDialogDisplayState[]{LIGHT_NO_TOOLBAR, LIGHT_WITH_TOOLBAR, DARK_WITH_TOOLBAR, DARK_WITH_INLINED_TOOLBAR};
    }

    static {
        UDSFullScreenDialogDisplayState[] uDSFullScreenDialogDisplayStateArr$values = $values();
        $VALUES = uDSFullScreenDialogDisplayStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(uDSFullScreenDialogDisplayStateArr$values);
    }

    private UDSFullScreenDialogDisplayState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<UDSFullScreenDialogDisplayState> getEntries() {
        return $ENTRIES;
    }

    public static UDSFullScreenDialogDisplayState valueOf(String str) {
        return (UDSFullScreenDialogDisplayState) Enum.valueOf(UDSFullScreenDialogDisplayState.class, str);
    }

    public static UDSFullScreenDialogDisplayState[] values() {
        return (UDSFullScreenDialogDisplayState[]) $VALUES.clone();
    }
}
