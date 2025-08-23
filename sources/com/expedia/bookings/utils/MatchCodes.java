package com.expedia.bookings.utils;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeepLinkMarketingConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/MatchCodes;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "LPE", "APE", "AMC", "LMC", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MatchCodes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MatchCodes[] $VALUES;

    @NotNull
    private final String code;
    public static final MatchCodes LPE = new MatchCodes("LPE", 0, "lpe");
    public static final MatchCodes APE = new MatchCodes("APE", 1, "ape");
    public static final MatchCodes AMC = new MatchCodes("AMC", 2, "amc");
    public static final MatchCodes LMC = new MatchCodes("LMC", 3, "lmc");

    private static final /* synthetic */ MatchCodes[] $values() {
        return new MatchCodes[]{LPE, APE, AMC, LMC};
    }

    static {
        MatchCodes[] matchCodesArr$values = $values();
        $VALUES = matchCodesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(matchCodesArr$values);
    }

    private MatchCodes(String str, int i14, String str2) {
        this.code = str2;
    }

    @NotNull
    public static EnumEntries<MatchCodes> getEntries() {
        return $ENTRIES;
    }

    public static MatchCodes valueOf(String str) {
        return (MatchCodes) Enum.valueOf(MatchCodes.class, str);
    }

    public static MatchCodes[] values() {
        return (MatchCodes[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
