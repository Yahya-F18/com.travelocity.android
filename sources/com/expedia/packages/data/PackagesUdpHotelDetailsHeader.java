package com.expedia.packages.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUdpHotelDetails.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/data/PackagesUdpHotelDetailsHeader;", "", "heading", "", "subHeading", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getSubHeading", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesUdpHotelDetailsHeader {
    public static final int $stable = 0;

    @NotNull
    private final String heading;
    private final String subHeading;

    public PackagesUdpHotelDetailsHeader(@NotNull String heading, String str) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.heading = heading;
        this.subHeading = str;
    }

    public static /* synthetic */ PackagesUdpHotelDetailsHeader copy$default(PackagesUdpHotelDetailsHeader packagesUdpHotelDetailsHeader, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packagesUdpHotelDetailsHeader.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = packagesUdpHotelDetailsHeader.subHeading;
        }
        return packagesUdpHotelDetailsHeader.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    @NotNull
    public final PackagesUdpHotelDetailsHeader copy(@NotNull String heading, String subHeading) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        return new PackagesUdpHotelDetailsHeader(heading, subHeading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesUdpHotelDetailsHeader)) {
            return false;
        }
        PackagesUdpHotelDetailsHeader packagesUdpHotelDetailsHeader = (PackagesUdpHotelDetailsHeader) other;
        return Intrinsics.m123810e(this.heading, packagesUdpHotelDetailsHeader.heading) && Intrinsics.m123810e(this.subHeading, packagesUdpHotelDetailsHeader.subHeading);
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public final String getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        int iHashCode = this.heading.hashCode() * 31;
        String str = this.subHeading;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PackagesUdpHotelDetailsHeader(heading=" + this.heading + ", subHeading=" + this.subHeading + ")";
    }
}
