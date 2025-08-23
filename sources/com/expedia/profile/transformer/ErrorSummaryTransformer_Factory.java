package com.expedia.profile.transformer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ErrorSummaryTransformer_Factory implements InterfaceC86007c<ErrorSummaryTransformer> {

    public static final class InstanceHolder {
        private static final ErrorSummaryTransformer_Factory INSTANCE = new ErrorSummaryTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ErrorSummaryTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ErrorSummaryTransformer newInstance() {
        return new ErrorSummaryTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public ErrorSummaryTransformer get() {
        return newInstance();
    }
}
