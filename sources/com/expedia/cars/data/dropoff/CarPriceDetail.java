package com.expedia.cars.data.dropoff;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/CarPriceDetail;", "", "priceSubInfo", "", "", "priceTitle", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPriceSubInfo", "()Ljava/util/List;", "getPriceTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarPriceDetail {
    public static final int $stable = 8;
    private final List<String> priceSubInfo;

    @NotNull
    private final String priceTitle;

    public CarPriceDetail(List<String> list, @NotNull String priceTitle) {
        Intrinsics.checkNotNullParameter(priceTitle, "priceTitle");
        this.priceSubInfo = list;
        this.priceTitle = priceTitle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CarPriceDetail copy$default(CarPriceDetail carPriceDetail, List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = carPriceDetail.priceSubInfo;
        }
        if ((i14 & 2) != 0) {
            str = carPriceDetail.priceTitle;
        }
        return carPriceDetail.copy(list, str);
    }

    public final List<String> component1() {
        return this.priceSubInfo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPriceTitle() {
        return this.priceTitle;
    }

    @NotNull
    public final CarPriceDetail copy(List<String> priceSubInfo, @NotNull String priceTitle) {
        Intrinsics.checkNotNullParameter(priceTitle, "priceTitle");
        return new CarPriceDetail(priceSubInfo, priceTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPriceDetail)) {
            return false;
        }
        CarPriceDetail carPriceDetail = (CarPriceDetail) other;
        return Intrinsics.m123810e(this.priceSubInfo, carPriceDetail.priceSubInfo) && Intrinsics.m123810e(this.priceTitle, carPriceDetail.priceTitle);
    }

    public final List<String> getPriceSubInfo() {
        return this.priceSubInfo;
    }

    @NotNull
    public final String getPriceTitle() {
        return this.priceTitle;
    }

    public int hashCode() {
        List<String> list = this.priceSubInfo;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.priceTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarPriceDetail(priceSubInfo=" + this.priceSubInfo + ", priceTitle=" + this.priceTitle + ")";
    }
}
