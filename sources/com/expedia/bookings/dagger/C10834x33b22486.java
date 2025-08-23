package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.itin.confirmation.car.CollisionProtectionUrlBuilder;
import com.expedia.bookings.itin.confirmation.car.CollisionProtectionViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.jvm.functions.Function0;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCollisionProtectionViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10834x33b22486 implements InterfaceC86007c<Function0<CollisionProtectionViewModel>> {
    private final InterfaceC83974a<CollisionProtectionUrlBuilder> collisionProtectionUrlBuilderProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public C10834x33b22486(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CollisionProtectionUrlBuilder> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ItinIdentifier> interfaceC83974a3, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a4) {
        this.module = itinConfirmationScreenModule;
        this.collisionProtectionUrlBuilderProvider = interfaceC83974a;
        this.webViewLauncherProvider = interfaceC83974a2;
        this.itinIdentifierProvider = interfaceC83974a3;
        this.itinConfirmationTrackingProvider = interfaceC83974a4;
    }

    public static C10834x33b22486 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<CollisionProtectionUrlBuilder> interfaceC83974a, InterfaceC83974a<WebViewLauncher> interfaceC83974a2, InterfaceC83974a<ItinIdentifier> interfaceC83974a3, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a4) {
        return new C10834x33b22486(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static Function0<CollisionProtectionViewModel> provideCollisionProtectionViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, CollisionProtectionUrlBuilder collisionProtectionUrlBuilder, WebViewLauncher webViewLauncher, ItinIdentifier itinIdentifier, ItinConfirmationTracking itinConfirmationTracking) {
        return (Function0) C86010f.m270122e(itinConfirmationScreenModule.provideCollisionProtectionViewModelFactory$trips_release(collisionProtectionUrlBuilder, webViewLauncher, itinIdentifier, itinConfirmationTracking));
    }

    @Override // xt3.InterfaceC83974a
    public Function0<CollisionProtectionViewModel> get() {
        return provideCollisionProtectionViewModelFactory$trips_release(this.module, this.collisionProtectionUrlBuilderProvider.get(), this.webViewLauncherProvider.get(), this.itinIdentifierProvider.get(), this.itinConfirmationTrackingProvider.get());
    }
}
