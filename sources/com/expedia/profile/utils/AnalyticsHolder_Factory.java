package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AnalyticsHolder_Factory implements InterfaceC86007c<AnalyticsHolder> {

    public static final class InstanceHolder {
        private static final AnalyticsHolder_Factory INSTANCE = new AnalyticsHolder_Factory();

        private InstanceHolder() {
        }
    }

    public static AnalyticsHolder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsHolder newInstance() {
        return new AnalyticsHolder();
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsHolder get() {
        return newInstance();
    }
}
