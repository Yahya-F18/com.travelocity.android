package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_Address;
import com.affirm.android.model.C$AutoValue_Address;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Address implements Parcelable {

    public static abstract class Builder {
        public abstract Address build();

        public abstract Builder setCity(String str);

        public abstract Builder setCountry(String str);

        public abstract Builder setPostalCode(String str);

        public abstract Builder setRegion1Code(String str);

        public abstract Builder setStreet1(String str);

        public abstract Builder setStreet2(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_Address.Builder();
    }

    public static AbstractC19444v<Address> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Address.GsonTypeAdapter(c19427e);
    }

    public abstract String city();

    public abstract String country();

    @InterfaceC55851c(PlaceTypes.POSTAL_CODE)
    public abstract String postalCode();

    @InterfaceC55851c("region1_code")
    public abstract String region1Code();

    public abstract String street1();

    public abstract String street2();
}
