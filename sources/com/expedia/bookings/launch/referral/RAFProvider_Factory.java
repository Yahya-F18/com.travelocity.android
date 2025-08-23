package com.expedia.bookings.launch.referral;

import android.content.SharedPreferences;
import com.expedia.analytics.legacy.branch.data.BranchLoggingHelper;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.util.BranchUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RAFProvider_Factory implements InterfaceC86007c<RAFProvider> {
    private final InterfaceC83974a<BranchLoggingHelper> branchLoggingHelperProvider;
    private final InterfaceC83974a<BranchUtil> branchUtilProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public RAFProvider_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<BranchUtil> interfaceC83974a3, InterfaceC83974a<BranchLoggingHelper> interfaceC83974a4) {
        this.tnlEvaluatorProvider = interfaceC83974a;
        this.sharedPreferencesProvider = interfaceC83974a2;
        this.branchUtilProvider = interfaceC83974a3;
        this.branchLoggingHelperProvider = interfaceC83974a4;
    }

    public static RAFProvider_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SharedPreferences> interfaceC83974a2, InterfaceC83974a<BranchUtil> interfaceC83974a3, InterfaceC83974a<BranchLoggingHelper> interfaceC83974a4) {
        return new RAFProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static RAFProvider newInstance(TnLEvaluator tnLEvaluator, SharedPreferences sharedPreferences, BranchUtil branchUtil, BranchLoggingHelper branchLoggingHelper) {
        return new RAFProvider(tnLEvaluator, sharedPreferences, branchUtil, branchLoggingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public RAFProvider get() {
        return newInstance(this.tnlEvaluatorProvider.get(), this.sharedPreferencesProvider.get(), this.branchUtilProvider.get(), this.branchLoggingHelperProvider.get());
    }
}
