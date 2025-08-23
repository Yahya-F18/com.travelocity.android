package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Address;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Address extends C$AutoValue_Address {
    public static final Parcelable.Creator<AutoValue_Address> CREATOR = new Parcelable.Creator<AutoValue_Address>() { // from class: com.affirm.android.model.AutoValue_Address.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Address createFromParcel(Parcel parcel) {
            return new AutoValue_Address(parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Address[] newArray(int i14) {
            return new AutoValue_Address[i14];
        }
    };

    public AutoValue_Address(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        new C$$AutoValue_Address(str, str2, str3, str4, str5, str6) { // from class: com.affirm.android.model.$AutoValue_Address

            /* renamed from: com.affirm.android.model.$AutoValue_Address$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Address> {
                private final C19427e gson;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Address)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Address read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Address.Builder builder = Address.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if (strNextName.equals(PlaceTypes.POSTAL_CODE)) {
                                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q;
                                }
                                builder.setPostalCode(abstractC19444vM53911q.read(c76131a));
                            } else if (strNextName.equals("region1_code")) {
                                AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                if (abstractC19444vM53911q2 == null) {
                                    abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q2;
                                }
                                builder.setRegion1Code(abstractC19444vM53911q2.read(c76131a));
                            } else if ("street1".equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                                if (abstractC19444vM53911q3 == null) {
                                    abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q3;
                                }
                                builder.setStreet1(abstractC19444vM53911q3.read(c76131a));
                            } else if ("street2".equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                if (abstractC19444vM53911q4 == null) {
                                    abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q4;
                                }
                                builder.setStreet2(abstractC19444vM53911q4.read(c76131a));
                            } else if ("city".equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                                if (abstractC19444vM53911q5 == null) {
                                    abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q5;
                                }
                                builder.setCity(abstractC19444vM53911q5.read(c76131a));
                            } else if ("country".equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                                if (abstractC19444vM53911q6 == null) {
                                    abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q6;
                                }
                                builder.setCountry(abstractC19444vM53911q6.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, Address address) throws IOException {
                    if (address == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("street1");
                    if (address.street1() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, address.street1());
                    }
                    c76133c.mo189881s("street2");
                    if (address.street2() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, address.street2());
                    }
                    c76133c.mo189881s("city");
                    if (address.city() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, address.city());
                    }
                    c76133c.mo189881s("region1_code");
                    if (address.region1Code() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, address.region1Code());
                    }
                    c76133c.mo189881s(PlaceTypes.POSTAL_CODE);
                    if (address.postalCode() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q5 = this.string_adapter;
                        if (abstractC19444vM53911q5 == null) {
                            abstractC19444vM53911q5 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q5;
                        }
                        abstractC19444vM53911q5.write(c76133c, address.postalCode());
                    }
                    c76133c.mo189881s("country");
                    if (address.country() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q6 = this.string_adapter;
                        if (abstractC19444vM53911q6 == null) {
                            abstractC19444vM53911q6 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q6;
                        }
                        abstractC19444vM53911q6.write(c76133c, address.country());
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
        parcel.writeString(street1());
        if (street2() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(street2());
        }
        parcel.writeString(city());
        parcel.writeString(region1Code());
        parcel.writeString(postalCode());
        parcel.writeString(country());
    }
}
