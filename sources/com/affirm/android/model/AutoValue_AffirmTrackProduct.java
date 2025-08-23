package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.AffirmTrackProduct;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_AffirmTrackProduct extends C$AutoValue_AffirmTrackProduct {
    public static final Parcelable.Creator<AutoValue_AffirmTrackProduct> CREATOR = new Parcelable.Creator<AutoValue_AffirmTrackProduct>() { // from class: com.affirm.android.model.AutoValue_AffirmTrackProduct.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrackProduct createFromParcel(Parcel parcel) {
            return new AutoValue_AffirmTrackProduct(parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? parcel.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrackProduct[] newArray(int i14) {
            return new AutoValue_AffirmTrackProduct[i14];
        }
    };

    public AutoValue_AffirmTrackProduct(final String str, final String str2, final String str3, final String str4, final String str5, final Integer num, final Integer num2, final String str6) {
        new C$$AutoValue_AffirmTrackProduct(str, str2, str3, str4, str5, num, num2, str6) { // from class: com.affirm.android.model.$AutoValue_AffirmTrackProduct

            /* renamed from: com.affirm.android.model.$AutoValue_AffirmTrackProduct$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<AffirmTrackProduct> {
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(AffirmTrackProduct)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public AffirmTrackProduct read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    AffirmTrackProduct.Builder builder = AffirmTrackProduct.builder();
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
                                case "quantity":
                                    AbstractC19444v<Integer> abstractC19444vM53911q2 = this.integer_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setQuantity(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "productId":
                                    AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setProductId(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "name":
                                    AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setName(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                case "category":
                                    AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                    if (abstractC19444vM53911q5 == null) {
                                        abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q5;
                                    }
                                    builder.setCategory(abstractC19444vM53911q5.read(c76131a));
                                    break;
                                case "brand":
                                    AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                                    if (abstractC19444vM53911q6 == null) {
                                        abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q6;
                                    }
                                    builder.setBrand(abstractC19444vM53911q6.read(c76131a));
                                    break;
                                case "price":
                                    AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                                    if (abstractC19444vM53911q7 == null) {
                                        abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q7;
                                    }
                                    builder.setPrice(abstractC19444vM53911q7.read(c76131a));
                                    break;
                                case "variant":
                                    AbstractC19444v<String> abstractC19444vM53911q8 = this.string_adapter;
                                    if (abstractC19444vM53911q8 == null) {
                                        abstractC19444vM53911q8 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q8;
                                    }
                                    builder.setVariant(abstractC19444vM53911q8.read(c76131a));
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
                public void write(C76133c c76133c, AffirmTrackProduct affirmTrackProduct) throws IOException {
                    if (affirmTrackProduct == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("productId");
                    if (affirmTrackProduct.productId() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, affirmTrackProduct.productId());
                    }
                    c76133c.mo189881s("brand");
                    if (affirmTrackProduct.brand() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, affirmTrackProduct.brand());
                    }
                    c76133c.mo189881s("category");
                    if (affirmTrackProduct.category() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, affirmTrackProduct.category());
                    }
                    c76133c.mo189881s("coupon");
                    if (affirmTrackProduct.coupon() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, affirmTrackProduct.coupon());
                    }
                    c76133c.mo189881s("name");
                    if (affirmTrackProduct.name() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, affirmTrackProduct.name());
                    }
                    c76133c.mo189881s(AppsFlyerConstants.PRICE);
                    if (affirmTrackProduct.price() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q6 = this.integer_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, affirmTrackProduct.price());
                    }
                    c76133c.mo189881s("quantity");
                    if (affirmTrackProduct.quantity() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                        if (abstractC19444vM53911q7 == null) {
                            abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q7;
                        }
                        abstractC19444vM53911q7.write(c76133c, affirmTrackProduct.quantity());
                    }
                    c76133c.mo189881s("variant");
                    if (affirmTrackProduct.variant() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q8 = this.string_adapter;
                        if (abstractC19444vM53911q8 == null) {
                            abstractC19444vM53911q8 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q8;
                        }
                        abstractC19444vM53911q8.write(c76133c, affirmTrackProduct.variant());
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
        parcel.writeString(productId());
        if (brand() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(brand());
        }
        if (category() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(category());
        }
        if (coupon() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(coupon());
        }
        if (name() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(name());
        }
        if (price() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(price().intValue());
        }
        if (quantity() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(quantity().intValue());
        }
        if (variant() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(variant());
        }
    }
}
