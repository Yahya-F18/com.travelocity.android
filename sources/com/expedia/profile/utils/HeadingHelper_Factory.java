package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HeadingHelper_Factory implements InterfaceC86007c<HeadingHelper> {

    public static final class InstanceHolder {
        private static final HeadingHelper_Factory INSTANCE = new HeadingHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static HeadingHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HeadingHelper newInstance() {
        return new HeadingHelper();
    }

    @Override // xt3.InterfaceC83974a
    public HeadingHelper get() {
        return newInstance();
    }
}
