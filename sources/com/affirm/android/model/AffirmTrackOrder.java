package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_AffirmTrackOrder;
import com.affirm.android.model.C$AutoValue_AffirmTrackOrder;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class AffirmTrackOrder implements Parcelable {

    public static abstract class Builder {
        public abstract AffirmTrackOrder build();

        public abstract Builder setCheckoutId(String str);

        public abstract Builder setCoupon(String str);

        public Builder setCurrency(Currency currency) {
            return setCurrency(currency != null ? currency.name() : null);
        }

        public abstract Builder setCurrency(String str);

        public abstract Builder setDiscount(Integer num);

        public abstract Builder setOrderId(String str);

        public abstract Builder setPaymentMethod(String str);

        public abstract Builder setRevenue(Integer num);

        public abstract Builder setShipping(Integer num);

        public abstract Builder setShippingMethod(String str);

        public abstract Builder setStoreName(String str);

        public abstract Builder setTax(Integer num);

        public abstract Builder setTotal(Integer num);
    }

    public static Builder builder() {
        return new C$$AutoValue_AffirmTrackOrder.Builder();
    }

    public static AbstractC19444v<AffirmTrackOrder> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_AffirmTrackOrder.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("checkoutId")
    public abstract String checkoutId();

    @InterfaceC55851c("coupon")
    public abstract String coupon();

    @InterfaceC55851c("currency")
    public abstract String currency();

    @InterfaceC55851c("discount")
    public abstract Integer discount();

    @InterfaceC55851c("orderId")
    public abstract String orderId();

    @InterfaceC55851c("paymentMethod")
    public abstract String paymentMethod();

    @InterfaceC55851c("revenue")
    public abstract Integer revenue();

    @InterfaceC55851c("shipping")
    public abstract Integer shipping();

    @InterfaceC55851c("shippingMethod")
    public abstract String shippingMethod();

    @InterfaceC55851c("storeName")
    public abstract String storeName();

    @InterfaceC55851c("tax")
    public abstract Integer tax();

    @InterfaceC55851c("total")
    public abstract Integer total();
}
