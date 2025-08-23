package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ParagraphToItems_Factory implements InterfaceC86007c<ParagraphToItems> {

    public static final class InstanceHolder {
        private static final ParagraphToItems_Factory INSTANCE = new ParagraphToItems_Factory();

        private InstanceHolder() {
        }
    }

    public static ParagraphToItems_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParagraphToItems newInstance() {
        return new ParagraphToItems();
    }

    @Override // xt3.InterfaceC83974a
    public ParagraphToItems get() {
        return newInstance();
    }
}
