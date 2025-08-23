package com.expedia.packages.data;

import com.expedia.bookings.data.UDSTypographyAttrs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUdpHotelDetails.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataItem;", "", "detailUiTextList", "", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "type", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataType;", "<init>", "(Ljava/util/List;Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataType;)V", "getDetailUiTextList", "()Ljava/util/List;", "getType", "()Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesUdpHotelDetailsDataItem {
    public static final int $stable = 8;

    @NotNull
    private final List<UDSTypographyAttrs> detailUiTextList;

    @NotNull
    private final PackagesUdpHotelDetailsDataType type;

    public PackagesUdpHotelDetailsDataItem(@NotNull List<UDSTypographyAttrs> detailUiTextList, @NotNull PackagesUdpHotelDetailsDataType type) {
        Intrinsics.checkNotNullParameter(detailUiTextList, "detailUiTextList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.detailUiTextList = detailUiTextList;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackagesUdpHotelDetailsDataItem copy$default(PackagesUdpHotelDetailsDataItem packagesUdpHotelDetailsDataItem, List list, PackagesUdpHotelDetailsDataType packagesUdpHotelDetailsDataType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = packagesUdpHotelDetailsDataItem.detailUiTextList;
        }
        if ((i14 & 2) != 0) {
            packagesUdpHotelDetailsDataType = packagesUdpHotelDetailsDataItem.type;
        }
        return packagesUdpHotelDetailsDataItem.copy(list, packagesUdpHotelDetailsDataType);
    }

    @NotNull
    public final List<UDSTypographyAttrs> component1() {
        return this.detailUiTextList;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final PackagesUdpHotelDetailsDataType getType() {
        return this.type;
    }

    @NotNull
    public final PackagesUdpHotelDetailsDataItem copy(@NotNull List<UDSTypographyAttrs> detailUiTextList, @NotNull PackagesUdpHotelDetailsDataType type) {
        Intrinsics.checkNotNullParameter(detailUiTextList, "detailUiTextList");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PackagesUdpHotelDetailsDataItem(detailUiTextList, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesUdpHotelDetailsDataItem)) {
            return false;
        }
        PackagesUdpHotelDetailsDataItem packagesUdpHotelDetailsDataItem = (PackagesUdpHotelDetailsDataItem) other;
        return Intrinsics.m123810e(this.detailUiTextList, packagesUdpHotelDetailsDataItem.detailUiTextList) && this.type == packagesUdpHotelDetailsDataItem.type;
    }

    @NotNull
    public final List<UDSTypographyAttrs> getDetailUiTextList() {
        return this.detailUiTextList;
    }

    @NotNull
    public final PackagesUdpHotelDetailsDataType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.detailUiTextList.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesUdpHotelDetailsDataItem(detailUiTextList=" + this.detailUiTextList + ", type=" + this.type + ")";
    }
}
