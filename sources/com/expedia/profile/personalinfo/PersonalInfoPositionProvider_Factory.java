package com.expedia.profile.personalinfo;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoPositionProvider_Factory implements InterfaceC86007c<PersonalInfoPositionProvider> {

    public static final class InstanceHolder {
        private static final PersonalInfoPositionProvider_Factory INSTANCE = new PersonalInfoPositionProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static PersonalInfoPositionProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PersonalInfoPositionProvider newInstance() {
        return new PersonalInfoPositionProvider();
    }

    @Override // xt3.InterfaceC83974a
    public PersonalInfoPositionProvider get() {
        return newInstance();
    }
}
