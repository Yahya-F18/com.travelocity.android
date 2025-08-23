package com.affirm.android.model;

import com.affirm.android.model.Billing;
import com.expedia.creditcard.CreditCardDestination;
import np3.InterfaceC55851c;

/* renamed from: com.affirm.android.model.$$AutoValue_Billing, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_Billing extends Billing {
    private final Address address;
    private final String email;
    private final Name name;
    private final String phoneNumber;

    /* compiled from: $$AutoValue_Billing.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_Billing$Builder */
    public static class Builder extends Billing.Builder {
        private Address address;
        private String email;
        private Name name;
        private String phoneNumber;

        @Override // com.affirm.android.model.Billing.Builder
        public Billing build() {
            return new AutoValue_Billing(this.address, this.name, this.phoneNumber, this.email);
        }

        @Override // com.affirm.android.model.Billing.Builder
        public Billing.Builder setAddress(Address address) {
            this.address = address;
            return this;
        }

        @Override // com.affirm.android.model.Billing.Builder
        public Billing.Builder setEmail(String str) {
            this.email = str;
            return this;
        }

        @Override // com.affirm.android.model.Billing.Builder
        public Billing.Builder setName(Name name) {
            this.name = name;
            return this;
        }

        @Override // com.affirm.android.model.Billing.Builder
        public Billing.Builder setPhoneNumber(String str) {
            this.phoneNumber = str;
            return this;
        }
    }

    public C$$AutoValue_Billing(Address address, Name name, String str, String str2) {
        this.address = address;
        this.name = name;
        this.phoneNumber = str;
        this.email = str2;
    }

    @Override // com.affirm.android.model.Billing
    public Address address() {
        return this.address;
    }

    @Override // com.affirm.android.model.Billing
    public String email() {
        return this.email;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Billing) {
            Billing billing = (Billing) obj;
            Address address = this.address;
            if (address != null ? address.equals(billing.address()) : billing.address() == null) {
                Name name = this.name;
                if (name != null ? name.equals(billing.name()) : billing.name() == null) {
                    String str = this.phoneNumber;
                    if (str != null ? str.equals(billing.phoneNumber()) : billing.phoneNumber() == null) {
                        String str2 = this.email;
                        if (str2 != null ? str2.equals(billing.email()) : billing.email() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Address address = this.address;
        int iHashCode = ((address == null ? 0 : address.hashCode()) ^ 1000003) * 1000003;
        Name name = this.name;
        int iHashCode2 = (iHashCode ^ (name == null ? 0 : name.hashCode())) * 1000003;
        String str = this.phoneNumber;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.email;
        return iHashCode3 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.affirm.android.model.Billing
    public Name name() {
        return this.name;
    }

    @Override // com.affirm.android.model.Billing
    @InterfaceC55851c(CreditCardDestination.PHONE_NUMBER)
    public String phoneNumber() {
        return this.phoneNumber;
    }

    public String toString() {
        return "Billing{address=" + this.address + ", name=" + this.name + ", phoneNumber=" + this.phoneNumber + ", email=" + this.email + "}";
    }
}
