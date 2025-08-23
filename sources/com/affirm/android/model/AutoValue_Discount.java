package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Discount;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Discount extends C$AutoValue_Discount {
    public static final Parcelable.Creator<AutoValue_Discount> CREATOR = new Parcelable.Creator<AutoValue_Discount>() { // from class: com.affirm.android.model.AutoValue_Discount.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Discount createFromParcel(Parcel parcel) {
            return new AutoValue_Discount(parcel.readString(), Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Discount[] newArray(int i14) {
            return new AutoValue_Discount[i14];
        }
    };

    public AutoValue_Discount(final String str, final Integer num) {
        new C$$AutoValue_Discount(str, num) { // from class: com.affirm.android.model.$AutoValue_Discount

            /* renamed from: com.affirm.android.model.$AutoValue_Discount$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Discount> {
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Discount)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Discount read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Discount.Builder builder = Discount.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if (strNextName.equals("discount_amount")) {
                                AbstractC19444v<Integer> abstractC19444vM53911q = this.integer_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(Integer.class);
                                    this.integer_adapter = abstractC19444vM53911q;
                                }
                                builder.setAmount(abstractC19444vM53911q.read(c76131a));
                            } else if (strNextName.equals("discount_display_name")) {
                                AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                if (abstractC19444vM53911q2 == null) {
                                    abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q2;
                                }
                                builder.setDisplayName(abstractC19444vM53911q2.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, Discount discount) throws IOException {
                    if (discount == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("discount_display_name");
                    if (discount.displayName() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, discount.displayName());
                    }
                    c76133c.mo189881s("discount_amount");
                    if (discount.amount() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q2 = this.integer_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, discount.amount());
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
        parcel.writeInt(amount().intValue());
    }
}
