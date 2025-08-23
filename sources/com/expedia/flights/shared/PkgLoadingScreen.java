package com.expedia.flights.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/shared/PkgLoadingScreen;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SEARCH", "HSR", "FSR", "UDP", "CSR", "UNKNOWN", "step", "", "getStep", "()I", "hasNotSeen", "", "other", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PkgLoadingScreen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PkgLoadingScreen[] $VALUES;

    @NotNull
    private final String value;
    public static final PkgLoadingScreen SEARCH = new PkgLoadingScreen("SEARCH", 0, "search_wizard");
    public static final PkgLoadingScreen HSR = new PkgLoadingScreen("HSR", 1, "lodging_search_results");
    public static final PkgLoadingScreen FSR = new PkgLoadingScreen("FSR", 2, "flight_search_results");
    public static final PkgLoadingScreen UDP = new PkgLoadingScreen("UDP", 3, "package_details");
    public static final PkgLoadingScreen CSR = new PkgLoadingScreen("CSR", 4, "car_search_results");
    public static final PkgLoadingScreen UNKNOWN = new PkgLoadingScreen("UNKNOWN", 5, "unknown");

    /* compiled from: Screen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PkgLoadingScreen.values().length];
            try {
                iArr[PkgLoadingScreen.SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PkgLoadingScreen.HSR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PkgLoadingScreen.FSR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PkgLoadingScreen.UDP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PkgLoadingScreen.CSR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ PkgLoadingScreen[] $values() {
        return new PkgLoadingScreen[]{SEARCH, HSR, FSR, UDP, CSR, UNKNOWN};
    }

    static {
        PkgLoadingScreen[] pkgLoadingScreenArr$values = $values();
        $VALUES = pkgLoadingScreenArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pkgLoadingScreenArr$values);
    }

    private PkgLoadingScreen(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<PkgLoadingScreen> getEntries() {
        return $ENTRIES;
    }

    public static PkgLoadingScreen valueOf(String str) {
        return (PkgLoadingScreen) Enum.valueOf(PkgLoadingScreen.class, str);
    }

    public static PkgLoadingScreen[] values() {
        return (PkgLoadingScreen[]) $VALUES.clone();
    }

    public final int getStep() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return 1;
        }
        if (i14 == 3) {
            return 2;
        }
        if (i14 != 4) {
            return i14 != 5 ? -1 : 4;
        }
        return 3;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final boolean hasNotSeen(PkgLoadingScreen other) {
        return other == null || getStep() < other.getStep();
    }
}
