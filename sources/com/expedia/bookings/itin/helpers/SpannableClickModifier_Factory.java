package com.expedia.bookings.itin.helpers;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SpannableClickModifier_Factory implements InterfaceC86007c<SpannableClickModifier> {

    public static final class InstanceHolder {
        private static final SpannableClickModifier_Factory INSTANCE = new SpannableClickModifier_Factory();

        private InstanceHolder() {
        }
    }

    public static SpannableClickModifier_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SpannableClickModifier newInstance() {
        return new SpannableClickModifier();
    }

    @Override // xt3.InterfaceC83974a
    public SpannableClickModifier get() {
        return newInstance();
    }
}
