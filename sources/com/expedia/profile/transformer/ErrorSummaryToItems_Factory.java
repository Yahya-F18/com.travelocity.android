package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ErrorSummaryToItems_Factory implements InterfaceC86007c<ErrorSummaryToItems> {

    public static final class InstanceHolder {
        private static final ErrorSummaryToItems_Factory INSTANCE = new ErrorSummaryToItems_Factory();

        private InstanceHolder() {
        }
    }

    public static ErrorSummaryToItems_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ErrorSummaryToItems newInstance() {
        return new ErrorSummaryToItems();
    }

    @Override // xt3.InterfaceC83974a
    public ErrorSummaryToItems get() {
        return newInstance();
    }
}
