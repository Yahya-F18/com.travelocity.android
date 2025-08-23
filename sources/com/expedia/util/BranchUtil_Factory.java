package com.expedia.util;

import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import io.branch.referral.C35122c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BranchUtil_Factory implements InterfaceC86007c<BranchUtil> {
    private final InterfaceC83974a<C35122c> branchProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public BranchUtil_Factory(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a, InterfaceC83974a<C35122c> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.featureConfigProvider = interfaceC83974a;
        this.branchProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static BranchUtil_Factory create(InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a, InterfaceC83974a<C35122c> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new BranchUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static BranchUtil newInstance(BaseFeatureConfiguration baseFeatureConfiguration, C35122c c35122c, TnLEvaluator tnLEvaluator, SystemEventLogger systemEventLogger) {
        return new BranchUtil(baseFeatureConfiguration, c35122c, tnLEvaluator, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public BranchUtil get() {
        return newInstance(this.featureConfigProvider.get(), this.branchProvider.get(), this.tnLEvaluatorProvider.get(), this.systemEventLoggerProvider.get());
    }
}
