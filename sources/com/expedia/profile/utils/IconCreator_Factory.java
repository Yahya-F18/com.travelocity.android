package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class IconCreator_Factory implements InterfaceC86007c<IconCreator> {

    public static final class InstanceHolder {
        private static final IconCreator_Factory INSTANCE = new IconCreator_Factory();

        private InstanceHolder() {
        }
    }

    public static IconCreator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IconCreator newInstance() {
        return new IconCreator();
    }

    @Override // xt3.InterfaceC83974a
    public IconCreator get() {
        return newInstance();
    }
}
