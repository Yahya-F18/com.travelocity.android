package com.expedia.p125lx.search;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXSearchData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/lx/search/LXSearchData;", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "regionId", "", "location", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getRegionId", "()Ljava/lang/String;", "getLocation", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class LXSearchData {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate endDate;

    @NotNull
    private final String location;

    @NotNull
    private final String regionId;

    @NotNull
    private final LocalDate startDate;

    public LXSearchData(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String regionId, @NotNull String location) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(location, "location");
        this.startDate = startDate;
        this.endDate = endDate;
        this.regionId = regionId;
        this.location = location;
    }

    public static /* synthetic */ LXSearchData copy$default(LXSearchData lXSearchData, LocalDate localDate, LocalDate localDate2, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = lXSearchData.startDate;
        }
        if ((i14 & 2) != 0) {
            localDate2 = lXSearchData.endDate;
        }
        if ((i14 & 4) != 0) {
            str = lXSearchData.regionId;
        }
        if ((i14 & 8) != 0) {
            str2 = lXSearchData.location;
        }
        return lXSearchData.copy(localDate, localDate2, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final LXSearchData copy(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull String regionId, @NotNull String location) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(location, "location");
        return new LXSearchData(startDate, endDate, regionId, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXSearchData)) {
            return false;
        }
        LXSearchData lXSearchData = (LXSearchData) other;
        return Intrinsics.m123810e(this.startDate, lXSearchData.startDate) && Intrinsics.m123810e(this.endDate, lXSearchData.endDate) && Intrinsics.m123810e(this.regionId, lXSearchData.regionId) && Intrinsics.m123810e(this.location, lXSearchData.location);
    }

    @NotNull
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXSearchData(startDate=" + this.startDate + ", endDate=" + this.endDate + ", regionId=" + this.regionId + ", location=" + this.location + ")";
    }
}
