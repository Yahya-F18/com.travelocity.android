package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SubHeadingToItems_Factory implements InterfaceC86007c<SubHeadingToItems> {

    public static final class InstanceHolder {
        private static final SubHeadingToItems_Factory INSTANCE = new SubHeadingToItems_Factory();

        private InstanceHolder() {
        }
    }

    public static SubHeadingToItems_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SubHeadingToItems newInstance() {
        return new SubHeadingToItems();
    }

    @Override // xt3.InterfaceC83974a
    public SubHeadingToItems get() {
        return newInstance();
    }
}
