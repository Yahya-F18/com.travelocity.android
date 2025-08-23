package com.affirm.android.model;

import com.affirm.android.model.PromoResponse;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_PromoResponse extends C$AutoValue_PromoResponse {

    public static final class GsonTypeAdapter extends AbstractC19444v<PromoResponse> {
        private final C19427e gson;
        private volatile AbstractC19444v<Promo> promo_adapter;

        public GsonTypeAdapter(C19427e c19427e) {
            this.gson = c19427e;
        }

        public String toString() {
            return "TypeAdapter(PromoResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public PromoResponse read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            PromoResponse.Builder builder = PromoResponse.builder();
            while (c76131a.hasNext()) {
                String strNextName = c76131a.nextName();
                if (c76131a.mo189855I() == EnumC76132b.NULL) {
                    c76131a.mo189867y();
                } else {
                    strNextName.getClass();
                    if ("promo".equals(strNextName)) {
                        AbstractC19444v<Promo> abstractC19444vM53911q = this.promo_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(Promo.class);
                            this.promo_adapter = abstractC19444vM53911q;
                        }
                        builder.setPromo(abstractC19444vM53911q.read(c76131a));
                    } else {
                        c76131a.skipValue();
                    }
                }
            }
            c76131a.mo189859g();
            return builder.build();
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, PromoResponse promoResponse) throws IOException {
            if (promoResponse == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s("promo");
            if (promoResponse.promo() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<Promo> abstractC19444vM53911q = this.promo_adapter;
                if (abstractC19444vM53911q == null) {
                    abstractC19444vM53911q = this.gson.m53911q(Promo.class);
                    this.promo_adapter = abstractC19444vM53911q;
                }
                abstractC19444vM53911q.write(c76133c, promoResponse.promo());
            }
            c76133c.mo189874g();
        }
    }

    public AutoValue_PromoResponse(final Promo promo) {
        new PromoResponse(promo) { // from class: com.affirm.android.model.$AutoValue_PromoResponse
            private final Promo promo;

            /* renamed from: com.affirm.android.model.$AutoValue_PromoResponse$Builder */
            public static class Builder extends PromoResponse.Builder {
                private Promo promo;

                @Override // com.affirm.android.model.PromoResponse.Builder
                public PromoResponse build() {
                    String str = "";
                    if (this.promo == null) {
                        str = " promo";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_PromoResponse(this.promo);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.affirm.android.model.PromoResponse.Builder
                public PromoResponse.Builder setPromo(Promo promo) {
                    if (promo == null) {
                        throw new NullPointerException("Null promo");
                    }
                    this.promo = promo;
                    return this;
                }
            }

            {
                if (promo == null) {
                    throw new NullPointerException("Null promo");
                }
                this.promo = promo;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof PromoResponse) {
                    return this.promo.equals(((PromoResponse) obj).promo());
                }
                return false;
            }

            public int hashCode() {
                return this.promo.hashCode() ^ 1000003;
            }

            @Override // com.affirm.android.model.PromoResponse
            public Promo promo() {
                return this.promo;
            }

            public String toString() {
                return "PromoResponse{promo=" + this.promo + "}";
            }
        };
    }
}
