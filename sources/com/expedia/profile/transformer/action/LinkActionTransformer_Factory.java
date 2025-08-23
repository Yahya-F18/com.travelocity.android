package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LinkActionTransformer_Factory implements InterfaceC86007c<LinkActionTransformer> {

    public static final class InstanceHolder {
        private static final LinkActionTransformer_Factory INSTANCE = new LinkActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static LinkActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LinkActionTransformer newInstance() {
        return new LinkActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public LinkActionTransformer get() {
        return newInstance();
    }
}
