package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PhoneNumberFieldTransformer_Factory implements InterfaceC86007c<PhoneNumberFieldTransformer> {

    public static final class InstanceHolder {
        private static final PhoneNumberFieldTransformer_Factory INSTANCE = new PhoneNumberFieldTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static PhoneNumberFieldTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PhoneNumberFieldTransformer newInstance() {
        return new PhoneNumberFieldTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public PhoneNumberFieldTransformer get() {
        return newInstance();
    }
}
