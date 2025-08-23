package com.expedia.packages.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesSharedSessionInfoHandler.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/shared/PkgScreen;", "", "<init>", "(Ljava/lang/String;I)V", "HSR", "HIS", "FSR1", "FSR2", "UDP", "PSR", "CSR", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PkgScreen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PkgScreen[] $VALUES;
    public static final PkgScreen HSR = new PkgScreen("HSR", 0);
    public static final PkgScreen HIS = new PkgScreen("HIS", 1);
    public static final PkgScreen FSR1 = new PkgScreen("FSR1", 2);
    public static final PkgScreen FSR2 = new PkgScreen("FSR2", 3);
    public static final PkgScreen UDP = new PkgScreen("UDP", 4);
    public static final PkgScreen PSR = new PkgScreen("PSR", 5);
    public static final PkgScreen CSR = new PkgScreen("CSR", 6);

    private static final /* synthetic */ PkgScreen[] $values() {
        return new PkgScreen[]{HSR, HIS, FSR1, FSR2, UDP, PSR, CSR};
    }

    static {
        PkgScreen[] pkgScreenArr$values = $values();
        $VALUES = pkgScreenArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pkgScreenArr$values);
    }

    private PkgScreen(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PkgScreen> getEntries() {
        return $ENTRIES;
    }

    public static PkgScreen valueOf(String str) {
        return (PkgScreen) Enum.valueOf(PkgScreen.class, str);
    }

    public static PkgScreen[] values() {
        return (PkgScreen[]) $VALUES.clone();
    }
}
