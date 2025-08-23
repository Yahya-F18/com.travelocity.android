package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_CardDetails;
import com.affirm.android.model.C$AutoValue_CardDetails;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class CardDetails implements Parcelable {

    public static abstract class Builder {
        public abstract CardDetails build();

        public abstract Builder setCallbackId(String str);

        public abstract Builder setCardholderName(String str);

        public abstract Builder setCheckoutToken(String str);

        public abstract Builder setCvv(String str);

        public abstract Builder setExpiration(String str);

        public abstract Builder setId(String str);

        public abstract Builder setNumber(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_CardDetails.Builder();
    }

    public static AbstractC19444v<CardDetails> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_CardDetails.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("callback_id")
    public abstract String callbackId();

    @InterfaceC55851c("cardholder_name")
    public abstract String cardholderName();

    @InterfaceC55851c("checkout_token")
    public abstract String checkoutToken();

    @InterfaceC55851c("cvv")
    public abstract String cvv();

    @InterfaceC55851c("expiration")
    public abstract String expiration();

    @InterfaceC55851c("id")
    /* renamed from: id */
    public abstract String mo34713id();

    @InterfaceC55851c("number")
    public abstract String number();
}
