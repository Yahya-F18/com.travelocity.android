package com.expedia.bookings.launch.profilecompleteness;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileCompletenessDataTransformer_Factory implements InterfaceC86007c<ProfileCompletenessDataTransformer> {

    public static final class InstanceHolder {
        private static final ProfileCompletenessDataTransformer_Factory INSTANCE = new ProfileCompletenessDataTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileCompletenessDataTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileCompletenessDataTransformer newInstance() {
        return new ProfileCompletenessDataTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public ProfileCompletenessDataTransformer get() {
        return newInstance();
    }
}
