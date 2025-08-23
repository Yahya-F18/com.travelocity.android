package com.expedia.flights.sortAndFilter;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LegSearchParams_Factory implements InterfaceC86007c<LegSearchParams> {

    public static final class InstanceHolder {
        private static final LegSearchParams_Factory INSTANCE = new LegSearchParams_Factory();

        private InstanceHolder() {
        }
    }

    public static LegSearchParams_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LegSearchParams newInstance() {
        return new LegSearchParams();
    }

    @Override // xt3.InterfaceC83974a
    public LegSearchParams get() {
        return newInstance();
    }
}
