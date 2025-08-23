package com.expedia.cars.data.details;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsuranceDetailPriming.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/data/details/Product;", "", "__typename", "", "additionalInfo", "", "Lcom/expedia/cars/data/details/InfoDialog;", TabsElement.JSON_PROPERTY_DIVIDER, "", "header", AppsFlyerConstants.PRICE, "solicitations", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/Object;Ljava/lang/Object;Ljava/util/List;)V", "get__typename", "()Ljava/lang/String;", "getAdditionalInfo", "()Ljava/util/List;", "getDivider", "()Z", "getHeader", "()Ljava/lang/Object;", "getPrice", "getSolicitations", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Product {
    public static final int $stable = 8;

    @NotNull
    private final String __typename;

    @NotNull
    private final List<InfoDialog> additionalInfo;
    private final boolean divider;
    private final Object header;
    private final Object price;

    @NotNull
    private final List<String> solicitations;

    public Product(@NotNull String __typename, @NotNull List<InfoDialog> additionalInfo, boolean z14, Object obj, Object obj2, @NotNull List<String> solicitations) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(additionalInfo, "additionalInfo");
        Intrinsics.checkNotNullParameter(solicitations, "solicitations");
        this.__typename = __typename;
        this.additionalInfo = additionalInfo;
        this.divider = z14;
        this.header = obj;
        this.price = obj2;
        this.solicitations = solicitations;
    }

    public static /* synthetic */ Product copy$default(Product product, String str, List list, boolean z14, Object obj, Object obj2, List list2, int i14, Object obj3) {
        if ((i14 & 1) != 0) {
            str = product.__typename;
        }
        if ((i14 & 2) != 0) {
            list = product.additionalInfo;
        }
        if ((i14 & 4) != 0) {
            z14 = product.divider;
        }
        if ((i14 & 8) != 0) {
            obj = product.header;
        }
        if ((i14 & 16) != 0) {
            obj2 = product.price;
        }
        if ((i14 & 32) != 0) {
            list2 = product.solicitations;
        }
        Object obj4 = obj2;
        List list3 = list2;
        return product.copy(str, list, z14, obj, obj4, list3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public final List<InfoDialog> component2() {
        return this.additionalInfo;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getDivider() {
        return this.divider;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getHeader() {
        return this.header;
    }

    /* renamed from: component5, reason: from getter */
    public final Object getPrice() {
        return this.price;
    }

    @NotNull
    public final List<String> component6() {
        return this.solicitations;
    }

    @NotNull
    public final Product copy(@NotNull String __typename, @NotNull List<InfoDialog> additionalInfo, boolean divider, Object header, Object price, @NotNull List<String> solicitations) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(additionalInfo, "additionalInfo");
        Intrinsics.checkNotNullParameter(solicitations, "solicitations");
        return new Product(__typename, additionalInfo, divider, header, price, solicitations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return Intrinsics.m123810e(this.__typename, product.__typename) && Intrinsics.m123810e(this.additionalInfo, product.additionalInfo) && this.divider == product.divider && Intrinsics.m123810e(this.header, product.header) && Intrinsics.m123810e(this.price, product.price) && Intrinsics.m123810e(this.solicitations, product.solicitations);
    }

    @NotNull
    public final List<InfoDialog> getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final boolean getDivider() {
        return this.divider;
    }

    public final Object getHeader() {
        return this.header;
    }

    public final Object getPrice() {
        return this.price;
    }

    @NotNull
    public final List<String> getSolicitations() {
        return this.solicitations;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.additionalInfo.hashCode()) * 31) + Boolean.hashCode(this.divider)) * 31;
        Object obj = this.header;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.price;
        return ((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.solicitations.hashCode();
    }

    @NotNull
    public String toString() {
        return "Product(__typename=" + this.__typename + ", additionalInfo=" + this.additionalInfo + ", divider=" + this.divider + ", header=" + this.header + ", price=" + this.price + ", solicitations=" + this.solicitations + ")";
    }
}
