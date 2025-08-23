package com.affirm.android.model;

import com.affirm.android.model.Address;
import com.google.android.libraries.places.api.model.PlaceTypes;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_Address, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_Address extends Address {
    private final String city;
    private final String country;
    private final String postalCode;
    private final String region1Code;
    private final String street1;
    private final String street2;

    /* compiled from: $$AutoValue_Address.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_Address$Builder */
    public static class Builder extends Address.Builder {
        private String city;
        private String country;
        private String postalCode;
        private String region1Code;
        private String street1;
        private String street2;

        @Override // com.affirm.android.model.Address.Builder
        public Address build() {
            String str = "";
            if (this.street1 == null) {
                str = " street1";
            }
            if (this.city == null) {
                str = str + " city";
            }
            if (this.region1Code == null) {
                str = str + " region1Code";
            }
            if (this.postalCode == null) {
                str = str + " postalCode";
            }
            if (this.country == null) {
                str = str + " country";
            }
            if (str.isEmpty()) {
                return new AutoValue_Address(this.street1, this.street2, this.city, this.region1Code, this.postalCode, this.country);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setCity(String str) {
            if (str == null) {
                throw new NullPointerException("Null city");
            }
            this.city = str;
            return this;
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setCountry(String str) {
            if (str == null) {
                throw new NullPointerException("Null country");
            }
            this.country = str;
            return this;
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setPostalCode(String str) {
            if (str == null) {
                throw new NullPointerException("Null postalCode");
            }
            this.postalCode = str;
            return this;
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setRegion1Code(String str) {
            if (str == null) {
                throw new NullPointerException("Null region1Code");
            }
            this.region1Code = str;
            return this;
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setStreet1(String str) {
            if (str == null) {
                throw new NullPointerException("Null street1");
            }
            this.street1 = str;
            return this;
        }

        @Override // com.affirm.android.model.Address.Builder
        public Address.Builder setStreet2(String str) {
            this.street2 = str;
            return this;
        }
    }

    public C$$AutoValue_Address(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null) {
            throw new NullPointerException("Null street1");
        }
        this.street1 = str;
        this.street2 = str2;
        if (str3 == null) {
            throw new NullPointerException("Null city");
        }
        this.city = str3;
        if (str4 == null) {
            throw new NullPointerException("Null region1Code");
        }
        this.region1Code = str4;
        if (str5 == null) {
            throw new NullPointerException("Null postalCode");
        }
        this.postalCode = str5;
        if (str6 == null) {
            throw new NullPointerException("Null country");
        }
        this.country = str6;
    }

    @Override // com.affirm.android.model.Address
    public String city() {
        return this.city;
    }

    @Override // com.affirm.android.model.Address
    public String country() {
        return this.country;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Address) {
            Address address = (Address) obj;
            if (this.street1.equals(address.street1()) && ((str = this.street2) != null ? str.equals(address.street2()) : address.street2() == null) && this.city.equals(address.city()) && this.region1Code.equals(address.region1Code()) && this.postalCode.equals(address.postalCode()) && this.country.equals(address.country())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.street1.hashCode() ^ 1000003) * 1000003;
        String str = this.street2;
        return this.country.hashCode() ^ ((((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.city.hashCode()) * 1000003) ^ this.region1Code.hashCode()) * 1000003) ^ this.postalCode.hashCode()) * 1000003);
    }

    @Override // com.affirm.android.model.Address
    @InterfaceC55851c(PlaceTypes.POSTAL_CODE)
    public String postalCode() {
        return this.postalCode;
    }

    @Override // com.affirm.android.model.Address
    @InterfaceC55851c("region1_code")
    public String region1Code() {
        return this.region1Code;
    }

    @Override // com.affirm.android.model.Address
    public String street1() {
        return this.street1;
    }

    @Override // com.affirm.android.model.Address
    public String street2() {
        return this.street2;
    }

    public String toString() {
        return "Address{street1=" + this.street1 + ", street2=" + this.street2 + ", city=" + this.city + ", region1Code=" + this.region1Code + ", postalCode=" + this.postalCode + ", country=" + this.country + "}";
    }
}
