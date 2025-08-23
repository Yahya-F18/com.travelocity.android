package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.packages.deeplink.PackageIntentBuilder;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvidePackageIntentBuilderFactory implements InterfaceC86007c<PackageIntentBuilder> {
    private final InterfaceC83974a<Context> contextProvider;
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvidePackageIntentBuilderFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.contextProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvidePackageIntentBuilderFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvidePackageIntentBuilderFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static PackageIntentBuilder providePackageIntentBuilder(DeepLinkRouterModule deepLinkRouterModule, Context context) {
        return (PackageIntentBuilder) C86010f.m270122e(deepLinkRouterModule.providePackageIntentBuilder(context));
    }

    @Override // xt3.InterfaceC83974a
    public PackageIntentBuilder get() {
        return providePackageIntentBuilder(this.module, this.contextProvider.get());
    }
}
