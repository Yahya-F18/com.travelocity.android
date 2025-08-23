package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\r\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\"\u001a\u0004\u0018\u000102J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u001b\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e0\rHÆ\u0003J\t\u0010;\u001a\u00020\u0011HÆ\u0003J\t\u0010<\u001a\u00020\u0013HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0013HÆ\u0003J\t\u0010@\u001a\u00020\u000fHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0013HÆ\u0003J¿\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0013HÆ\u0001J\u0006\u0010D\u001a\u00020\u000fJ\u0013\u0010E\u001a\u00020\u00132\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020\u000fHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001J\u0016\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010*\"\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010*R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010*R\u0011\u0010\u0017\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0011\u0010\u0019\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*¨\u0006O"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardData;", "Landroid/os/Parcelable;", "carouselTravelerString", "", "modalTravelerString", "fareFamilyCode", "badge", "Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardBadge;", AppsFlyerConstants.PRICE, "Lcom/expedia/legacy/rateDetails/upsell/data/DeltaPrice;", "priceSubString", "cabinClass", "basicAmenity", "", "Lkotlin/Pair;", "", "showMoreDialogData", "Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "isSelected", "", "tripTypeString", "isSplitTicket", "isOutBound", "cardPosition", "totalPriceString", "shouldShowTotalPrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardBadge;Lcom/expedia/legacy/rateDetails/upsell/data/DeltaPrice;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;ZLjava/lang/String;ZZILjava/lang/String;Z)V", "getCarouselTravelerString", "()Ljava/lang/String;", "getModalTravelerString", "getFareFamilyCode", "getBadge", "()Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardBadge;", "getPrice", "()Lcom/expedia/legacy/rateDetails/upsell/data/DeltaPrice;", "getPriceSubString", "getCabinClass", "getBasicAmenity", "()Ljava/util/List;", "getShowMoreDialogData", "()Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "()Z", "setSelected", "(Z)V", "getTripTypeString", "getCardPosition", "()I", "getTotalPriceString", "getShouldShowTotalPrice", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UpSellCardData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<UpSellCardData> CREATOR = new Creator();

    @NotNull
    private final UpSellCardBadge badge;

    @NotNull
    private final List<Pair<Integer, String>> basicAmenity;

    @NotNull
    private final String cabinClass;
    private final int cardPosition;
    private final String carouselTravelerString;

    @NotNull
    private final String fareFamilyCode;
    private final boolean isOutBound;
    private boolean isSelected;
    private final boolean isSplitTicket;
    private final String modalTravelerString;

    @NotNull
    private final DeltaPrice price;

    @NotNull
    private final String priceSubString;
    private final boolean shouldShowTotalPrice;

    @NotNull
    private final ShowMoreUpSellDialogData showMoreDialogData;

    @NotNull
    private final String totalPriceString;

    @NotNull
    private final String tripTypeString;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<UpSellCardData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpSellCardData createFromParcel(Parcel parcel) {
            boolean z14;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UpSellCardBadge upSellCardBadgeValueOf = UpSellCardBadge.valueOf(parcel.readString());
            DeltaPrice deltaPriceCreateFromParcel = DeltaPrice.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(parcel.readSerializable());
            }
            ShowMoreUpSellDialogData showMoreUpSellDialogDataCreateFromParcel = ShowMoreUpSellDialogData.CREATOR.createFromParcel(parcel);
            boolean z15 = true;
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = true;
                z15 = false;
            }
            return new UpSellCardData(string, string2, string3, upSellCardBadgeValueOf, deltaPriceCreateFromParcel, string4, string5, arrayList, showMoreUpSellDialogDataCreateFromParcel, z15, parcel.readString(), parcel.readInt() != 0 ? z14 : false, parcel.readInt() != 0 ? z14 : false, parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? z14 : false);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpSellCardData[] newArray(int i14) {
            return new UpSellCardData[i14];
        }
    }

    public UpSellCardData(String str, String str2, @NotNull String fareFamilyCode, @NotNull UpSellCardBadge badge, @NotNull DeltaPrice price, @NotNull String priceSubString, @NotNull String cabinClass, @NotNull List<Pair<Integer, String>> basicAmenity, @NotNull ShowMoreUpSellDialogData showMoreDialogData, boolean z14, @NotNull String tripTypeString, boolean z15, boolean z16, int i14, @NotNull String totalPriceString, boolean z17) {
        Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(priceSubString, "priceSubString");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(basicAmenity, "basicAmenity");
        Intrinsics.checkNotNullParameter(showMoreDialogData, "showMoreDialogData");
        Intrinsics.checkNotNullParameter(tripTypeString, "tripTypeString");
        Intrinsics.checkNotNullParameter(totalPriceString, "totalPriceString");
        this.carouselTravelerString = str;
        this.modalTravelerString = str2;
        this.fareFamilyCode = fareFamilyCode;
        this.badge = badge;
        this.price = price;
        this.priceSubString = priceSubString;
        this.cabinClass = cabinClass;
        this.basicAmenity = basicAmenity;
        this.showMoreDialogData = showMoreDialogData;
        this.isSelected = z14;
        this.tripTypeString = tripTypeString;
        this.isSplitTicket = z15;
        this.isOutBound = z16;
        this.cardPosition = i14;
        this.totalPriceString = totalPriceString;
        this.shouldShowTotalPrice = z17;
    }

    /* renamed from: component1, reason: from getter */
    public final String getCarouselTravelerString() {
        return this.carouselTravelerString;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getTripTypeString() {
        return this.tripTypeString;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsSplitTicket() {
        return this.isSplitTicket;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getIsOutBound() {
        return this.isOutBound;
    }

    /* renamed from: component14, reason: from getter */
    public final int getCardPosition() {
        return this.cardPosition;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getTotalPriceString() {
        return this.totalPriceString;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getShouldShowTotalPrice() {
        return this.shouldShowTotalPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final String getModalTravelerString() {
        return this.modalTravelerString;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final UpSellCardBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DeltaPrice getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getPriceSubString() {
        return this.priceSubString;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    public final List<Pair<Integer, String>> component8() {
        return this.basicAmenity;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final ShowMoreUpSellDialogData getShowMoreDialogData() {
        return this.showMoreDialogData;
    }

    @NotNull
    public final UpSellCardData copy(String carouselTravelerString, String modalTravelerString, @NotNull String fareFamilyCode, @NotNull UpSellCardBadge badge, @NotNull DeltaPrice price, @NotNull String priceSubString, @NotNull String cabinClass, @NotNull List<Pair<Integer, String>> basicAmenity, @NotNull ShowMoreUpSellDialogData showMoreDialogData, boolean isSelected, @NotNull String tripTypeString, boolean isSplitTicket, boolean isOutBound, int cardPosition, @NotNull String totalPriceString, boolean shouldShowTotalPrice) {
        Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
        Intrinsics.checkNotNullParameter(badge, "badge");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(priceSubString, "priceSubString");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(basicAmenity, "basicAmenity");
        Intrinsics.checkNotNullParameter(showMoreDialogData, "showMoreDialogData");
        Intrinsics.checkNotNullParameter(tripTypeString, "tripTypeString");
        Intrinsics.checkNotNullParameter(totalPriceString, "totalPriceString");
        return new UpSellCardData(carouselTravelerString, modalTravelerString, fareFamilyCode, badge, price, priceSubString, cabinClass, basicAmenity, showMoreDialogData, isSelected, tripTypeString, isSplitTicket, isOutBound, cardPosition, totalPriceString, shouldShowTotalPrice);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpSellCardData)) {
            return false;
        }
        UpSellCardData upSellCardData = (UpSellCardData) other;
        return Intrinsics.m123810e(this.carouselTravelerString, upSellCardData.carouselTravelerString) && Intrinsics.m123810e(this.modalTravelerString, upSellCardData.modalTravelerString) && Intrinsics.m123810e(this.fareFamilyCode, upSellCardData.fareFamilyCode) && this.badge == upSellCardData.badge && Intrinsics.m123810e(this.price, upSellCardData.price) && Intrinsics.m123810e(this.priceSubString, upSellCardData.priceSubString) && Intrinsics.m123810e(this.cabinClass, upSellCardData.cabinClass) && Intrinsics.m123810e(this.basicAmenity, upSellCardData.basicAmenity) && Intrinsics.m123810e(this.showMoreDialogData, upSellCardData.showMoreDialogData) && this.isSelected == upSellCardData.isSelected && Intrinsics.m123810e(this.tripTypeString, upSellCardData.tripTypeString) && this.isSplitTicket == upSellCardData.isSplitTicket && this.isOutBound == upSellCardData.isOutBound && this.cardPosition == upSellCardData.cardPosition && Intrinsics.m123810e(this.totalPriceString, upSellCardData.totalPriceString) && this.shouldShowTotalPrice == upSellCardData.shouldShowTotalPrice;
    }

    @NotNull
    public final UpSellCardBadge getBadge() {
        return this.badge;
    }

    @NotNull
    public final List<Pair<Integer, String>> getBasicAmenity() {
        return this.basicAmenity;
    }

    @NotNull
    public final String getCabinClass() {
        return this.cabinClass;
    }

    public final int getCardPosition() {
        return this.cardPosition;
    }

    public final String getCarouselTravelerString() {
        return this.carouselTravelerString;
    }

    @NotNull
    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    public final String getModalTravelerString() {
        return this.modalTravelerString;
    }

    @NotNull
    public final DeltaPrice getPrice() {
        return this.price;
    }

    @NotNull
    public final String getPriceSubString() {
        return this.priceSubString;
    }

    public final boolean getShouldShowTotalPrice() {
        return this.shouldShowTotalPrice;
    }

    @NotNull
    public final ShowMoreUpSellDialogData getShowMoreDialogData() {
        return this.showMoreDialogData;
    }

    @NotNull
    public final String getTotalPriceString() {
        return this.totalPriceString;
    }

    @NotNull
    public final String getTripTypeString() {
        return this.tripTypeString;
    }

    public int hashCode() {
        String str = this.carouselTravelerString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modalTravelerString;
        return ((((((((((((((((((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.fareFamilyCode.hashCode()) * 31) + this.badge.hashCode()) * 31) + this.price.hashCode()) * 31) + this.priceSubString.hashCode()) * 31) + this.cabinClass.hashCode()) * 31) + this.basicAmenity.hashCode()) * 31) + this.showMoreDialogData.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.tripTypeString.hashCode()) * 31) + Boolean.hashCode(this.isSplitTicket)) * 31) + Boolean.hashCode(this.isOutBound)) * 31) + Integer.hashCode(this.cardPosition)) * 31) + this.totalPriceString.hashCode()) * 31) + Boolean.hashCode(this.shouldShowTotalPrice);
    }

    public final boolean isOutBound() {
        return this.isOutBound;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isSplitTicket() {
        return this.isSplitTicket;
    }

    public final void setSelected(boolean z14) {
        this.isSelected = z14;
    }

    @NotNull
    public String toString() {
        return "UpSellCardData(carouselTravelerString=" + this.carouselTravelerString + ", modalTravelerString=" + this.modalTravelerString + ", fareFamilyCode=" + this.fareFamilyCode + ", badge=" + this.badge + ", price=" + this.price + ", priceSubString=" + this.priceSubString + ", cabinClass=" + this.cabinClass + ", basicAmenity=" + this.basicAmenity + ", showMoreDialogData=" + this.showMoreDialogData + ", isSelected=" + this.isSelected + ", tripTypeString=" + this.tripTypeString + ", isSplitTicket=" + this.isSplitTicket + ", isOutBound=" + this.isOutBound + ", cardPosition=" + this.cardPosition + ", totalPriceString=" + this.totalPriceString + ", shouldShowTotalPrice=" + this.shouldShowTotalPrice + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.carouselTravelerString);
        dest.writeString(this.modalTravelerString);
        dest.writeString(this.fareFamilyCode);
        dest.writeString(this.badge.name());
        this.price.writeToParcel(dest, flags);
        dest.writeString(this.priceSubString);
        dest.writeString(this.cabinClass);
        List<Pair<Integer, String>> list = this.basicAmenity;
        dest.writeInt(list.size());
        Iterator<Pair<Integer, String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        this.showMoreDialogData.writeToParcel(dest, flags);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeString(this.tripTypeString);
        dest.writeInt(this.isSplitTicket ? 1 : 0);
        dest.writeInt(this.isOutBound ? 1 : 0);
        dest.writeInt(this.cardPosition);
        dest.writeString(this.totalPriceString);
        dest.writeInt(this.shouldShowTotalPrice ? 1 : 0);
    }

    /* renamed from: getPrice, reason: collision with other method in class */
    public final CharSequence m280013getPrice() {
        return this.shouldShowTotalPrice ? this.totalPriceString : this.price.getDisplayPrice().getFormattedMoney(33);
    }

    public /* synthetic */ UpSellCardData(String str, String str2, String str3, UpSellCardBadge upSellCardBadge, DeltaPrice deltaPrice, String str4, String str5, List list, ShowMoreUpSellDialogData showMoreUpSellDialogData, boolean z14, String str6, boolean z15, boolean z16, int i14, String str7, boolean z17, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, upSellCardBadge, deltaPrice, str4, str5, list, showMoreUpSellDialogData, (i15 & 512) != 0 ? false : z14, str6, z15, z16, i14, str7, z17);
    }
}
