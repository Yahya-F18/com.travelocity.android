package com.expedia.analytics.platformentry.dagger;

import android.content.Context;
import com.expedia.analytics.platformentry.PlatformEntryGlobalValuesProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.analytics.platformentry.dagger.PlatformEntryModule_ProvidePlatformEntryGlobalValuesProviderFactory */
/* loaded from: classes3.dex */
public final class C9666xc6791182 implements InterfaceC86007c<PlatformEntryGlobalValuesProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final PlatformEntryModule module;

    public C9666xc6791182(PlatformEntryModule platformEntryModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = platformEntryModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C9666xc6791182 create(PlatformEntryModule platformEntryModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C9666xc6791182(platformEntryModule, interfaceC83974a);
    }

    public static PlatformEntryGlobalValuesProvider providePlatformEntryGlobalValuesProvider(PlatformEntryModule platformEntryModule, Context context) {
        return (PlatformEntryGlobalValuesProvider) C86010f.m270122e(platformEntryModule.providePlatformEntryGlobalValuesProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public PlatformEntryGlobalValuesProvider get() {
        return providePlatformEntryGlobalValuesProvider(this.module, this.contextProvider.get());
    }
}
