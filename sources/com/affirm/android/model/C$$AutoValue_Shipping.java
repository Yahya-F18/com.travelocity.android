package com.affirm.android.model;

import com.affirm.android.model.Shipping;
import com.expedia.creditcard.CreditCardDestination;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_Shipping, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_Shipping extends Shipping {
    private final Address address;
    private final String email;
    private final Name name;
    private final String phoneNumber;

    /* compiled from: $$AutoValue_Shipping.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_Shipping$Builder */
    public static class Builder extends Shipping.Builder {
        private Address address;
        private String email;
        private Name name;
        private String phoneNumber;

        @Override // com.affirm.android.model.Shipping.Builder
        public Shipping build() {
            String str = "";
            if (this.address == null) {
                str = " address";
            }
            if (this.name == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new AutoValue_Shipping(this.address, this.name, this.phoneNumber, this.email);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.Shipping.Builder
        public Shipping.Builder setAddress(Address address) {
            if (address == null) {
                throw new NullPointerException("Null address");
            }
            this.address = address;
            return this;
        }

        @Override // com.affirm.android.model.Shipping.Builder
        public Shipping.Builder setEmail(String str) {
            this.email = str;
            return this;
        }

        @Override // com.affirm.android.model.Shipping.Builder
        public Shipping.Builder setName(Name name) {
            if (name == null) {
                throw new NullPointerException("Null name");
            }
            this.name = name;
            return this;
        }

        @Override // com.affirm.android.model.Shipping.Builder
        public Shipping.Builder setPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }
    }

    public C$$AutoValue_Shipping(Address address, Name name, String str, String str2) {
        if (address == null) {
            throw new NullPointerException("Null address");
        }
        this.address = address;
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        this.phoneNumber = str;
        this.email = str2;
    }

    @Override // com.affirm.android.model.Shipping
    public Address address() {
        return this.address;
    }

    @Override // com.affirm.android.model.Shipping
    public String email() {
        return this.email;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Shipping) {
            Shipping shipping = (Shipping) obj;
            if (this.address.equals(shipping.address()) && this.name.equals(shipping.name()) && ((str = this.phoneNumber) != null ? str.equals(shipping.phoneNumber()) : shipping.phoneNumber() == null) && ((str2 = this.email) != null ? str2.equals(shipping.email()) : shipping.email() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.address.hashCode() ^ 1000003) * 1000003) ^ this.name.hashCode()) * 1000003;
        String str = this.phoneNumber;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.email;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.affirm.android.model.Shipping
    public Name name() {
        return this.name;
    }

    @Override // com.affirm.android.model.Shipping
    @InterfaceC55851c(CreditCardDestination.PHONE_NUMBER)
    public String phoneNumber() {
        return this.phoneNumber;
    }

    public String toString() {
        return "Shipping{address=" + this.address + ", name=" + this.name + ", phoneNumber=" + this.phoneNumber + ", email=" + this.email + "}";
    }
}
