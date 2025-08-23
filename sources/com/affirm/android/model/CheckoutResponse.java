package com.affirm.android.model;

import com.affirm.android.model.AutoValue_CheckoutResponse;
import com.affirm.android.model.C$AutoValue_CheckoutResponse;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.identity.presentation.LoginContainerActivity;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class CheckoutResponse {

    public static abstract class Builder {
        public abstract CheckoutResponse build();

        public abstract Builder setRedirectUrl(String str);
    }

    public static Builder builder() {
        return new C$AutoValue_CheckoutResponse.Builder();
    }

    public static AbstractC19444v<CheckoutResponse> typeAdapter(C19427e c19427e) {
        return new AutoValue_CheckoutResponse.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c(LoginContainerActivity.REDIRECT_URL)
    public abstract String redirectUrl();
}
