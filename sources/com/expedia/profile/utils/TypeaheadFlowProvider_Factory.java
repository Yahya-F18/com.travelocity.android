package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TypeaheadFlowProvider_Factory implements InterfaceC86007c<TypeaheadFlowProvider> {

    public static final class InstanceHolder {
        private static final TypeaheadFlowProvider_Factory INSTANCE = new TypeaheadFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static TypeaheadFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TypeaheadFlowProvider newInstance() {
        return new TypeaheadFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public TypeaheadFlowProvider get() {
        return newInstance();
    }
}
