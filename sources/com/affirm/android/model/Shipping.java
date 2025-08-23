package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_Shipping;
import com.affirm.android.model.C$AutoValue_Shipping;
import com.expedia.creditcard.CreditCardDestination;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Shipping implements Parcelable {

    public static abstract class Builder {
        public abstract Shipping build();

        public abstract Builder setAddress(Address address);

        public abstract Builder setEmail(String str);

        public abstract Builder setName(Name name);

        public abstract Builder setPhoneNumber(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_Shipping.Builder();
    }

    public static AbstractC19444v<Shipping> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Shipping.GsonTypeAdapter(c19427e);
    }

    public abstract Address address();

    public abstract String email();

    public abstract Name name();

    @InterfaceC55851c(CreditCardDestination.PHONE_NUMBER)
    public abstract String phoneNumber();
}
