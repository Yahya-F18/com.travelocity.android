package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.process.ProcessImportanceProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.dagger.AndroidCommonHelperModule_ProvidesProcessImportanceProviderFactory */
/* loaded from: classes3.dex */
public final class C10177x3ba92133 implements InterfaceC86007c<ProcessImportanceProvider> {

    /* renamed from: com.expedia.bookings.androidcommon.dagger.AndroidCommonHelperModule_ProvidesProcessImportanceProviderFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C10177x3ba92133 INSTANCE = new C10177x3ba92133();

        private InstanceHolder() {
        }
    }

    public static C10177x3ba92133 create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProcessImportanceProvider providesProcessImportanceProvider() {
        return (ProcessImportanceProvider) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.providesProcessImportanceProvider());
    }

    @Override // xt3.InterfaceC83974a
    public ProcessImportanceProvider get() {
        return providesProcessImportanceProvider();
    }
}
