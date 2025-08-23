package com.affirm.android.model;

import com.affirm.android.model.AutoValue_Promo;
import com.affirm.android.model.C$AutoValue_Promo;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Promo {

    public static abstract class Builder {
        public abstract Promo build();

        public abstract Builder setAla(String str);

        public abstract Builder setHtmlAla(String str);

        public abstract Builder setPromoConfig(PromoConfig promoConfig);
    }

    public static Builder builder() {
        return new C$AutoValue_Promo.Builder();
    }

    public static AbstractC19444v<Promo> typeAdapter(C19427e c19427e) {
        return new AutoValue_Promo.GsonTypeAdapter(c19427e);
    }

    public abstract String ala();

    @InterfaceC55851c("html_ala")
    public abstract String htmlAla();

    @InterfaceC55851c("config")
    public abstract PromoConfig promoConfig();

    public abstract Builder toBuilder();
}
