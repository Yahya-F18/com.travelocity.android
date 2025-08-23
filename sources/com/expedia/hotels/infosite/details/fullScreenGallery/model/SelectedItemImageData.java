package com.expedia.hotels.infosite.details.fullScreenGallery.model;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nq1.ImageCarouselData;
import org.jetbrains.annotations.NotNull;
import p453ns.ProductImageInfo;

/* compiled from: SelectedItemImageData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;", "", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Lnq1/b;", "data", "Lns/v0;", "productData", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/util/List;", "component3", "copy", "(ILjava/util/List;Ljava/util/List;)Lcom/expedia/hotels/infosite/details/fullScreenGallery/model/SelectedItemImageData;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getSelectedIndex", "Ljava/util/List;", "getData", "getProductData", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SelectedItemImageData {
    public static final int $stable = 8;
    private final List<ImageCarouselData> data;
    private final List<ProductImageInfo> productData;
    private final int selectedIndex;

    public SelectedItemImageData(int i14, List<ImageCarouselData> list, List<ProductImageInfo> list2) {
        this.selectedIndex = i14;
        this.data = list;
        this.productData = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectedItemImageData copy$default(SelectedItemImageData selectedItemImageData, int i14, List list, List list2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = selectedItemImageData.selectedIndex;
        }
        if ((i15 & 2) != 0) {
            list = selectedItemImageData.data;
        }
        if ((i15 & 4) != 0) {
            list2 = selectedItemImageData.productData;
        }
        return selectedItemImageData.copy(i14, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final List<ImageCarouselData> component2() {
        return this.data;
    }

    public final List<ProductImageInfo> component3() {
        return this.productData;
    }

    @NotNull
    public final SelectedItemImageData copy(int selectedIndex, List<ImageCarouselData> data, List<ProductImageInfo> productData) {
        return new SelectedItemImageData(selectedIndex, data, productData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedItemImageData)) {
            return false;
        }
        SelectedItemImageData selectedItemImageData = (SelectedItemImageData) other;
        return this.selectedIndex == selectedItemImageData.selectedIndex && Intrinsics.m123810e(this.data, selectedItemImageData.data) && Intrinsics.m123810e(this.productData, selectedItemImageData.productData);
    }

    public final List<ImageCarouselData> getData() {
        return this.data;
    }

    public final List<ProductImageInfo> getProductData() {
        return this.productData;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.selectedIndex) * 31;
        List<ImageCarouselData> list = this.data;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ProductImageInfo> list2 = this.productData;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedItemImageData(selectedIndex=" + this.selectedIndex + ", data=" + this.data + ", productData=" + this.productData + ")";
    }

    public /* synthetic */ SelectedItemImageData(int i14, List list, List list2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : list, (i15 & 4) != 0 ? null : list2);
    }
}
