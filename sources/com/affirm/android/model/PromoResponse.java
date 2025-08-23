package com.affirm.android.model;

import com.affirm.android.model.AutoValue_PromoResponse;
import com.affirm.android.model.C$AutoValue_PromoResponse;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;

/* loaded from: classes12.dex */
public abstract class PromoResponse {

    public static abstract class Builder {
        public abstract PromoResponse build();

        public abstract Builder setPromo(Promo promo);
    }

    public static Builder builder() {
        return new C$AutoValue_PromoResponse.Builder();
    }

    public static AbstractC19444v<PromoResponse> typeAdapter(C19427e c19427e) {
        return new AutoValue_PromoResponse.GsonTypeAdapter(c19427e);
    }

    public abstract Promo promo();
}
