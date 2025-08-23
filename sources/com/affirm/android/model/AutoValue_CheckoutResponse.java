package com.affirm.android.model;

import com.affirm.android.model.CheckoutResponse;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.identity.presentation.LoginContainerActivity;
import java.io.IOException;
import np3.InterfaceC55851c;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_CheckoutResponse extends C$AutoValue_CheckoutResponse {

    public static final class GsonTypeAdapter extends AbstractC19444v<CheckoutResponse> {
        private final C19427e gson;
        private volatile AbstractC19444v<String> string_adapter;

        public GsonTypeAdapter(C19427e c19427e) {
            this.gson = c19427e;
        }

        public String toString() {
            return "TypeAdapter(CheckoutResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.AbstractC19444v
        public CheckoutResponse read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            CheckoutResponse.Builder builder = CheckoutResponse.builder();
            while (c76131a.hasNext()) {
                String strNextName = c76131a.nextName();
                if (c76131a.mo189855I() == EnumC76132b.NULL) {
                    c76131a.mo189867y();
                } else {
                    strNextName.getClass();
                    if (strNextName.equals(LoginContainerActivity.REDIRECT_URL)) {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        builder.setRedirectUrl(abstractC19444vM53911q.read(c76131a));
                    } else {
                        c76131a.skipValue();
                    }
                }
            }
            c76131a.mo189859g();
            return builder.build();
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, CheckoutResponse checkoutResponse) throws IOException {
            if (checkoutResponse == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s(LoginContainerActivity.REDIRECT_URL);
            if (checkoutResponse.redirectUrl() == null) {
                c76133c.mo189884x();
            } else {
                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                if (abstractC19444vM53911q == null) {
                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                    this.string_adapter = abstractC19444vM53911q;
                }
                abstractC19444vM53911q.write(c76133c, checkoutResponse.redirectUrl());
            }
            c76133c.mo189874g();
        }
    }

    public AutoValue_CheckoutResponse(String str) {
        new CheckoutResponse(str) { // from class: com.affirm.android.model.$AutoValue_CheckoutResponse
            private final String redirectUrl;

            /* renamed from: com.affirm.android.model.$AutoValue_CheckoutResponse$Builder */
            public static class Builder extends CheckoutResponse.Builder {
                private String redirectUrl;

                @Override // com.affirm.android.model.CheckoutResponse.Builder
                public CheckoutResponse build() {
                    String str = "";
                    if (this.redirectUrl == null) {
                        str = " redirectUrl";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_CheckoutResponse(this.redirectUrl);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.affirm.android.model.CheckoutResponse.Builder
                public CheckoutResponse.Builder setRedirectUrl(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null redirectUrl");
                    }
                    this.redirectUrl = str;
                    return this;
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null redirectUrl");
                }
                this.redirectUrl = str;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof CheckoutResponse) {
                    return this.redirectUrl.equals(((CheckoutResponse) obj).redirectUrl());
                }
                return false;
            }

            public int hashCode() {
                return this.redirectUrl.hashCode() ^ 1000003;
            }

            @Override // com.affirm.android.model.CheckoutResponse
            @InterfaceC55851c(LoginContainerActivity.REDIRECT_URL)
            public String redirectUrl() {
                return this.redirectUrl;
            }

            public String toString() {
                return "CheckoutResponse{redirectUrl=" + this.redirectUrl + "}";
            }
        };
    }
}
