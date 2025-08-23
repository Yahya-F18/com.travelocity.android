package com.expedia.packages.cars.results.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesCarToolbarData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/cars/results/viewmodel/PackagesCarToolbarData;", "", "titleText", "", "subtitleText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitleText", "()Ljava/lang/String;", "getSubtitleText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesCarToolbarData {
    public static final int $stable = 0;
    private final String subtitleText;

    @NotNull
    private final String titleText;

    public PackagesCarToolbarData(@NotNull String titleText, String str) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.titleText = titleText;
        this.subtitleText = str;
    }

    public static /* synthetic */ PackagesCarToolbarData copy$default(PackagesCarToolbarData packagesCarToolbarData, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesCarToolbarData.titleText;
        }
        if ((i14 & 2) != 0) {
            str2 = packagesCarToolbarData.subtitleText;
        }
        return packagesCarToolbarData.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    public final PackagesCarToolbarData copy(@NotNull String titleText, String subtitleText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        return new PackagesCarToolbarData(titleText, subtitleText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesCarToolbarData)) {
            return false;
        }
        PackagesCarToolbarData packagesCarToolbarData = (PackagesCarToolbarData) other;
        return Intrinsics.m123810e(this.titleText, packagesCarToolbarData.titleText) && Intrinsics.m123810e(this.subtitleText, packagesCarToolbarData.subtitleText);
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    public final String getTitleText() {
        return this.titleText;
    }

    public int hashCode() {
        int iHashCode = this.titleText.hashCode() * 31;
        String str = this.subtitleText;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PackagesCarToolbarData(titleText=" + this.titleText + ", subtitleText=" + this.subtitleText + ")";
    }

    public /* synthetic */ PackagesCarToolbarData(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2);
    }
}
