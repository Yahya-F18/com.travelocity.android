package com.expedia.bookings.data.flights;

import com.expedia.bookings.platformfeatures.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0019¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/flights/LegInformation;", "", "deltaTotalPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "totalPrice", "fareFamilyCode", "", "fareFamilyName", "cabinClass", "fareFamilyComponents", "Lcom/expedia/bookings/data/flights/FareFamilyComponents;", "isCheapest", "", "isRecommended", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/flights/FareFamilyComponents;ZZ)V", "getDeltaTotalPrice", "()Lcom/expedia/bookings/platformfeatures/Money;", "getTotalPrice", "getFareFamilyCode", "()Ljava/lang/String;", "getFareFamilyName", "getCabinClass", "getFareFamilyComponents", "()Lcom/expedia/bookings/data/flights/FareFamilyComponents;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LegInformation {

    @NotNull
    private final String cabinClass;

    @NotNull
    private final Money deltaTotalPrice;

    @NotNull
    private final String fareFamilyCode;

    @NotNull
    private final FareFamilyComponents fareFamilyComponents;

    @NotNull
    private final String fareFamilyName;
    private final boolean isCheapest;
    private final boolean isRecommended;

    @NotNull
    private final Money totalPrice;

    public LegInformation(@NotNull Money deltaTotalPrice, @NotNull Money totalPrice, @NotNull String fareFamilyCode, @NotNull String fareFamilyName, @NotNull String cabinClass, @NotNull FareFamilyComponents fareFamilyComponents, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(deltaTotalPrice, "deltaTotalPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
        Intrinsics.checkNotNullParameter(fareFamilyName, "fareFamilyName");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(fareFamilyComponents, "fareFamilyComponents");
        this.deltaTotalPrice = deltaTotalPrice;
        this.totalPrice = totalPrice;
        this.fareFamilyCode = fareFamilyCode;
        this.fareFamilyName = fareFamilyName;
        this.cabinClass = cabinClass;
        this.fareFamilyComponents = fareFamilyComponents;
        this.isCheapest = z14;
        this.isRecommended = z15;
    }

    public static /* synthetic */ LegInformation copy$default(LegInformation legInformation, Money money, Money money2, String str, String str2, String str3, FareFamilyComponents fareFamilyComponents, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = legInformation.deltaTotalPrice;
        }
        if ((i14 & 2) != 0) {
            money2 = legInformation.totalPrice;
        }
        if ((i14 & 4) != 0) {
            str = legInformation.fareFamilyCode;
        }
        if ((i14 & 8) != 0) {
            str2 = legInformation.fareFamilyName;
        }
        if ((i14 & 16) != 0) {
            str3 = legInformation.cabinClass;
        }
        if ((i14 & 32) != 0) {
            fareFamilyComponents = legInformation.fareFamilyComponents;
        }
        if ((i14 & 64) != 0) {
            z14 = legInformation.isCheapest;
        }
        if ((i14 & 128) != 0) {
            z15 = legInformation.isRecommended;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        String str4 = str3;
        FareFamilyComponents fareFamilyComponents2 = fareFamilyComponents;
        return legInformation.copy(money, money2, str, str2, str4, fareFamilyComponents2, z16, z17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Money getDeltaTotalPrice() {
        return this.deltaTotalPrice;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getFareFamilyName() {
        return this.fareFamilyName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final FareFamilyComponents getFareFamilyComponents() {
        return this.fareFamilyComponents;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsCheapest() {
        return this.isCheapest;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsRecommended() {
        return this.isRecommended;
    }

    @NotNull
    public final LegInformation copy(@NotNull Money deltaTotalPrice, @NotNull Money totalPrice, @NotNull String fareFamilyCode, @NotNull String fareFamilyName, @NotNull String cabinClass, @NotNull FareFamilyComponents fareFamilyComponents, boolean isCheapest, boolean isRecommended) {
        Intrinsics.checkNotNullParameter(deltaTotalPrice, "deltaTotalPrice");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
        Intrinsics.checkNotNullParameter(fareFamilyName, "fareFamilyName");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(fareFamilyComponents, "fareFamilyComponents");
        return new LegInformation(deltaTotalPrice, totalPrice, fareFamilyCode, fareFamilyName, cabinClass, fareFamilyComponents, isCheapest, isRecommended);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegInformation)) {
            return false;
        }
        LegInformation legInformation = (LegInformation) other;
        return Intrinsics.m123810e(this.deltaTotalPrice, legInformation.deltaTotalPrice) && Intrinsics.m123810e(this.totalPrice, legInformation.totalPrice) && Intrinsics.m123810e(this.fareFamilyCode, legInformation.fareFamilyCode) && Intrinsics.m123810e(this.fareFamilyName, legInformation.fareFamilyName) && Intrinsics.m123810e(this.cabinClass, legInformation.cabinClass) && Intrinsics.m123810e(this.fareFamilyComponents, legInformation.fareFamilyComponents) && this.isCheapest == legInformation.isCheapest && this.isRecommended == legInformation.isRecommended;
    }

    @NotNull
    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    public final Money getDeltaTotalPrice() {
        return this.deltaTotalPrice;
    }

    @NotNull
    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    @NotNull
    public final FareFamilyComponents getFareFamilyComponents() {
        return this.fareFamilyComponents;
    }

    @NotNull
    public final String getFareFamilyName() {
        return this.fareFamilyName;
    }

    @NotNull
    public final Money getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        return (((((((((((((this.deltaTotalPrice.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + this.fareFamilyCode.hashCode()) * 31) + this.fareFamilyName.hashCode()) * 31) + this.cabinClass.hashCode()) * 31) + this.fareFamilyComponents.hashCode()) * 31) + Boolean.hashCode(this.isCheapest)) * 31) + Boolean.hashCode(this.isRecommended);
    }

    public final boolean isCheapest() {
        return this.isCheapest;
    }

    public final boolean isRecommended() {
        return this.isRecommended;
    }

    @NotNull
    public String toString() {
        return "LegInformation(deltaTotalPrice=" + this.deltaTotalPrice + ", totalPrice=" + this.totalPrice + ", fareFamilyCode=" + this.fareFamilyCode + ", fareFamilyName=" + this.fareFamilyName + ", cabinClass=" + this.cabinClass + ", fareFamilyComponents=" + this.fareFamilyComponents + ", isCheapest=" + this.isCheapest + ", isRecommended=" + this.isRecommended + ")";
    }
}
