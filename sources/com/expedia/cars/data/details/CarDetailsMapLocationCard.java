package com.expedia.cars.data.details;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "", "addressText", "", "locationSubInfo", "", "vendorName", "vendorImage", "Lcom/expedia/cars/data/details/Image;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lcom/expedia/cars/data/details/CarActionableItem;", "getDirectionButton", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/cars/data/details/Image;Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/CarActionableItem;)V", "getAddressText", "()Ljava/lang/String;", "getLocationSubInfo", "()Ljava/util/List;", "getVendorName", "getVendorImage", "()Lcom/expedia/cars/data/details/Image;", "getCloseButton", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getGetDirectionButton", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDetailsMapLocationCard {
    public static final int $stable = 8;
    private final String addressText;
    private final CarActionableItem closeButton;
    private final CarActionableItem getDirectionButton;
    private final List<String> locationSubInfo;
    private final Image vendorImage;
    private final String vendorName;

    public CarDetailsMapLocationCard(String str, List<String> list, String str2, Image image, CarActionableItem carActionableItem, CarActionableItem carActionableItem2) {
        this.addressText = str;
        this.locationSubInfo = list;
        this.vendorName = str2;
        this.vendorImage = image;
        this.closeButton = carActionableItem;
        this.getDirectionButton = carActionableItem2;
    }

    public static /* synthetic */ CarDetailsMapLocationCard copy$default(CarDetailsMapLocationCard carDetailsMapLocationCard, String str, List list, String str2, Image image, CarActionableItem carActionableItem, CarActionableItem carActionableItem2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carDetailsMapLocationCard.addressText;
        }
        if ((i14 & 2) != 0) {
            list = carDetailsMapLocationCard.locationSubInfo;
        }
        if ((i14 & 4) != 0) {
            str2 = carDetailsMapLocationCard.vendorName;
        }
        if ((i14 & 8) != 0) {
            image = carDetailsMapLocationCard.vendorImage;
        }
        if ((i14 & 16) != 0) {
            carActionableItem = carDetailsMapLocationCard.closeButton;
        }
        if ((i14 & 32) != 0) {
            carActionableItem2 = carDetailsMapLocationCard.getDirectionButton;
        }
        CarActionableItem carActionableItem3 = carActionableItem;
        CarActionableItem carActionableItem4 = carActionableItem2;
        return carDetailsMapLocationCard.copy(str, list, str2, image, carActionableItem3, carActionableItem4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAddressText() {
        return this.addressText;
    }

    public final List<String> component2() {
        return this.locationSubInfo;
    }

    /* renamed from: component3, reason: from getter */
    public final String getVendorName() {
        return this.vendorName;
    }

    /* renamed from: component4, reason: from getter */
    public final Image getVendorImage() {
        return this.vendorImage;
    }

    /* renamed from: component5, reason: from getter */
    public final CarActionableItem getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: component6, reason: from getter */
    public final CarActionableItem getGetDirectionButton() {
        return this.getDirectionButton;
    }

    @NotNull
    public final CarDetailsMapLocationCard copy(String addressText, List<String> locationSubInfo, String vendorName, Image vendorImage, CarActionableItem closeButton, CarActionableItem getDirectionButton) {
        return new CarDetailsMapLocationCard(addressText, locationSubInfo, vendorName, vendorImage, closeButton, getDirectionButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDetailsMapLocationCard)) {
            return false;
        }
        CarDetailsMapLocationCard carDetailsMapLocationCard = (CarDetailsMapLocationCard) other;
        return Intrinsics.m123810e(this.addressText, carDetailsMapLocationCard.addressText) && Intrinsics.m123810e(this.locationSubInfo, carDetailsMapLocationCard.locationSubInfo) && Intrinsics.m123810e(this.vendorName, carDetailsMapLocationCard.vendorName) && Intrinsics.m123810e(this.vendorImage, carDetailsMapLocationCard.vendorImage) && Intrinsics.m123810e(this.closeButton, carDetailsMapLocationCard.closeButton) && Intrinsics.m123810e(this.getDirectionButton, carDetailsMapLocationCard.getDirectionButton);
    }

    public final String getAddressText() {
        return this.addressText;
    }

    public final CarActionableItem getCloseButton() {
        return this.closeButton;
    }

    public final CarActionableItem getGetDirectionButton() {
        return this.getDirectionButton;
    }

    public final List<String> getLocationSubInfo() {
        return this.locationSubInfo;
    }

    public final Image getVendorImage() {
        return this.vendorImage;
    }

    public final String getVendorName() {
        return this.vendorName;
    }

    public int hashCode() {
        String str = this.addressText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.locationSubInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.vendorName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Image image = this.vendorImage;
        int iHashCode4 = (iHashCode3 + (image == null ? 0 : image.hashCode())) * 31;
        CarActionableItem carActionableItem = this.closeButton;
        int iHashCode5 = (iHashCode4 + (carActionableItem == null ? 0 : carActionableItem.hashCode())) * 31;
        CarActionableItem carActionableItem2 = this.getDirectionButton;
        return iHashCode5 + (carActionableItem2 != null ? carActionableItem2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarDetailsMapLocationCard(addressText=" + this.addressText + ", locationSubInfo=" + this.locationSubInfo + ", vendorName=" + this.vendorName + ", vendorImage=" + this.vendorImage + ", closeButton=" + this.closeButton + ", getDirectionButton=" + this.getDirectionButton + ")";
    }
}
