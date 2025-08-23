package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.AffirmTrackOrder;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_AffirmTrackOrder extends C$AutoValue_AffirmTrackOrder {
    public static final Parcelable.Creator<AutoValue_AffirmTrackOrder> CREATOR = new Parcelable.Creator<AutoValue_AffirmTrackOrder>() { // from class: com.affirm.android.model.AutoValue_AffirmTrackOrder.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrackOrder createFromParcel(Parcel parcel) {
            return new AutoValue_AffirmTrackOrder(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrackOrder[] newArray(int i14) {
            return new AutoValue_AffirmTrackOrder[i14];
        }
    };

    public AutoValue_AffirmTrackOrder(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final Integer num, final Integer num2, final Integer num3, final String str7, final Integer num4, final Integer num5) {
        new C$$AutoValue_AffirmTrackOrder(str, str2, str3, str4, str5, str6, num, num2, num3, str7, num4, num5) { // from class: com.affirm.android.model.$AutoValue_AffirmTrackOrder

            /* renamed from: com.affirm.android.model.$AutoValue_AffirmTrackOrder$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<AffirmTrackOrder> {
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(AffirmTrackOrder)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public AffirmTrackOrder read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    AffirmTrackOrder.Builder builder = AffirmTrackOrder.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() != EnumC76132b.NULL) {
                            strNextName.getClass();
                            switch (strNextName) {
                                case "coupon":
                                    AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                    if (abstractC19444vM53911q == null) {
                                        abstractC19444vM53911q = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q;
                                    }
                                    builder.setCoupon(abstractC19444vM53911q.read(c76131a));
                                    break;
                                case "orderId":
                                    AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setOrderId(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "shippingMethod":
                                    AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setShippingMethod(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "shipping":
                                    AbstractC19444v<Integer> abstractC19444vM53911q4 = this.integer_adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setShipping(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                case "checkoutId":
                                    AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                    if (abstractC19444vM53911q5 == null) {
                                        abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q5;
                                    }
                                    builder.setCheckoutId(abstractC19444vM53911q5.read(c76131a));
                                    break;
                                case "tax":
                                    AbstractC19444v<Integer> abstractC19444vM53911q6 = this.integer_adapter;
                                    if (abstractC19444vM53911q6 == null) {
                                        abstractC19444vM53911q6 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q6;
                                    }
                                    builder.setTax(abstractC19444vM53911q6.read(c76131a));
                                    break;
                                case "total":
                                    AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                                    if (abstractC19444vM53911q7 == null) {
                                        abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q7;
                                    }
                                    builder.setTotal(abstractC19444vM53911q7.read(c76131a));
                                    break;
                                case "discount":
                                    AbstractC19444v<Integer> abstractC19444vM53911q8 = this.integer_adapter;
                                    if (abstractC19444vM53911q8 == null) {
                                        abstractC19444vM53911q8 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q8;
                                    }
                                    builder.setDiscount(abstractC19444vM53911q8.read(c76131a));
                                    break;
                                case "currency":
                                    AbstractC19444v<String> abstractC19444vM53911q9 = this.string_adapter;
                                    if (abstractC19444vM53911q9 == null) {
                                        abstractC19444vM53911q9 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q9;
                                    }
                                    builder.setCurrency(abstractC19444vM53911q9.read(c76131a));
                                    break;
                                case "revenue":
                                    AbstractC19444v<Integer> abstractC19444vM53911q10 = this.integer_adapter;
                                    if (abstractC19444vM53911q10 == null) {
                                        abstractC19444vM53911q10 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q10;
                                    }
                                    builder.setRevenue(abstractC19444vM53911q10.read(c76131a));
                                    break;
                                case "paymentMethod":
                                    AbstractC19444v<String> abstractC19444vM53911q11 = this.string_adapter;
                                    if (abstractC19444vM53911q11 == null) {
                                        abstractC19444vM53911q11 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q11;
                                    }
                                    builder.setPaymentMethod(abstractC19444vM53911q11.read(c76131a));
                                    break;
                                case "storeName":
                                    AbstractC19444v<String> abstractC19444vM53911q12 = this.string_adapter;
                                    if (abstractC19444vM53911q12 == null) {
                                        abstractC19444vM53911q12 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q12;
                                    }
                                    builder.setStoreName(abstractC19444vM53911q12.read(c76131a));
                                    break;
                                default:
                                    c76131a.skipValue();
                                    break;
                            }
                        } else {
                            c76131a.mo189867y();
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, AffirmTrackOrder affirmTrackOrder) throws IOException {
                    if (affirmTrackOrder == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("storeName");
                    if (affirmTrackOrder.storeName() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, affirmTrackOrder.storeName());
                    }
                    c76133c.mo189881s("orderId");
                    if (affirmTrackOrder.orderId() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, affirmTrackOrder.orderId());
                    }
                    c76133c.mo189881s("paymentMethod");
                    if (affirmTrackOrder.paymentMethod() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, affirmTrackOrder.paymentMethod());
                    }
                    c76133c.mo189881s("checkoutId");
                    if (affirmTrackOrder.checkoutId() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, affirmTrackOrder.checkoutId());
                    }
                    c76133c.mo189881s("coupon");
                    if (affirmTrackOrder.coupon() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, affirmTrackOrder.coupon());
                    }
                    c76133c.mo189881s("currency");
                    if (affirmTrackOrder.currency() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, affirmTrackOrder.currency());
                    }
                    c76133c.mo189881s("discount");
                    if (affirmTrackOrder.discount() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                        if (abstractC19444vM53911q7 == null) {
                            abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q7;
                        }
                        abstractC19444vM53911q7.write(c76133c, affirmTrackOrder.discount());
                    }
                    c76133c.mo189881s("revenue");
                    if (affirmTrackOrder.revenue() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q8 = this.integer_adapter;
                        if (abstractC19444vM53911q8 == null) {
                            abstractC19444vM53911q8 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q8;
                        }
                        abstractC19444vM53911q8.write(c76133c, affirmTrackOrder.revenue());
                    }
                    c76133c.mo189881s("shipping");
                    if (affirmTrackOrder.shipping() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q9 = this.integer_adapter;
                        if (abstractC19444vM53911q9 == null) {
                            abstractC19444vM53911q9 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q9;
                        }
                        abstractC19444vM53911q9.write(c76133c, affirmTrackOrder.shipping());
                    }
                    c76133c.mo189881s("shippingMethod");
                    if (affirmTrackOrder.shippingMethod() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q10 = this.string_adapter;
                        if (abstractC19444vM53911q10 == null) {
                            abstractC19444vM53911q10 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q10;
                        }
                        abstractC19444vM53911q10.write(c76133c, affirmTrackOrder.shippingMethod());
                    }
                    c76133c.mo189881s("tax");
                    if (affirmTrackOrder.tax() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q11 = this.integer_adapter;
                        if (abstractC19444vM53911q11 == null) {
                            abstractC19444vM53911q11 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q11;
                        }
                        abstractC19444vM53911q11.write(c76133c, affirmTrackOrder.tax());
                    }
                    c76133c.mo189881s("total");
                    if (affirmTrackOrder.total() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q12 = this.integer_adapter;
                        if (abstractC19444vM53911q12 == null) {
                            abstractC19444vM53911q12 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q12;
                        }
                        abstractC19444vM53911q12.write(c76133c, affirmTrackOrder.total());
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
        parcel.writeString(storeName());
        parcel.writeString(orderId());
        parcel.writeString(paymentMethod());
        if (checkoutId() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(checkoutId());
        }
        if (coupon() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(coupon());
        }
        if (currency() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(currency());
        }
        if (discount() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(discount().intValue());
        }
        if (revenue() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(revenue().intValue());
        }
        if (shipping() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(shipping().intValue());
        }
        if (shippingMethod() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(shippingMethod());
        }
        if (tax() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(tax().intValue());
        }
        if (total() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(total().intValue());
        }
    }
}
