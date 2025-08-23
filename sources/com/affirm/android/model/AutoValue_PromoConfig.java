package com.affirm.android.model;

import com.affirm.android.model.PromoConfig;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import np3.InterfaceC55851c;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_PromoConfig extends C$AutoValue_PromoConfig {

    public static final class GsonTypeAdapter extends AbstractC19444v<PromoConfig> {
        private volatile AbstractC19444v<Boolean> boolean__adapter;
        private final C19427e gson;
        private volatile AbstractC19444v<String> string_adapter;

        public GsonTypeAdapter(C19427e c19427e) {
            this.gson = c19427e;
        }

        public String toString() {
            return "TypeAdapter(PromoConfig)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public PromoConfig read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            PromoConfig.Builder builder = PromoConfig.builder();
            while (c76131a.hasNext()) {
                String strNextName = c76131a.nextName();
                if (c76131a.mo189855I() == EnumC76132b.NULL) {
                    c76131a.mo189867y();
                } else {
                    strNextName.getClass();
                    if (strNextName.equals("promo_prequal_enabled")) {
                        AbstractC19444v<Boolean> abstractC19444vM53911q = this.boolean__adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(Boolean.class);
                            this.boolean__adapter = abstractC19444vM53911q;
                        }
                        builder.setPromoPrequalEnabled(abstractC19444vM53911q.read(c76131a).booleanValue());
                    } else if (strNextName.equals("promo_style")) {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        builder.setPromoStyle(abstractC19444vM53911q2.read(c76131a));
                    } else {
                        c76131a.skipValue();
                    }
                }
            }
            c76131a.mo189859g();
            return builder.build();
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, PromoConfig promoConfig) throws IOException {
            if (promoConfig == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s("promo_prequal_enabled");
            AbstractC19444v<Boolean> abstractC19444vM53911q = this.boolean__adapter;
            if (abstractC19444vM53911q == null) {
                abstractC19444vM53911q = this.gson.m53911q(Boolean.class);
                this.boolean__adapter = abstractC19444vM53911q;
            }
            abstractC19444vM53911q.write(c76133c, Boolean.valueOf(promoConfig.promoPrequalEnabled()));
            c76133c.mo189881s("promo_style");
            if (promoConfig.promoStyle() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                if (abstractC19444vM53911q2 == null) {
                    abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q2;
                }
                abstractC19444vM53911q2.write(c76133c, promoConfig.promoStyle());
            }
            c76133c.mo189874g();
        }
    }

    public AutoValue_PromoConfig(final boolean z14, final String str) {
        new PromoConfig(z14, str) { // from class: com.affirm.android.model.$AutoValue_PromoConfig
            private final boolean promoPrequalEnabled;
            private final String promoStyle;

            /* renamed from: com.affirm.android.model.$AutoValue_PromoConfig$Builder */
            public static class Builder extends PromoConfig.Builder {
                private Boolean promoPrequalEnabled;
                private String promoStyle;

                @Override // com.affirm.android.model.PromoConfig.Builder
                public PromoConfig build() {
                    String str = "";
                    if (this.promoPrequalEnabled == null) {
                        str = " promoPrequalEnabled";
                    }
                    if (this.promoStyle == null) {
                        str = str + " promoStyle";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_PromoConfig(this.promoPrequalEnabled.booleanValue(), this.promoStyle);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.affirm.android.model.PromoConfig.Builder
                public PromoConfig.Builder setPromoPrequalEnabled(boolean z14) {
                    this.promoPrequalEnabled = Boolean.valueOf(z14);
                    return this;
                }

                @Override // com.affirm.android.model.PromoConfig.Builder
                public PromoConfig.Builder setPromoStyle(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null promoStyle");
                    }
                    this.promoStyle = str;
                    return this;
                }

                public Builder() {
                }

                private Builder(PromoConfig promoConfig) {
                    this.promoPrequalEnabled = Boolean.valueOf(promoConfig.promoPrequalEnabled());
                    this.promoStyle = promoConfig.promoStyle();
                }
            }

            {
                this.promoPrequalEnabled = z14;
                if (str == null) {
                    throw new NullPointerException("Null promoStyle");
                }
                this.promoStyle = str;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof PromoConfig) {
                    PromoConfig promoConfig = (PromoConfig) obj;
                    if (this.promoPrequalEnabled == promoConfig.promoPrequalEnabled() && this.promoStyle.equals(promoConfig.promoStyle())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                return this.promoStyle.hashCode() ^ (((this.promoPrequalEnabled ? 1231 : 1237) ^ 1000003) * 1000003);
            }

            @Override // com.affirm.android.model.PromoConfig
            @InterfaceC55851c("promo_prequal_enabled")
            public boolean promoPrequalEnabled() {
                return this.promoPrequalEnabled;
            }

            @Override // com.affirm.android.model.PromoConfig
            @InterfaceC55851c("promo_style")
            public String promoStyle() {
                return this.promoStyle;
            }

            @Override // com.affirm.android.model.PromoConfig
            public PromoConfig.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "PromoConfig{promoPrequalEnabled=" + this.promoPrequalEnabled + ", promoStyle=" + this.promoStyle + "}";
            }
        };
    }
}
