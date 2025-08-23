package com.expedia.hotels.searchresults.packages;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelResultsConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;", "", "", "fromPackages", "fromPreBundlePackages", "shouldShowNewPackagesLoadingScreen", "Lmd0/ak2;", "currentPackageType", "<init>", "(ZZZLmd0/ak2;)V", "component1", "()Z", "component2", "component3", "component4", "()Lmd0/ak2;", "copy", "(ZZZLmd0/ak2;)Lcom/expedia/hotels/searchresults/packages/PackagesHotelResultsConfig;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getFromPackages", "getFromPreBundlePackages", "getShouldShowNewPackagesLoadingScreen", "Lmd0/ak2;", "getCurrentPackageType", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PackagesHotelResultsConfig {
    public static final int $stable = 0;

    @NotNull
    private final ak2 currentPackageType;
    private final boolean fromPackages;
    private final boolean fromPreBundlePackages;
    private final boolean shouldShowNewPackagesLoadingScreen;

    public PackagesHotelResultsConfig() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ PackagesHotelResultsConfig copy$default(PackagesHotelResultsConfig packagesHotelResultsConfig, boolean z14, boolean z15, boolean z16, ak2 ak2Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = packagesHotelResultsConfig.fromPackages;
        }
        if ((i14 & 2) != 0) {
            z15 = packagesHotelResultsConfig.fromPreBundlePackages;
        }
        if ((i14 & 4) != 0) {
            z16 = packagesHotelResultsConfig.shouldShowNewPackagesLoadingScreen;
        }
        if ((i14 & 8) != 0) {
            ak2Var = packagesHotelResultsConfig.currentPackageType;
        }
        return packagesHotelResultsConfig.copy(z14, z15, z16, ak2Var);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFromPreBundlePackages() {
        return this.fromPreBundlePackages;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldShowNewPackagesLoadingScreen() {
        return this.shouldShowNewPackagesLoadingScreen;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final ak2 getCurrentPackageType() {
        return this.currentPackageType;
    }

    @NotNull
    public final PackagesHotelResultsConfig copy(boolean fromPackages, boolean fromPreBundlePackages, boolean shouldShowNewPackagesLoadingScreen, @NotNull ak2 currentPackageType) {
        Intrinsics.checkNotNullParameter(currentPackageType, "currentPackageType");
        return new PackagesHotelResultsConfig(fromPackages, fromPreBundlePackages, shouldShowNewPackagesLoadingScreen, currentPackageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesHotelResultsConfig)) {
            return false;
        }
        PackagesHotelResultsConfig packagesHotelResultsConfig = (PackagesHotelResultsConfig) other;
        return this.fromPackages == packagesHotelResultsConfig.fromPackages && this.fromPreBundlePackages == packagesHotelResultsConfig.fromPreBundlePackages && this.shouldShowNewPackagesLoadingScreen == packagesHotelResultsConfig.shouldShowNewPackagesLoadingScreen && this.currentPackageType == packagesHotelResultsConfig.currentPackageType;
    }

    @NotNull
    public final ak2 getCurrentPackageType() {
        return this.currentPackageType;
    }

    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    public final boolean getFromPreBundlePackages() {
        return this.fromPreBundlePackages;
    }

    public final boolean getShouldShowNewPackagesLoadingScreen() {
        return this.shouldShowNewPackagesLoadingScreen;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.fromPackages) * 31) + Boolean.hashCode(this.fromPreBundlePackages)) * 31) + Boolean.hashCode(this.shouldShowNewPackagesLoadingScreen)) * 31) + this.currentPackageType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesHotelResultsConfig(fromPackages=" + this.fromPackages + ", fromPreBundlePackages=" + this.fromPreBundlePackages + ", shouldShowNewPackagesLoadingScreen=" + this.shouldShowNewPackagesLoadingScreen + ", currentPackageType=" + this.currentPackageType + ")";
    }

    public PackagesHotelResultsConfig(boolean z14, boolean z15, boolean z16, @NotNull ak2 currentPackageType) {
        Intrinsics.checkNotNullParameter(currentPackageType, "currentPackageType");
        this.fromPackages = z14;
        this.fromPreBundlePackages = z15;
        this.shouldShowNewPackagesLoadingScreen = z16;
        this.currentPackageType = currentPackageType;
    }

    public /* synthetic */ PackagesHotelResultsConfig(boolean z14, boolean z15, boolean z16, ak2 ak2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? ak2.f187879h : ak2Var);
    }
}
