package com.expedia.bookings.androidcommon.utils;

import com.appsflyer.AdRevenueScheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdNamePlacement.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AdNamePlacement;", "", "adName", "", AdRevenueScheme.PLACEMENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAdName", "()Ljava/lang/String;", "getPlacement", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AdNamePlacement {
    public static final int $stable = 0;

    @NotNull
    private final String adName;

    @NotNull
    private final String placement;

    public AdNamePlacement(@NotNull String adName, @NotNull String placement) {
        Intrinsics.checkNotNullParameter(adName, "adName");
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.adName = adName;
        this.placement = placement;
    }

    public static /* synthetic */ AdNamePlacement copy$default(AdNamePlacement adNamePlacement, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = adNamePlacement.adName;
        }
        if ((i14 & 2) != 0) {
            str2 = adNamePlacement.placement;
        }
        return adNamePlacement.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAdName() {
        return this.adName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    @NotNull
    public final AdNamePlacement copy(@NotNull String adName, @NotNull String placement) {
        Intrinsics.checkNotNullParameter(adName, "adName");
        Intrinsics.checkNotNullParameter(placement, "placement");
        return new AdNamePlacement(adName, placement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdNamePlacement)) {
            return false;
        }
        AdNamePlacement adNamePlacement = (AdNamePlacement) other;
        return Intrinsics.m123810e(this.adName, adNamePlacement.adName) && Intrinsics.m123810e(this.placement, adNamePlacement.placement);
    }

    @NotNull
    public final String getAdName() {
        return this.adName;
    }

    @NotNull
    public final String getPlacement() {
        return this.placement;
    }

    public int hashCode() {
        return (this.adName.hashCode() * 31) + this.placement.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdNamePlacement(adName=" + this.adName + ", placement=" + this.placement + ")";
    }
}
