package com.affirm.android.model;

import com.affirm.android.model.Promo;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import np3.InterfaceC55851c;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Promo extends C$AutoValue_Promo {

    public static final class GsonTypeAdapter extends AbstractC19444v<Promo> {
        private final C19427e gson;
        private volatile AbstractC19444v<PromoConfig> promoConfig_adapter;
        private volatile AbstractC19444v<String> string_adapter;

        public GsonTypeAdapter(C19427e c19427e) {
            this.gson = c19427e;
        }

        public String toString() {
            return "TypeAdapter(Promo)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public Promo read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            Promo.Builder builder = Promo.builder();
            while (c76131a.hasNext()) {
                String strNextName = c76131a.nextName();
                if (c76131a.mo189855I() == EnumC76132b.NULL) {
                    c76131a.mo189867y();
                } else {
                    strNextName.getClass();
                    if (strNextName.equals("config")) {
                        AbstractC19444v<PromoConfig> abstractC19444vM53911q = this.promoConfig_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(PromoConfig.class);
                            this.promoConfig_adapter = abstractC19444vM53911q;
                        }
                        builder.setPromoConfig(abstractC19444vM53911q.read(c76131a));
                    } else if (strNextName.equals("html_ala")) {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        builder.setHtmlAla(abstractC19444vM53911q2.read(c76131a));
                    } else if ("ala".equals(strNextName)) {
                        AbstractC19444v<String> abstractC19444vM53911q3 = this.string_adapter;
                        if (abstractC19444vM53911q3 == null) {
                            abstractC19444vM53911q3 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q3;
                        }
                        builder.setAla(abstractC19444vM53911q3.read(c76131a));
                    } else {
                        c76131a.skipValue();
                    }
                }
            }
            c76131a.mo189859g();
            return builder.build();
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, Promo promo) throws IOException {
            if (promo == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s("ala");
            if (promo.ala() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                if (abstractC19444vM53911q == null) {
                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q;
                }
                abstractC19444vM53911q.write(c76133c, promo.ala());
            }
            c76133c.mo189881s("html_ala");
            if (promo.htmlAla() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                if (abstractC19444vM53911q2 == null) {
                    abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q2;
                }
                abstractC19444vM53911q2.write(c76133c, promo.htmlAla());
            }
            c76133c.mo189881s("config");
            if (promo.promoConfig() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<PromoConfig> abstractC19444vM53911q3 = this.promoConfig_adapter;
                if (abstractC19444vM53911q3 == null) {
                    abstractC19444vM53911q3 = this.gson.m53911q(PromoConfig.class);
                    this.promoConfig_adapter = abstractC19444vM53911q3;
                }
                abstractC19444vM53911q3.write(c76133c, promo.promoConfig());
            }
            c76133c.mo189874g();
        }
    }

    public AutoValue_Promo(String str, String str2, PromoConfig promoConfig) {
        new Promo(str, str2, promoConfig) { // from class: com.affirm.android.model.$AutoValue_Promo
            private final String ala;
            private final String htmlAla;
            private final PromoConfig promoConfig;

            /* renamed from: com.affirm.android.model.$AutoValue_Promo$Builder */
            public static class Builder extends Promo.Builder {
                private String ala;
                private String htmlAla;
                private PromoConfig promoConfig;

                @Override // com.affirm.android.model.Promo.Builder
                public Promo build() {
                    String str = "";
                    if (this.ala == null) {
                        str = " ala";
                    }
                    if (this.htmlAla == null) {
                        str = str + " htmlAla";
                    }
                    if (this.promoConfig == null) {
                        str = str + " promoConfig";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_Promo(this.ala, this.htmlAla, this.promoConfig);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.affirm.android.model.Promo.Builder
                public Promo.Builder setAla(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null ala");
                    }
                    this.ala = str;
                    return this;
                }

                @Override // com.affirm.android.model.Promo.Builder
                public Promo.Builder setHtmlAla(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null htmlAla");
                    }
                    this.htmlAla = str;
                    return this;
                }

                @Override // com.affirm.android.model.Promo.Builder
                public Promo.Builder setPromoConfig(PromoConfig promoConfig) {
                    if (promoConfig == null) {
                        throw new NullPointerException("Null promoConfig");
                    }
                    this.promoConfig = promoConfig;
                    return this;
                }

                public Builder() {
                }

                private Builder(Promo promo) {
                    this.ala = promo.ala();
                    this.htmlAla = promo.htmlAla();
                    this.promoConfig = promo.promoConfig();
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null ala");
                }
                this.ala = str;
                if (str2 == null) {
                    throw new NullPointerException("Null htmlAla");
                }
                this.htmlAla = str2;
                if (promoConfig == null) {
                    throw new NullPointerException("Null promoConfig");
                }
                this.promoConfig = promoConfig;
            }

            @Override // com.affirm.android.model.Promo
            public String ala() {
                return this.ala;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof Promo) {
                    Promo promo = (Promo) obj;
                    if (this.ala.equals(promo.ala()) && this.htmlAla.equals(promo.htmlAla()) && this.promoConfig.equals(promo.promoConfig())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                return this.promoConfig.hashCode() ^ ((((this.ala.hashCode() ^ 1000003) * 1000003) ^ this.htmlAla.hashCode()) * 1000003);
            }

            @Override // com.affirm.android.model.Promo
            @InterfaceC55851c("html_ala")
            public String htmlAla() {
                return this.htmlAla;
            }

            @Override // com.affirm.android.model.Promo
            @InterfaceC55851c("config")
            public PromoConfig promoConfig() {
                return this.promoConfig;
            }

            @Override // com.affirm.android.model.Promo
            public Promo.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "Promo{ala=" + this.ala + ", htmlAla=" + this.htmlAla + ", promoConfig=" + this.promoConfig + "}";
            }
        };
    }
}
