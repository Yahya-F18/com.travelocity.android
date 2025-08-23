package com.expedia.cars.data.details;

import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J_\u0010\u001d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/data/details/Vehicle;", "", C20314k.a.f69536h, "", "Lcom/expedia/cars/data/details/Attribute;", "category", "", "description", "features", "fuelInfo", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/cars/data/details/Image;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/expedia/cars/data/details/Image;)V", "getAttributes", "()Ljava/util/List;", "getCategory", "()Ljava/lang/String;", "getDescription", "getFeatures", "getFuelInfo", "getImage", "()Lcom/expedia/cars/data/details/Image;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Vehicle {
    public static final int $stable = 8;
    private final List<Attribute> attributes;
    private final String category;
    private final String description;

    @NotNull
    private final List<Object> features;

    @NotNull
    private final List<Object> fuelInfo;
    private final Image image;

    public Vehicle(List<Attribute> list, String str, String str2, @NotNull List<? extends Object> features, @NotNull List<? extends Object> fuelInfo, Image image) {
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(fuelInfo, "fuelInfo");
        this.attributes = list;
        this.category = str;
        this.description = str2;
        this.features = features;
        this.fuelInfo = fuelInfo;
        this.image = image;
    }

    public static /* synthetic */ Vehicle copy$default(Vehicle vehicle, List list, String str, String str2, List list2, List list3, Image image, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = vehicle.attributes;
        }
        if ((i14 & 2) != 0) {
            str = vehicle.category;
        }
        if ((i14 & 4) != 0) {
            str2 = vehicle.description;
        }
        if ((i14 & 8) != 0) {
            list2 = vehicle.features;
        }
        if ((i14 & 16) != 0) {
            list3 = vehicle.fuelInfo;
        }
        if ((i14 & 32) != 0) {
            image = vehicle.image;
        }
        List list4 = list3;
        Image image2 = image;
        return vehicle.copy(list, str, str2, list2, list4, image2);
    }

    public final List<Attribute> component1() {
        return this.attributes;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<Object> component4() {
        return this.features;
    }

    @NotNull
    public final List<Object> component5() {
        return this.fuelInfo;
    }

    /* renamed from: component6, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    @NotNull
    public final Vehicle copy(List<Attribute> attributes, String category, String description, @NotNull List<? extends Object> features, @NotNull List<? extends Object> fuelInfo, Image image) {
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(fuelInfo, "fuelInfo");
        return new Vehicle(attributes, category, description, features, fuelInfo, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Vehicle)) {
            return false;
        }
        Vehicle vehicle = (Vehicle) other;
        return Intrinsics.m123810e(this.attributes, vehicle.attributes) && Intrinsics.m123810e(this.category, vehicle.category) && Intrinsics.m123810e(this.description, vehicle.description) && Intrinsics.m123810e(this.features, vehicle.features) && Intrinsics.m123810e(this.fuelInfo, vehicle.fuelInfo) && Intrinsics.m123810e(this.image, vehicle.image);
    }

    public final List<Attribute> getAttributes() {
        return this.attributes;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<Object> getFeatures() {
        return this.features;
    }

    @NotNull
    public final List<Object> getFuelInfo() {
        return this.fuelInfo;
    }

    public final Image getImage() {
        return this.image;
    }

    public int hashCode() {
        List<Attribute> list = this.attributes;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.category;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.features.hashCode()) * 31) + this.fuelInfo.hashCode()) * 31;
        Image image = this.image;
        return iHashCode3 + (image != null ? image.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Vehicle(attributes=" + this.attributes + ", category=" + this.category + ", description=" + this.description + ", features=" + this.features + ", fuelInfo=" + this.fuelInfo + ", image=" + this.image + ")";
    }
}
