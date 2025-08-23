package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Shipping;
import com.expedia.creditcard.CreditCardDestination;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Shipping extends C$AutoValue_Shipping {
    public static final Parcelable.Creator<AutoValue_Shipping> CREATOR = new Parcelable.Creator<AutoValue_Shipping>() { // from class: com.affirm.android.model.AutoValue_Shipping.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Shipping createFromParcel(Parcel parcel) {
            return new AutoValue_Shipping((Address) parcel.readParcelable(Address.class.getClassLoader()), (Name) parcel.readParcelable(Name.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Shipping[] newArray(int i14) {
            return new AutoValue_Shipping[i14];
        }
    };

    public AutoValue_Shipping(final Address address, final Name name, final String str, final String str2) {
        new C$$AutoValue_Shipping(address, name, str, str2) { // from class: com.affirm.android.model.$AutoValue_Shipping

            /* renamed from: com.affirm.android.model.$AutoValue_Shipping$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Shipping> {
                private volatile AbstractC19444v<Address> address_adapter;
                private final C19427e gson;
                private volatile AbstractC19444v<Name> name_adapter;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Shipping)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Shipping read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Shipping.Builder builder = Shipping.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if (strNextName.equals(CreditCardDestination.PHONE_NUMBER)) {
                                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q;
                                }
                                builder.setPhoneNumber(abstractC19444vM53911q.read(c76131a));
                            } else if (PlaceTypes.ADDRESS.equals(strNextName)) {
                                AbstractC19444v<Address> abstractC19444vM53911q2 = this.address_adapter;
                                if (abstractC19444vM53911q2 == null) {
                                    abstractC19444vM53911q2 = this.gson.m53911q(Address.class);
                                    this.address_adapter = abstractC19444vM53911q2;
                                }
                                builder.setAddress(abstractC19444vM53911q2.read(c76131a));
                            } else if ("name".equals(strNextName)) {
                                AbstractC19444v<Name> abstractC19444vM53911q3 = this.name_adapter;
                                if (abstractC19444vM53911q3 == null) {
                                    abstractC19444vM53911q3 = this.gson.m53911q(Name.class);
                                    this.name_adapter = abstractC19444vM53911q3;
                                }
                                builder.setName(abstractC19444vM53911q3.read(c76131a));
                            } else if ("email".equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                                if (abstractC19444vM53911q4 == null) {
                                    abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q4;
                                }
                                builder.setEmail(abstractC19444vM53911q4.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, Shipping shipping) throws IOException {
                    if (shipping == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s(PlaceTypes.ADDRESS);
                    if (shipping.address() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Address> abstractC19444vM53911q = this.address_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(Address.class);
                            this.address_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, shipping.address());
                    }
                    c76133c.mo189881s("name");
                    if (shipping.name() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<Name> abstractC19444vM53911q2 = this.name_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(Name.class);
                            this.name_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, shipping.name());
                    }
                    c76133c.mo189881s(CreditCardDestination.PHONE_NUMBER);
                    if (shipping.phoneNumber() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        abstractC19444vM53911q3.write(c76133c, shipping.phoneNumber());
                    }
                    c76133c.mo189881s("email");
                    if (shipping.email() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q4 = this.string_adapter;
                        if (abstractC19444vM53911q4 == null) {
                            abstractC19444vM53911q4 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q4;
                        }
                        abstractC19444vM53911q4.write(c76133c, shipping.email());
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
        parcel.writeParcelable(address(), i14);
        parcel.writeParcelable(name(), i14);
        if (phoneNumber() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(phoneNumber());
        }
        if (email() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(email());
        }
    }
}
