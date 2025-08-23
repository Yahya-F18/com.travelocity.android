package com.affirm.android.model;

import com.affirm.android.model.AutoValue_PromoConfig;
import com.affirm.android.model.C$AutoValue_PromoConfig;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class PromoConfig {

    public static abstract class Builder {
        public abstract PromoConfig build();

        public abstract Builder setPromoPrequalEnabled(boolean z14);

        public abstract Builder setPromoStyle(String str);
    }

    public static Builder builder() {
        return new C$AutoValue_PromoConfig.Builder();
    }

    public static AbstractC19444v<PromoConfig> typeAdapter(C19427e c19427e) {
        return new AutoValue_PromoConfig.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("promo_prequal_enabled")
    public abstract boolean promoPrequalEnabled();

    @InterfaceC55851c("promo_style")
    public abstract String promoStyle();

    public abstract Builder toBuilder();
}
