package com.affirm.android.model;

import com.affirm.android.model.AffirmTrackProduct;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_AffirmTrackProduct, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_AffirmTrackProduct extends AffirmTrackProduct {
    private final String brand;
    private final String category;
    private final String coupon;
    private final String name;
    private final Integer price;
    private final String productId;
    private final Integer quantity;
    private final String variant;

    /* compiled from: $$AutoValue_AffirmTrackProduct.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_AffirmTrackProduct$Builder */
    public static class Builder extends AffirmTrackProduct.Builder {
        private String brand;
        private String category;
        private String coupon;
        private String name;
        private Integer price;
        private String productId;
        private Integer quantity;
        private String variant;

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct build() {
            String str = "";
            if (this.productId == null) {
                str = " productId";
            }
            if (str.isEmpty()) {
                return new AutoValue_AffirmTrackProduct(this.productId, this.brand, this.category, this.coupon, this.name, this.price, this.quantity, this.variant);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setBrand(String str) {
            this.brand = str;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setCategory(String str) {
            this.category = str;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setCoupon(String str) {
            this.coupon = str;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setName(String str) {
            this.name = str;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setPrice(Integer num) {
            this.price = num;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setProductId(String str) {
            if (str == null) {
                throw new NullPointerException("Null productId");
            }
            this.productId = str;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setQuantity(Integer num) {
            this.quantity = num;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrackProduct.Builder
        public AffirmTrackProduct.Builder setVariant(String str) {
            this.variant = str;
            return this;
        }
    }

    public C$$AutoValue_AffirmTrackProduct(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, String str6) {
        if (str == null) {
            throw new NullPointerException("Null productId");
        }
        this.productId = str;
        this.brand = str2;
        this.category = str3;
        this.coupon = str4;
        this.name = str5;
        this.price = num;
        this.quantity = num2;
        this.variant = str6;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("brand")
    public String brand() {
        return this.brand;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("category")
    public String category() {
        return this.category;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("coupon")
    public String coupon() {
        return this.coupon;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        Integer num2;
        String str5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AffirmTrackProduct) {
            AffirmTrackProduct affirmTrackProduct = (AffirmTrackProduct) obj;
            if (this.productId.equals(affirmTrackProduct.productId()) && ((str = this.brand) != null ? str.equals(affirmTrackProduct.brand()) : affirmTrackProduct.brand() == null) && ((str2 = this.category) != null ? str2.equals(affirmTrackProduct.category()) : affirmTrackProduct.category() == null) && ((str3 = this.coupon) != null ? str3.equals(affirmTrackProduct.coupon()) : affirmTrackProduct.coupon() == null) && ((str4 = this.name) != null ? str4.equals(affirmTrackProduct.name()) : affirmTrackProduct.name() == null) && ((num = this.price) != null ? num.equals(affirmTrackProduct.price()) : affirmTrackProduct.price() == null) && ((num2 = this.quantity) != null ? num2.equals(affirmTrackProduct.quantity()) : affirmTrackProduct.quantity() == null) && ((str5 = this.variant) != null ? str5.equals(affirmTrackProduct.variant()) : affirmTrackProduct.variant() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.productId.hashCode() ^ 1000003) * 1000003;
        String str = this.brand;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.category;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.coupon;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.name;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        Integer num = this.price;
        int iHashCode6 = (iHashCode5 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.quantity;
        int iHashCode7 = (iHashCode6 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str5 = this.variant;
        return iHashCode7 ^ (str5 != null ? str5.hashCode() : 0);
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("name")
    public String name() {
        return this.name;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c(AppsFlyerConstants.PRICE)
    public Integer price() {
        return this.price;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("productId")
    public String productId() {
        return this.productId;
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("quantity")
    public Integer quantity() {
        return this.quantity;
    }

    public String toString() {
        return "AffirmTrackProduct{productId=" + this.productId + ", brand=" + this.brand + ", category=" + this.category + ", coupon=" + this.coupon + ", name=" + this.name + ", price=" + this.price + ", quantity=" + this.quantity + ", variant=" + this.variant + "}";
    }

    @Override // com.affirm.android.model.AffirmTrackProduct
    @InterfaceC55851c("variant")
    public String variant() {
        return this.variant;
    }
}
