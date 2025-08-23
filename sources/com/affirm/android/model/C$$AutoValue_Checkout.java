package com.affirm.android.model;

import com.affirm.android.model.Checkout;
import com.p063eg.clickstream.serde.Key;
import java.util.Map;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_Checkout, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_Checkout extends Checkout {
    private final Billing billingAddress;
    private final String currency;
    private final Map<String, Discount> discounts;
    private final String financingProgram;
    private final Map<String, Item> items;
    private final Map<String, String> metadata;
    private final String orderId;
    private final Shipping shippingAddress;
    private final Integer shippingAmount;
    private final Integer taxAmount;
    private final Integer total;

    /* compiled from: $$AutoValue_Checkout.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_Checkout$Builder */
    public static class Builder extends Checkout.Builder {
        private Billing billingAddress;
        private String currency;
        private Map<String, Discount> discounts;
        private String financingProgram;
        private Map<String, Item> items;
        private Map<String, String> metadata;
        private String orderId;
        private Shipping shippingAddress;
        private Integer shippingAmount;
        private Integer taxAmount;
        private Integer total;

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout autoBuild() {
            String str = "";
            if (this.items == null) {
                str = " items";
            }
            if (this.shippingAmount == null) {
                str = str + " shippingAmount";
            }
            if (this.taxAmount == null) {
                str = str + " taxAmount";
            }
            if (this.total == null) {
                str = str + " total";
            }
            if (str.isEmpty()) {
                return new AutoValue_Checkout(this.orderId, this.items, this.discounts, this.currency, this.shippingAddress, this.billingAddress, this.shippingAmount, this.taxAmount, this.total, this.metadata, this.financingProgram);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setBillingAddress(Billing billing) {
            this.billingAddress = billing;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setCurrency(String str) {
            this.currency = str;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setDiscounts(Map<String, Discount> map) {
            this.discounts = map;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setFinancingProgram(String str) {
            this.financingProgram = str;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setItems(Map<String, Item> map) {
            if (map == null) {
                throw new NullPointerException("Null items");
            }
            this.items = map;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setMetadata(Map<String, String> map) {
            this.metadata = map;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setOrderId(String str) {
            this.orderId = str;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setShippingAddress(Shipping shipping) {
            this.shippingAddress = shipping;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setShippingAmount(Integer num) {
            if (num == null) {
                throw new NullPointerException("Null shippingAmount");
            }
            this.shippingAmount = num;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setTaxAmount(Integer num) {
            if (num == null) {
                throw new NullPointerException("Null taxAmount");
            }
            this.taxAmount = num;
            return this;
        }

        @Override // com.affirm.android.model.Checkout.Builder
        public Checkout.Builder setTotal(Integer num) {
            if (num == null) {
                throw new NullPointerException("Null total");
            }
            this.total = num;
            return this;
        }
    }

    public C$$AutoValue_Checkout(String str, Map<String, Item> map, Map<String, Discount> map2, String str2, Shipping shipping, Billing billing, Integer num, Integer num2, Integer num3, Map<String, String> map3, String str3) {
        this.orderId = str;
        if (map == null) {
            throw new NullPointerException("Null items");
        }
        this.items = map;
        this.discounts = map2;
        this.currency = str2;
        this.shippingAddress = shipping;
        this.billingAddress = billing;
        if (num == null) {
            throw new NullPointerException("Null shippingAmount");
        }
        this.shippingAmount = num;
        if (num2 == null) {
            throw new NullPointerException("Null taxAmount");
        }
        this.taxAmount = num2;
        if (num3 == null) {
            throw new NullPointerException("Null total");
        }
        this.total = num3;
        this.metadata = map3;
        this.financingProgram = str3;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("billing")
    public Billing billingAddress() {
        return this.billingAddress;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("currency")
    public String currency() {
        return this.currency;
    }

    @Override // com.affirm.android.model.Checkout
    public Map<String, Discount> discounts() {
        return this.discounts;
    }

    public boolean equals(Object obj) {
        Map<String, Discount> map;
        String str;
        Shipping shipping;
        Billing billing;
        Map<String, String> map2;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Checkout) {
            Checkout checkout = (Checkout) obj;
            String str3 = this.orderId;
            if (str3 != null ? str3.equals(checkout.orderId()) : checkout.orderId() == null) {
                if (this.items.equals(checkout.items()) && ((map = this.discounts) != null ? map.equals(checkout.discounts()) : checkout.discounts() == null) && ((str = this.currency) != null ? str.equals(checkout.currency()) : checkout.currency() == null) && ((shipping = this.shippingAddress) != null ? shipping.equals(checkout.shippingAddress()) : checkout.shippingAddress() == null) && ((billing = this.billingAddress) != null ? billing.equals(checkout.billingAddress()) : checkout.billingAddress() == null) && this.shippingAmount.equals(checkout.shippingAmount()) && this.taxAmount.equals(checkout.taxAmount()) && this.total.equals(checkout.total()) && ((map2 = this.metadata) != null ? map2.equals(checkout.metadata()) : checkout.metadata() == null) && ((str2 = this.financingProgram) != null ? str2.equals(checkout.financingProgram()) : checkout.financingProgram() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("financing_program")
    public String financingProgram() {
        return this.financingProgram;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.items.hashCode()) * 1000003;
        Map<String, Discount> map = this.discounts;
        int iHashCode2 = (iHashCode ^ (map == null ? 0 : map.hashCode())) * 1000003;
        String str2 = this.currency;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        Shipping shipping = this.shippingAddress;
        int iHashCode4 = (iHashCode3 ^ (shipping == null ? 0 : shipping.hashCode())) * 1000003;
        Billing billing = this.billingAddress;
        int iHashCode5 = (((((((iHashCode4 ^ (billing == null ? 0 : billing.hashCode())) * 1000003) ^ this.shippingAmount.hashCode()) * 1000003) ^ this.taxAmount.hashCode()) * 1000003) ^ this.total.hashCode()) * 1000003;
        Map<String, String> map2 = this.metadata;
        int iHashCode6 = (iHashCode5 ^ (map2 == null ? 0 : map2.hashCode())) * 1000003;
        String str3 = this.financingProgram;
        return iHashCode6 ^ (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.affirm.android.model.Checkout
    public Map<String, Item> items() {
        return this.items;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c(Key.METADATA)
    public Map<String, String> metadata() {
        return this.metadata;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("order_id")
    public String orderId() {
        return this.orderId;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("shipping")
    public Shipping shippingAddress() {
        return this.shippingAddress;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("shipping_amount")
    public Integer shippingAmount() {
        return this.shippingAmount;
    }

    @Override // com.affirm.android.model.Checkout
    @InterfaceC55851c("tax_amount")
    public Integer taxAmount() {
        return this.taxAmount;
    }

    public String toString() {
        return "Checkout{orderId=" + this.orderId + ", items=" + this.items + ", discounts=" + this.discounts + ", currency=" + this.currency + ", shippingAddress=" + this.shippingAddress + ", billingAddress=" + this.billingAddress + ", shippingAmount=" + this.shippingAmount + ", taxAmount=" + this.taxAmount + ", total=" + this.total + ", metadata=" + this.metadata + ", financingProgram=" + this.financingProgram + "}";
    }

    @Override // com.affirm.android.model.Checkout
    public Integer total() {
        return this.total;
    }
}
