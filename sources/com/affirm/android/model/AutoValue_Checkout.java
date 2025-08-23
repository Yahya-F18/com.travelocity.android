package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Checkout;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.p063eg.clickstream.serde.Key;
import java.io.IOException;
import java.util.Map;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Checkout extends C$AutoValue_Checkout {
    public static final Parcelable.Creator<AutoValue_Checkout> CREATOR = new Parcelable.Creator<AutoValue_Checkout>() { // from class: com.affirm.android.model.AutoValue_Checkout.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Checkout createFromParcel(Parcel parcel) {
            return new AutoValue_Checkout(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readHashMap(Item.class.getClassLoader()), parcel.readHashMap(Discount.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, (Shipping) parcel.readParcelable(Shipping.class.getClassLoader()), (Billing) parcel.readParcelable(Billing.class.getClassLoader()), Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()), parcel.readHashMap(String.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Checkout[] newArray(int i14) {
            return new AutoValue_Checkout[i14];
        }
    };

    public AutoValue_Checkout(final String str, final Map<String, Item> map, final Map<String, Discount> map2, final String str2, final Shipping shipping, final Billing billing, final Integer num, final Integer num2, final Integer num3, final Map<String, String> map3, final String str3) {
        new C$$AutoValue_Checkout(str, map, map2, str2, shipping, billing, num, num2, num3, map3, str3) { // from class: com.affirm.android.model.$AutoValue_Checkout

            /* renamed from: com.affirm.android.model.$AutoValue_Checkout$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Checkout> {
                private volatile AbstractC19444v<Billing> billing_adapter;
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<Map<String, Discount>> map__string_discount_adapter;
                private volatile AbstractC19444v<Map<String, Item>> map__string_item_adapter;
                private volatile AbstractC19444v<Map<String, String>> map__string_string_adapter;
                private volatile AbstractC19444v<Shipping> shipping_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Checkout)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Checkout read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Checkout.Builder builder = Checkout.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() != EnumC76132b.NULL) {
                            strNextName.getClass();
                            switch (strNextName) {
                                case "tax_amount":
                                    AbstractC19444v<Integer> abstractC19444vM53911q = this.integer_adapter;
                                    if (abstractC19444vM53911q == null) {
                                        abstractC19444vM53911q = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q;
                                    }
                                    builder.setTaxAmount(abstractC19444vM53911q.read(c76131a));
                                    break;
                                case "shipping":
                                    AbstractC19444v<Shipping> abstractC19444vM53911q2 = this.shipping_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(Shipping.class);
                                        this.shipping_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setShippingAddress(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "metadata":
                                    AbstractC19444v<Map<String, String>> abstractC19444vM53912r = this.map__string_string_adapter;
                                    if (abstractC19444vM53912r == null) {
                                        abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, String.class));
                                        this.map__string_string_adapter = abstractC19444vM53912r;
                                    }
                                    builder.setMetadata(abstractC19444vM53912r.read(c76131a));
                                    break;
                                case "billing":
                                    AbstractC19444v<Billing> abstractC19444vM53911q3 = this.billing_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(Billing.class);
                                        this.billing_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setBillingAddress(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "currency":
                                    AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setCurrency(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                case "order_id":
                                    AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                    if (abstractC19444vM53911q5 == null) {
                                        abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q5;
                                    }
                                    builder.setOrderId(abstractC19444vM53911q5.read(c76131a));
                                    break;
                                case "shipping_amount":
                                    AbstractC19444v<Integer> abstractC19444vM53911q6 = this.integer_adapter;
                                    if (abstractC19444vM53911q6 == null) {
                                        abstractC19444vM53911q6 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q6;
                                    }
                                    builder.setShippingAmount(abstractC19444vM53911q6.read(c76131a));
                                    break;
                                case "financing_program":
                                    AbstractC19444v<String> abstractC19444vM53911q7 = this.string_adapter;
                                    if (abstractC19444vM53911q7 == null) {
                                        abstractC19444vM53911q7 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q7;
                                    }
                                    builder.setFinancingProgram(abstractC19444vM53911q7.read(c76131a));
                                    break;
                                default:
                                    if (!"items".equals(strNextName)) {
                                        if (!"discounts".equals(strNextName)) {
                                            if (!"total".equals(strNextName)) {
                                                c76131a.skipValue();
                                                break;
                                            } else {
                                                AbstractC19444v<Integer> abstractC19444vM53911q8 = this.integer_adapter;
                                                if (abstractC19444vM53911q8 == null) {
                                                    abstractC19444vM53911q8 = this.gson.m53911q(Integer.class);
                                                    this.integer_adapter = abstractC19444vM53911q8;
                                                }
                                                builder.setTotal(abstractC19444vM53911q8.read(c76131a));
                                                break;
                                            }
                                        } else {
                                            AbstractC19444v<Map<String, Discount>> abstractC19444vM53912r2 = this.map__string_discount_adapter;
                                            if (abstractC19444vM53912r2 == null) {
                                                abstractC19444vM53912r2 = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, Discount.class));
                                                this.map__string_discount_adapter = abstractC19444vM53912r2;
                                            }
                                            builder.setDiscounts(abstractC19444vM53912r2.read(c76131a));
                                            break;
                                        }
                                    } else {
                                        AbstractC19444v<Map<String, Item>> abstractC19444vM53912r3 = this.map__string_item_adapter;
                                        if (abstractC19444vM53912r3 == null) {
                                            abstractC19444vM53912r3 = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, Item.class));
                                            this.map__string_item_adapter = abstractC19444vM53912r3;
                                        }
                                        builder.setItems(abstractC19444vM53912r3.read(c76131a));
                                        break;
                                    }
                            }
                        } else {
                            c76131a.mo189867y();
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, Checkout checkout) throws IOException {
                    if (checkout == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("order_id");
                    if (checkout.orderId() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, checkout.orderId());
                    }
                    c76133c.mo189881s("items");
                    if (checkout.items() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Map<String, Item>> abstractC19444vM53912r = this.map__string_item_adapter;
                        if (abstractC19444vM53912r == null) {
                            abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, Item.class));
                            this.map__string_item_adapter = abstractC19444vM53912r;
                        }
                        abstractC19444vM53912r.write(c76133c, checkout.items());
                    }
                    c76133c.mo189881s("discounts");
                    if (checkout.discounts() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Map<String, Discount>> abstractC19444vM53912r2 = this.map__string_discount_adapter;
                        if (abstractC19444vM53912r2 == null) {
                            abstractC19444vM53912r2 = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, Discount.class));
                            this.map__string_discount_adapter = abstractC19444vM53912r2;
                        }
                        abstractC19444vM53912r2.write(c76133c, checkout.discounts());
                    }
                    c76133c.mo189881s("currency");
                    if (checkout.currency() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, checkout.currency());
                    }
                    c76133c.mo189881s("shipping");
                    if (checkout.shippingAddress() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Shipping> abstractC19444vM53911q3 = this.shipping_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(Shipping.class);
                            this.shipping_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, checkout.shippingAddress());
                    }
                    c76133c.mo189881s("billing");
                    if (checkout.billingAddress() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Billing> abstractC19444vM53911q4 = this.billing_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(Billing.class);
                            this.billing_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, checkout.billingAddress());
                    }
                    c76133c.mo189881s("shipping_amount");
                    if (checkout.shippingAmount() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q5 = this.integer_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, checkout.shippingAmount());
                    }
                    c76133c.mo189881s("tax_amount");
                    if (checkout.taxAmount() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q6 = this.integer_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, checkout.taxAmount());
                    }
                    c76133c.mo189881s("total");
                    if (checkout.total() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                        if (abstractC19444vM53911q7 == null) {
                            abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q7;
                        }
                        abstractC19444vM53911q7.write(c76133c, checkout.total());
                    }
                    c76133c.mo189881s(Key.METADATA);
                    if (checkout.metadata() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Map<String, String>> abstractC19444vM53912r3 = this.map__string_string_adapter;
                        if (abstractC19444vM53912r3 == null) {
                            abstractC19444vM53912r3 = this.gson.m53912r(C73923a.getParameterized(Map.class, String.class, String.class));
                            this.map__string_string_adapter = abstractC19444vM53912r3;
                        }
                        abstractC19444vM53912r3.write(c76133c, checkout.metadata());
                    }
                    c76133c.mo189881s("financing_program");
                    if (checkout.financingProgram() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q8 = this.string_adapter;
                        if (abstractC19444vM53911q8 == null) {
                            abstractC19444vM53911q8 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q8;
                        }
                        abstractC19444vM53911q8.write(c76133c, checkout.financingProgram());
                    }
                    c76133c.mo189874g();
                }
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        if (orderId() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(orderId());
        }
        parcel.writeMap(items());
        parcel.writeMap(discounts());
        if (currency() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(currency());
        }
        parcel.writeParcelable(shippingAddress(), i14);
        parcel.writeParcelable(billingAddress(), i14);
        parcel.writeInt(shippingAmount().intValue());
        parcel.writeInt(taxAmount().intValue());
        parcel.writeInt(total().intValue());
        parcel.writeMap(metadata());
        if (financingProgram() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(financingProgram());
        }
    }
}
