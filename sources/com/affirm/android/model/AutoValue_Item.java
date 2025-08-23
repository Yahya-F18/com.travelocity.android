package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Item;
import com.expedia.bookings.utils.Constants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.util.List;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Item extends C$AutoValue_Item {
    public static final Parcelable.Creator<AutoValue_Item> CREATOR = new Parcelable.Creator<AutoValue_Item>() { // from class: com.affirm.android.model.AutoValue_Item.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Item createFromParcel(Parcel parcel) {
            return new AutoValue_Item(parcel.readString(), parcel.readString(), Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readArrayList(String.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Item[] newArray(int i14) {
            return new AutoValue_Item[i14];
        }
    };

    public AutoValue_Item(final String str, final String str2, final Integer num, final Integer num2, final String str3, final String str4, final List<List<String>> list) {
        new C$$AutoValue_Item(str, str2, num, num2, str3, str4, list) { // from class: com.affirm.android.model.$AutoValue_Item

            /* renamed from: com.affirm.android.model.$AutoValue_Item$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Item> {
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<List<List<String>>> list__list__string_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Item)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Item read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Item.Builder builder = Item.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() != EnumC76132b.NULL) {
                            strNextName.getClass();
                            switch (strNextName) {
                                case "unit_price":
                                    AbstractC19444v<Integer> abstractC19444vM53911q = this.integer_adapter;
                                    if (abstractC19444vM53911q == null) {
                                        abstractC19444vM53911q = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q;
                                    }
                                    builder.setUnitPrice(abstractC19444vM53911q.read(c76131a));
                                    break;
                                case "item_image_url":
                                    AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setImageUrl(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "item_url":
                                    AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setUrl(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "categories":
                                    AbstractC19444v<List<List<String>>> abstractC19444vM53912r = this.list__list__string_adapter;
                                    if (abstractC19444vM53912r == null) {
                                        abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, C73923a.getParameterized(List.class, String.class).getType()));
                                        this.list__list__string_adapter = abstractC19444vM53912r;
                                    }
                                    builder.setCategories(abstractC19444vM53912r.read(c76131a));
                                    break;
                                case "display_name":
                                    AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setDisplayName(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                default:
                                    if (!"sku".equals(strNextName)) {
                                        if (!"qty".equals(strNextName)) {
                                            c76131a.skipValue();
                                            break;
                                        } else {
                                            AbstractC19444v<Integer> abstractC19444vM53911q5 = this.integer_adapter;
                                            if (abstractC19444vM53911q5 == null) {
                                                abstractC19444vM53911q5 = this.gson.m53911q(Integer.class);
                                                this.integer_adapter = abstractC19444vM53911q5;
                                            }
                                            builder.setQty(abstractC19444vM53911q5.read(c76131a));
                                            break;
                                        }
                                    } else {
                                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                                        if (abstractC19444vM53911q6 == null) {
                                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                                            this.string_adapter = abstractC19444vM53911q6;
                                        }
                                        builder.setSku(abstractC19444vM53911q6.read(c76131a));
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
                public void write(C76133c c76133c, Item item) throws IOException {
                    if (item == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("display_name");
                    if (item.displayName() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, item.displayName());
                    }
                    c76133c.mo189881s("sku");
                    if (item.sku() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, item.sku());
                    }
                    c76133c.mo189881s("unit_price");
                    if (item.unitPrice() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q3 = this.integer_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, item.unitPrice());
                    }
                    c76133c.mo189881s("qty");
                    if (item.qty() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q4 = this.integer_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, item.qty());
                    }
                    c76133c.mo189881s("item_url");
                    if (item.url() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, item.url());
                    }
                    c76133c.mo189881s("item_image_url");
                    if (item.imageUrl() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, item.imageUrl());
                    }
                    c76133c.mo189881s(Constants.DEEPLINK_CATEGORIES_KEY);
                    if (item.categories() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<List<List<String>>> abstractC19444vM53912r = this.list__list__string_adapter;
                        if (abstractC19444vM53912r == null) {
                            abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, C73923a.getParameterized(List.class, String.class).getType()));
                            this.list__list__string_adapter = abstractC19444vM53912r;
                        }
                        abstractC19444vM53912r.write(c76133c, item.categories());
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
        parcel.writeString(displayName());
        parcel.writeString(sku());
        parcel.writeInt(unitPrice().intValue());
        parcel.writeInt(qty().intValue());
        parcel.writeString(url());
        parcel.writeString(imageUrl());
        parcel.writeList(categories());
    }
}
