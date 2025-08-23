package com.expedia.p125lx.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXCalendarTracking_Factory implements InterfaceC86007c<LXCalendarTracking> {

    public static final class InstanceHolder {
        private static final LXCalendarTracking_Factory INSTANCE = new LXCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static LXCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXCalendarTracking newInstance() {
        return new LXCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public LXCalendarTracking get() {
        return newInstance();
    }
}
