package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_AffirmTrackProduct;
import com.affirm.android.model.C$AutoValue_AffirmTrackProduct;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class AffirmTrackProduct implements Parcelable {

    public static abstract class Builder {
        public abstract AffirmTrackProduct build();

        public abstract Builder setBrand(String str);

        public abstract Builder setCategory(String str);

        public abstract Builder setCoupon(String str);

        public abstract Builder setName(String str);

        public abstract Builder setPrice(Integer num);

        public abstract Builder setProductId(String str);

        public abstract Builder setQuantity(Integer num);

        public abstract Builder setVariant(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_AffirmTrackProduct.Builder();
    }

    public static AbstractC19444v<AffirmTrackProduct> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_AffirmTrackProduct.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("brand")
    public abstract String brand();

    @InterfaceC55851c("category")
    public abstract String category();

    @InterfaceC55851c("coupon")
    public abstract String coupon();

    @InterfaceC55851c("name")
    public abstract String name();

    @InterfaceC55851c(AppsFlyerConstants.PRICE)
    public abstract Integer price();

    @InterfaceC55851c("productId")
    public abstract String productId();

    @InterfaceC55851c("quantity")
    public abstract Integer quantity();

    @InterfaceC55851c("variant")
    public abstract String variant();
}
