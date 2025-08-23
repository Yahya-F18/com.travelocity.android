package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Merchant;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Merchant extends C$AutoValue_Merchant {
    public static final Parcelable.Creator<AutoValue_Merchant> CREATOR = new Parcelable.Creator<AutoValue_Merchant>() { // from class: com.affirm.android.model.AutoValue_Merchant.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Merchant createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            String string = parcel.readString();
            String string2 = parcel.readInt() == 0 ? parcel.readString() : null;
            String string3 = parcel.readInt() == 0 ? parcel.readString() : null;
            String string4 = parcel.readInt() == 0 ? parcel.readString() : null;
            if (parcel.readInt() == 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() == 1);
            } else {
                boolValueOf = null;
            }
            return new AutoValue_Merchant(string, string2, string3, string4, boolValueOf, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Merchant[] newArray(int i14) {
            return new AutoValue_Merchant[i14];
        }
    };

    public AutoValue_Merchant(final String str, final String str2, final String str3, final String str4, final Boolean bool, final String str5, final Integer num) {
        new C$$AutoValue_Merchant(str, str2, str3, str4, bool, str5, num) { // from class: com.affirm.android.model.$AutoValue_Merchant

            /* renamed from: com.affirm.android.model.$AutoValue_Merchant$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Merchant> {
                private volatile AbstractC19444v<Boolean> boolean__adapter;
                private final C19427e gson;
                private volatile AbstractC19444v<Integer> integer_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Merchant)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Merchant read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Merchant.Builder builder = Merchant.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() != EnumC76132b.NULL) {
                            strNextName.getClass();
                            switch (strNextName) {
                                case "user_cancel_url":
                                    AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                    if (abstractC19444vM53911q == null) {
                                        abstractC19444vM53911q = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q;
                                    }
                                    builder.setCancelUrl(abstractC19444vM53911q.read(c76131a));
                                    break;
                                case "card_auth_window":
                                    AbstractC19444v<Integer> abstractC19444vM53911q2 = this.integer_adapter;
                                    if (abstractC19444vM53911q2 == null) {
                                        abstractC19444vM53911q2 = this.gson.m53911q(Integer.class);
                                        this.integer_adapter = abstractC19444vM53911q2;
                                    }
                                    builder.setCardAuthWindow(abstractC19444vM53911q2.read(c76131a));
                                    break;
                                case "user_confirmation_url":
                                    AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                    if (abstractC19444vM53911q3 == null) {
                                        abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q3;
                                    }
                                    builder.setConfirmationUrl(abstractC19444vM53911q3.read(c76131a));
                                    break;
                                case "use_vcn":
                                    AbstractC19444v<Boolean> abstractC19444vM53911q4 = this.boolean__adapter;
                                    if (abstractC19444vM53911q4 == null) {
                                        abstractC19444vM53911q4 = this.gson.m53911q(Boolean.class);
                                        this.boolean__adapter = abstractC19444vM53911q4;
                                    }
                                    builder.setUseVcn(abstractC19444vM53911q4.read(c76131a));
                                    break;
                                case "caas":
                                    AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                    if (abstractC19444vM53911q5 == null) {
                                        abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q5;
                                    }
                                    builder.setCaas(abstractC19444vM53911q5.read(c76131a));
                                    break;
                                case "name":
                                    AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                                    if (abstractC19444vM53911q6 == null) {
                                        abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q6;
                                    }
                                    builder.setName(abstractC19444vM53911q6.read(c76131a));
                                    break;
                                case "public_api_key":
                                    AbstractC19444v<String> abstractC19444vM53911q7 = this.string_adapter;
                                    if (abstractC19444vM53911q7 == null) {
                                        abstractC19444vM53911q7 = this.gson.m53911q(String.class);
                                        this.string_adapter = abstractC19444vM53911q7;
                                    }
                                    builder.setPublicApiKey(abstractC19444vM53911q7.read(c76131a));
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
                public void write(C76133c c76133c, Merchant merchant) throws IOException {
                    if (merchant == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("public_api_key");
                    if (merchant.publicApiKey() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, merchant.publicApiKey());
                    }
                    c76133c.mo189881s("user_confirmation_url");
                    if (merchant.confirmationUrl() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, merchant.confirmationUrl());
                    }
                    c76133c.mo189881s("user_cancel_url");
                    if (merchant.cancelUrl() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, merchant.cancelUrl());
                    }
                    c76133c.mo189881s("name");
                    if (merchant.name() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, merchant.name());
                    }
                    c76133c.mo189881s("use_vcn");
                    if (merchant.useVcn() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Boolean> abstractC19444vM53911q5 = this.boolean__adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(Boolean.class);
                            this.boolean__adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, merchant.useVcn());
                    }
                    c76133c.mo189881s("caas");
                    if (merchant.caas() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, merchant.caas());
                    }
                    c76133c.mo189881s("card_auth_window");
                    if (merchant.cardAuthWindow() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Integer> abstractC19444vM53911q7 = this.integer_adapter;
                        if (abstractC19444vM53911q7 == null) {
                            abstractC19444vM53911q7 = this.gson.m53911q(Integer.class);
                            this.integer_adapter = abstractC19444vM53911q7;
                        }
                        abstractC19444vM53911q7.write(c76133c, merchant.cardAuthWindow());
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
        parcel.writeString(publicApiKey());
        if (confirmationUrl() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(confirmationUrl());
        }
        if (cancelUrl() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(cancelUrl());
        }
        if (name() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(name());
        }
        if (useVcn() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(useVcn().booleanValue() ? 1 : 0);
        }
        if (caas() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(caas());
        }
        if (cardAuthWindow() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeInt(cardAuthWindow().intValue());
        }
    }
}
