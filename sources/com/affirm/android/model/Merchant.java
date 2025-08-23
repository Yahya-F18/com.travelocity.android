package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_Merchant;
import com.affirm.android.model.C$AutoValue_Merchant;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Merchant implements Parcelable {

    public static abstract class Builder {
        public abstract Merchant build();

        public abstract Builder setCaas(String str);

        public abstract Builder setCancelUrl(String str);

        public abstract Builder setCardAuthWindow(Integer num);

        public abstract Builder setConfirmationUrl(String str);

        public abstract Builder setName(String str);

        public abstract Builder setPublicApiKey(String str);

        public abstract Builder setUseVcn(Boolean bool);
    }

    public static Builder builder() {
        return new C$$AutoValue_Merchant.Builder();
    }

    public static AbstractC19444v<Merchant> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Merchant.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("caas")
    public abstract String caas();

    @InterfaceC55851c("user_cancel_url")
    public abstract String cancelUrl();

    @InterfaceC55851c("card_auth_window")
    public abstract Integer cardAuthWindow();

    @InterfaceC55851c("user_confirmation_url")
    public abstract String confirmationUrl();

    @InterfaceC55851c("name")
    public abstract String name();

    @InterfaceC55851c("public_api_key")
    public abstract String publicApiKey();

    @InterfaceC55851c("use_vcn")
    public abstract Boolean useVcn();
}
