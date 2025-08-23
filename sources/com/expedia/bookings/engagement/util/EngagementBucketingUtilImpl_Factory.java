package com.expedia.bookings.engagement.util;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class EngagementBucketingUtilImpl_Factory implements InterfaceC86007c<EngagementBucketingUtilImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public EngagementBucketingUtilImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static EngagementBucketingUtilImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new EngagementBucketingUtilImpl_Factory(interfaceC83974a);
    }

    public static EngagementBucketingUtilImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new EngagementBucketingUtilImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public EngagementBucketingUtilImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
