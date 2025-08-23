package com.affirm.android.model;

import com.affirm.android.model.CardDetails;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_CardDetails, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_CardDetails extends CardDetails {
    private final String callbackId;
    private final String cardholderName;
    private final String checkoutToken;
    private final String cvv;
    private final String expiration;

    /* renamed from: id */
    private final String f43516id;
    private final String number;

    /* compiled from: $$AutoValue_CardDetails.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_CardDetails$Builder */
    public static class Builder extends CardDetails.Builder {
        private String callbackId;
        private String cardholderName;
        private String checkoutToken;
        private String cvv;
        private String expiration;

        /* renamed from: id */
        private String f43517id;
        private String number;

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails build() {
            String str = "";
            if (this.checkoutToken == null) {
                str = " checkoutToken";
            }
            if (str.isEmpty()) {
                return new AutoValue_CardDetails(this.cardholderName, this.checkoutToken, this.cvv, this.expiration, this.number, this.callbackId, this.f43517id);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setCallbackId(String str) {
            this.callbackId = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setCardholderName(String str) {
            this.cardholderName = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setCheckoutToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null checkoutToken");
            }
            this.checkoutToken = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setCvv(String str) {
            this.cvv = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setExpiration(String str) {
            this.expiration = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setId(String str) {
            this.f43517id = str;
            return this;
        }

        @Override // com.affirm.android.model.CardDetails.Builder
        public CardDetails.Builder setNumber(String str) {
            this.number = str;
            return this;
        }
    }

    public C$$AutoValue_CardDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.cardholderName = str;
        if (str2 == null) {
            throw new NullPointerException("Null checkoutToken");
        }
        this.checkoutToken = str2;
        this.cvv = str3;
        this.expiration = str4;
        this.number = str5;
        this.callbackId = str6;
        this.f43516id = str7;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("callback_id")
    public String callbackId() {
        return this.callbackId;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("cardholder_name")
    public String cardholderName() {
        return this.cardholderName;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("checkout_token")
    public String checkoutToken() {
        return this.checkoutToken;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("cvv")
    public String cvv() {
        return this.cvv;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CardDetails) {
            CardDetails cardDetails = (CardDetails) obj;
            String str6 = this.cardholderName;
            if (str6 != null ? str6.equals(cardDetails.cardholderName()) : cardDetails.cardholderName() == null) {
                if (this.checkoutToken.equals(cardDetails.checkoutToken()) && ((str = this.cvv) != null ? str.equals(cardDetails.cvv()) : cardDetails.cvv() == null) && ((str2 = this.expiration) != null ? str2.equals(cardDetails.expiration()) : cardDetails.expiration() == null) && ((str3 = this.number) != null ? str3.equals(cardDetails.number()) : cardDetails.number() == null) && ((str4 = this.callbackId) != null ? str4.equals(cardDetails.callbackId()) : cardDetails.callbackId() == null) && ((str5 = this.f43516id) != null ? str5.equals(cardDetails.mo34713id()) : cardDetails.mo34713id() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("expiration")
    public String expiration() {
        return this.expiration;
    }

    public int hashCode() {
        String str = this.cardholderName;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.checkoutToken.hashCode()) * 1000003;
        String str2 = this.cvv;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.expiration;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.number;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.callbackId;
        int iHashCode5 = (iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f43516id;
        return iHashCode5 ^ (str6 != null ? str6.hashCode() : 0);
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("id")
    /* renamed from: id */
    public String mo34713id() {
        return this.f43516id;
    }

    @Override // com.affirm.android.model.CardDetails
    @InterfaceC55851c("number")
    public String number() {
        return this.number;
    }

    public String toString() {
        return "CardDetails{cardholderName=" + this.cardholderName + ", checkoutToken=" + this.checkoutToken + ", cvv=" + this.cvv + ", expiration=" + this.expiration + ", number=" + this.number + ", callbackId=" + this.callbackId + ", id=" + this.f43516id + "}";
    }
}
