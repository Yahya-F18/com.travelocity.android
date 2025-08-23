package com.expedia.cars.search.sponsoredcontent;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cm3;
import org.jetbrains.annotations.NotNull;
import z20.SponsoredContentPlacement;

/* compiled from: SponsoredContentLazyFetchData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/search/sponsoredcontent/SponsoredContentLazyFetchData;", "", "", "sponsoredContentIndex", "sponsoredContentPrefetchIndex", "Lmd0/cm3;", "sponsoredContentType", "Lz20/w2;", "sponsoredContentPlacement", "<init>", "(IILmd0/cm3;Lz20/w2;)V", "component1", "()I", "component2", "component3", "()Lmd0/cm3;", "component4", "()Lz20/w2;", "copy", "(IILmd0/cm3;Lz20/w2;)Lcom/expedia/cars/search/sponsoredcontent/SponsoredContentLazyFetchData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSponsoredContentIndex", "getSponsoredContentPrefetchIndex", "Lmd0/cm3;", "getSponsoredContentType", "Lz20/w2;", "getSponsoredContentPlacement", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SponsoredContentLazyFetchData {
    public static final int $stable = 8;
    private final int sponsoredContentIndex;
    private final SponsoredContentPlacement sponsoredContentPlacement;
    private final int sponsoredContentPrefetchIndex;

    @NotNull
    private final cm3 sponsoredContentType;

    public SponsoredContentLazyFetchData(int i14, int i15, @NotNull cm3 sponsoredContentType, SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        this.sponsoredContentIndex = i14;
        this.sponsoredContentPrefetchIndex = i15;
        this.sponsoredContentType = sponsoredContentType;
        this.sponsoredContentPlacement = sponsoredContentPlacement;
    }

    public static /* synthetic */ SponsoredContentLazyFetchData copy$default(SponsoredContentLazyFetchData sponsoredContentLazyFetchData, int i14, int i15, cm3 cm3Var, SponsoredContentPlacement sponsoredContentPlacement, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = sponsoredContentLazyFetchData.sponsoredContentIndex;
        }
        if ((i16 & 2) != 0) {
            i15 = sponsoredContentLazyFetchData.sponsoredContentPrefetchIndex;
        }
        if ((i16 & 4) != 0) {
            cm3Var = sponsoredContentLazyFetchData.sponsoredContentType;
        }
        if ((i16 & 8) != 0) {
            sponsoredContentPlacement = sponsoredContentLazyFetchData.sponsoredContentPlacement;
        }
        return sponsoredContentLazyFetchData.copy(i14, i15, cm3Var, sponsoredContentPlacement);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSponsoredContentIndex() {
        return this.sponsoredContentIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSponsoredContentPrefetchIndex() {
        return this.sponsoredContentPrefetchIndex;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final cm3 getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    /* renamed from: component4, reason: from getter */
    public final SponsoredContentPlacement getSponsoredContentPlacement() {
        return this.sponsoredContentPlacement;
    }

    @NotNull
    public final SponsoredContentLazyFetchData copy(int sponsoredContentIndex, int sponsoredContentPrefetchIndex, @NotNull cm3 sponsoredContentType, SponsoredContentPlacement sponsoredContentPlacement) {
        Intrinsics.checkNotNullParameter(sponsoredContentType, "sponsoredContentType");
        return new SponsoredContentLazyFetchData(sponsoredContentIndex, sponsoredContentPrefetchIndex, sponsoredContentType, sponsoredContentPlacement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SponsoredContentLazyFetchData)) {
            return false;
        }
        SponsoredContentLazyFetchData sponsoredContentLazyFetchData = (SponsoredContentLazyFetchData) other;
        return this.sponsoredContentIndex == sponsoredContentLazyFetchData.sponsoredContentIndex && this.sponsoredContentPrefetchIndex == sponsoredContentLazyFetchData.sponsoredContentPrefetchIndex && this.sponsoredContentType == sponsoredContentLazyFetchData.sponsoredContentType && Intrinsics.m123810e(this.sponsoredContentPlacement, sponsoredContentLazyFetchData.sponsoredContentPlacement);
    }

    public final int getSponsoredContentIndex() {
        return this.sponsoredContentIndex;
    }

    public final SponsoredContentPlacement getSponsoredContentPlacement() {
        return this.sponsoredContentPlacement;
    }

    public final int getSponsoredContentPrefetchIndex() {
        return this.sponsoredContentPrefetchIndex;
    }

    @NotNull
    public final cm3 getSponsoredContentType() {
        return this.sponsoredContentType;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.sponsoredContentIndex) * 31) + Integer.hashCode(this.sponsoredContentPrefetchIndex)) * 31) + this.sponsoredContentType.hashCode()) * 31;
        SponsoredContentPlacement sponsoredContentPlacement = this.sponsoredContentPlacement;
        return iHashCode + (sponsoredContentPlacement == null ? 0 : sponsoredContentPlacement.hashCode());
    }

    @NotNull
    public String toString() {
        return "SponsoredContentLazyFetchData(sponsoredContentIndex=" + this.sponsoredContentIndex + ", sponsoredContentPrefetchIndex=" + this.sponsoredContentPrefetchIndex + ", sponsoredContentType=" + this.sponsoredContentType + ", sponsoredContentPlacement=" + this.sponsoredContentPlacement + ")";
    }
}
