package com.expedia.profile.settings;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LocaleHelper_Factory implements InterfaceC86007c<LocaleHelper> {

    public static final class InstanceHolder {
        private static final LocaleHelper_Factory INSTANCE = new LocaleHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static LocaleHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LocaleHelper newInstance() {
        return new LocaleHelper();
    }

    @Override // xt3.InterfaceC83974a
    public LocaleHelper get() {
        return newInstance();
    }
}
