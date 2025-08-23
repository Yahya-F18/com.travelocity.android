package com.expedia.packages.data;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesConstants.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/data/PackageHeaderAnalytics;", "", "<init>", "()V", "packageHeaderMapping", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getPackageHeaderMapping", "()Ljava/util/HashMap;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageHeaderAnalytics {

    @NotNull
    public static final PackageHeaderAnalytics INSTANCE = new PackageHeaderAnalytics();

    @NotNull
    private static final HashMap<String, String> packageHeaderMapping = C41077t.m123592l(TuplesKt.m122991a("androidPackagesShoppingPathPrimers", PackagesConstants.PACKAGES_FH_UDP));
    public static final int $stable = 8;

    private PackageHeaderAnalytics() {
    }

    @NotNull
    public final HashMap<String, String> getPackageHeaderMapping() {
        return packageHeaderMapping;
    }
}
