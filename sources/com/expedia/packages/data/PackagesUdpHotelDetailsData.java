package com.expedia.packages.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUdpHotelDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/data/PackagesUdpHotelDetailsData;", "", "dataItemList", "", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsDataItem;", "changeAction", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsChangeAction;", "imageURL", "", "<init>", "(Ljava/util/List;Lcom/expedia/packages/data/PackagesUdpHotelDetailsChangeAction;Ljava/lang/String;)V", "getDataItemList", "()Ljava/util/List;", "getChangeAction", "()Lcom/expedia/packages/data/PackagesUdpHotelDetailsChangeAction;", "getImageURL", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesUdpHotelDetailsData {
    public static final int $stable = 8;
    private final PackagesUdpHotelDetailsChangeAction changeAction;

    @NotNull
    private final List<PackagesUdpHotelDetailsDataItem> dataItemList;
    private final String imageURL;

    public PackagesUdpHotelDetailsData(@NotNull List<PackagesUdpHotelDetailsDataItem> dataItemList, PackagesUdpHotelDetailsChangeAction packagesUdpHotelDetailsChangeAction, String str) {
        Intrinsics.checkNotNullParameter(dataItemList, "dataItemList");
        this.dataItemList = dataItemList;
        this.changeAction = packagesUdpHotelDetailsChangeAction;
        this.imageURL = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackagesUdpHotelDetailsData copy$default(PackagesUdpHotelDetailsData packagesUdpHotelDetailsData, List list, PackagesUdpHotelDetailsChangeAction packagesUdpHotelDetailsChangeAction, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = packagesUdpHotelDetailsData.dataItemList;
        }
        if ((i14 & 2) != 0) {
            packagesUdpHotelDetailsChangeAction = packagesUdpHotelDetailsData.changeAction;
        }
        if ((i14 & 4) != 0) {
            str = packagesUdpHotelDetailsData.imageURL;
        }
        return packagesUdpHotelDetailsData.copy(list, packagesUdpHotelDetailsChangeAction, str);
    }

    @NotNull
    public final List<PackagesUdpHotelDetailsDataItem> component1() {
        return this.dataItemList;
    }

    /* renamed from: component2, reason: from getter */
    public final PackagesUdpHotelDetailsChangeAction getChangeAction() {
        return this.changeAction;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    public final PackagesUdpHotelDetailsData copy(@NotNull List<PackagesUdpHotelDetailsDataItem> dataItemList, PackagesUdpHotelDetailsChangeAction changeAction, String imageURL) {
        Intrinsics.checkNotNullParameter(dataItemList, "dataItemList");
        return new PackagesUdpHotelDetailsData(dataItemList, changeAction, imageURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesUdpHotelDetailsData)) {
            return false;
        }
        PackagesUdpHotelDetailsData packagesUdpHotelDetailsData = (PackagesUdpHotelDetailsData) other;
        return Intrinsics.m123810e(this.dataItemList, packagesUdpHotelDetailsData.dataItemList) && Intrinsics.m123810e(this.changeAction, packagesUdpHotelDetailsData.changeAction) && Intrinsics.m123810e(this.imageURL, packagesUdpHotelDetailsData.imageURL);
    }

    public final PackagesUdpHotelDetailsChangeAction getChangeAction() {
        return this.changeAction;
    }

    @NotNull
    public final List<PackagesUdpHotelDetailsDataItem> getDataItemList() {
        return this.dataItemList;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public int hashCode() {
        int iHashCode = this.dataItemList.hashCode() * 31;
        PackagesUdpHotelDetailsChangeAction packagesUdpHotelDetailsChangeAction = this.changeAction;
        int iHashCode2 = (iHashCode + (packagesUdpHotelDetailsChangeAction == null ? 0 : packagesUdpHotelDetailsChangeAction.hashCode())) * 31;
        String str = this.imageURL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesUdpHotelDetailsData(dataItemList=" + this.dataItemList + ", changeAction=" + this.changeAction + ", imageURL=" + this.imageURL + ")";
    }
}
