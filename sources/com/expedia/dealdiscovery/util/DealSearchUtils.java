package com.expedia.dealdiscovery.util;

import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealSearchParams.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealSearchUtils;", "", "<init>", "()V", "CHILDREN", "Ljava/util/regex/Pattern;", "getCHILDREN", "()Ljava/util/regex/Pattern;", "NUM_ADULTS", "getNUM_ADULTS", "INFANT_IN_LAP", "getINFANT_IN_LAP", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealSearchUtils {
    public static final int $stable;

    @NotNull
    private static final Pattern CHILDREN;

    @NotNull
    private static final Pattern INFANT_IN_LAP;

    @NotNull
    public static final DealSearchUtils INSTANCE = new DealSearchUtils();

    @NotNull
    private static final Pattern NUM_ADULTS;

    static {
        Pattern patternCompile = Pattern.compile("children:[0-9]+\\[([0-9]+(;[0-9]+)*)]");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        CHILDREN = patternCompile;
        Pattern patternCompile2 = Pattern.compile("adults:([0-9]+)");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        NUM_ADULTS = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("infantinlap:([Y|N])");
        Intrinsics.checkNotNullExpressionValue(patternCompile3, "compile(...)");
        INFANT_IN_LAP = patternCompile3;
        $stable = 8;
    }

    private DealSearchUtils() {
    }

    @NotNull
    public final Pattern getCHILDREN() {
        return CHILDREN;
    }

    @NotNull
    public final Pattern getINFANT_IN_LAP() {
        return INFANT_IN_LAP;
    }

    @NotNull
    public final Pattern getNUM_ADULTS() {
        return NUM_ADULTS;
    }
}
