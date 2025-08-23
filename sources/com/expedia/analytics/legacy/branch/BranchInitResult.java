package com.expedia.analytics.legacy.branch;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BranchInitResult.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/legacy/branch/BranchInitResult;", "", "<init>", "(Ljava/lang/String;I)V", "DIRECT_DEEPLINK", "DEFERRED_DEEPLINK", "OTHER", "ERROR", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class BranchInitResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BranchInitResult[] $VALUES;
    public static final BranchInitResult DIRECT_DEEPLINK = new BranchInitResult("DIRECT_DEEPLINK", 0);
    public static final BranchInitResult DEFERRED_DEEPLINK = new BranchInitResult("DEFERRED_DEEPLINK", 1);
    public static final BranchInitResult OTHER = new BranchInitResult("OTHER", 2);
    public static final BranchInitResult ERROR = new BranchInitResult("ERROR", 3);

    private static final /* synthetic */ BranchInitResult[] $values() {
        return new BranchInitResult[]{DIRECT_DEEPLINK, DEFERRED_DEEPLINK, OTHER, ERROR};
    }

    static {
        BranchInitResult[] branchInitResultArr$values = $values();
        $VALUES = branchInitResultArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(branchInitResultArr$values);
    }

    private BranchInitResult(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BranchInitResult> getEntries() {
        return $ENTRIES;
    }

    public static BranchInitResult valueOf(String str) {
        return (BranchInitResult) Enum.valueOf(BranchInitResult.class, str);
    }

    public static BranchInitResult[] values() {
        return (BranchInitResult[]) $VALUES.clone();
    }
}
