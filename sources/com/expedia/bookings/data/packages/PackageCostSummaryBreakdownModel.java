package com.expedia.bookings.data.packages;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageCostSummaryBreakdownModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageCostSummaryBreakdownModel;", "", "standaloneHotelPrice", "", "standaloneFlightsPrice", "referenceTotalPrice", "savings", "totalPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStandaloneHotelPrice", "()Ljava/lang/String;", "getStandaloneFlightsPrice", "getReferenceTotalPrice", "getSavings", "getTotalPrice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PackageCostSummaryBreakdownModel {
    private final String referenceTotalPrice;
    private final String savings;
    private final String standaloneFlightsPrice;
    private final String standaloneHotelPrice;
    private final String totalPrice;

    public PackageCostSummaryBreakdownModel(String str, String str2, String str3, String str4, String str5) {
        this.standaloneHotelPrice = str;
        this.standaloneFlightsPrice = str2;
        this.referenceTotalPrice = str3;
        this.savings = str4;
        this.totalPrice = str5;
    }

    public static /* synthetic */ PackageCostSummaryBreakdownModel copy$default(PackageCostSummaryBreakdownModel packageCostSummaryBreakdownModel, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = packageCostSummaryBreakdownModel.standaloneHotelPrice;
        }
        if ((i14 & 2) != 0) {
            str2 = packageCostSummaryBreakdownModel.standaloneFlightsPrice;
        }
        if ((i14 & 4) != 0) {
            str3 = packageCostSummaryBreakdownModel.referenceTotalPrice;
        }
        if ((i14 & 8) != 0) {
            str4 = packageCostSummaryBreakdownModel.savings;
        }
        if ((i14 & 16) != 0) {
            str5 = packageCostSummaryBreakdownModel.totalPrice;
        }
        String str6 = str5;
        String str7 = str3;
        return packageCostSummaryBreakdownModel.copy(str, str2, str7, str4, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStandaloneHotelPrice() {
        return this.standaloneHotelPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStandaloneFlightsPrice() {
        return this.standaloneFlightsPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final String getReferenceTotalPrice() {
        return this.referenceTotalPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSavings() {
        return this.savings;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    public final PackageCostSummaryBreakdownModel copy(String standaloneHotelPrice, String standaloneFlightsPrice, String referenceTotalPrice, String savings, String totalPrice) {
        return new PackageCostSummaryBreakdownModel(standaloneHotelPrice, standaloneFlightsPrice, referenceTotalPrice, savings, totalPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageCostSummaryBreakdownModel)) {
            return false;
        }
        PackageCostSummaryBreakdownModel packageCostSummaryBreakdownModel = (PackageCostSummaryBreakdownModel) other;
        return Intrinsics.m123810e(this.standaloneHotelPrice, packageCostSummaryBreakdownModel.standaloneHotelPrice) && Intrinsics.m123810e(this.standaloneFlightsPrice, packageCostSummaryBreakdownModel.standaloneFlightsPrice) && Intrinsics.m123810e(this.referenceTotalPrice, packageCostSummaryBreakdownModel.referenceTotalPrice) && Intrinsics.m123810e(this.savings, packageCostSummaryBreakdownModel.savings) && Intrinsics.m123810e(this.totalPrice, packageCostSummaryBreakdownModel.totalPrice);
    }

    public final String getReferenceTotalPrice() {
        return this.referenceTotalPrice;
    }

    public final String getSavings() {
        return this.savings;
    }

    public final String getStandaloneFlightsPrice() {
        return this.standaloneFlightsPrice;
    }

    public final String getStandaloneHotelPrice() {
        return this.standaloneHotelPrice;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        String str = this.standaloneHotelPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.standaloneFlightsPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.referenceTotalPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.savings;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.totalPrice;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageCostSummaryBreakdownModel(standaloneHotelPrice=" + this.standaloneHotelPrice + ", standaloneFlightsPrice=" + this.standaloneFlightsPrice + ", referenceTotalPrice=" + this.referenceTotalPrice + ", savings=" + this.savings + ", totalPrice=" + this.totalPrice + ")";
    }
}
